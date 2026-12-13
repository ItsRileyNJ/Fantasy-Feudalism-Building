package com.fantasyfeudalism.building;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.vehicle.MinecartTNT;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.event.entity.ProjectileImpactEvent;
import net.neoforged.neoforge.event.level.ExplosionEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

@EventBusSubscriber(modid = BuildingMod.MODID)
public final class BrickDamage {
    private static final String CANNONBALL = "supplementaries:cannonball";
    static final ModConfigSpec CONFIG;
    static final ModConfigSpec.BooleanValue RAIN_ENABLED;
    private static final ModConfigSpec.BooleanValue RAIN_RATES_UPDATED;
    static final ModConfigSpec.IntValue MOSS_ODDS;
    static final ModConfigSpec.IntValue TOP_ODDS;
    static final ModConfigSpec.ConfigValue<List<? extends String>> PROJECTILES;
    static final ModConfigSpec.DoubleValue CHANCE_MULTIPLIER;
    static final ModConfigSpec.IntValue DIRECT;
    static final ModConfigSpec.IntValue SPLASH;

    static {
        var builder = new ModConfigSpec.Builder();
        builder.push("brickDamage");
        PROJECTILES = builder.comment("Projectile entity IDs, including namespace. An empty list disables projectile damage.")
                .defineListAllowEmpty("projectiles", List.of(CANNONBALL), () -> CANNONBALL,
                        value -> value instanceof String id && id.contains(":") && ResourceLocation.tryParse(id) != null);
        DIRECT = builder.comment("Base percent chance per direct hit to advance one stage or break an eroded brick.")
                .defineInRange("directPercent", 25, 0, 100);
        SPLASH = builder.comment("Base percent chance per surrounding brick. Splash stops at eroded.")
                .defineInRange("splashPercent", 10, 0, 100);
        CHANCE_MULTIPLIER = builder.comment("Scales direct and splash chances, including the final direct break. Set to 1.0 for unscaled rates.")
                .defineInRange("chanceMultiplier", 0.5, 0.0, 1.0);
        builder.pop();
        builder.push("rainMoss");
        RAIN_ENABLED = builder.comment("Allow direct rain to grow moss on exposed bricks.")
                .define("enabled", true);
        MOSS_ODDS = builder.comment("One chance in this many vanilla rain checks to become mossy.")
                .defineInRange("mossOneIn", 70, 1, Integer.MAX_VALUE);
        TOP_ODDS = builder.comment("One chance in this many vanilla rain checks to grow a mossy top.")
                .defineInRange("mossyTopOneIn", 352, 1, Integer.MAX_VALUE);
        RAIN_RATES_UPDATED = builder.comment("Tracks the one-time upgrade of the 1.2.13 default rain rates.")
                .define("ratesUpdated", false);
        builder.pop();
        CONFIG = builder.build();
    }

    @SubscribeEvent
    public static void updateRainDefaults(ServerStartingEvent event) {
        if (RAIN_RATES_UPDATED.getAsBoolean()) return;
        if (MOSS_ODDS.getAsInt() == 200 && TOP_ODDS.getAsInt() == 1000) {
            MOSS_ODDS.set(MOSS_ODDS.getDefault());
            TOP_ODDS.set(TOP_ODDS.getDefault());
        }
        RAIN_RATES_UPDATED.set(true);
        CONFIG.save();
    }

    // Some projectiles bounce or never explode. Do not retain them or their levels.
    private static final class Shot {
        final long tick;
        final ResourceLocation dimension;
        private LongOpenHashSet rolled;
        BlockPos pendingHit;

        Shot(ServerLevel level) {
            tick = level.getGameTime();
            dimension = level.dimension().location();
        }

        boolean succeeds(ServerLevel level, BlockPos pos, double chance) {
            // Count misses too, including repeated cannonball callbacks in the same tick.
            if (rolled == null) rolled = new LongOpenHashSet();
            return rolled.add(pos.asLong()) && level.random.nextDouble() < chance;
        }
    }

    private static final Map<Projectile, Shot> SHOTS = new WeakHashMap<>();

    private static Shot shotFor(Projectile projectile, ServerLevel level) {
        Shot shot = SHOTS.get(projectile);
        if (shot == null || shot.tick != level.getGameTime() || !shot.dimension.equals(level.dimension().location())) {
            shot = new Shot(level);
            SHOTS.put(projectile, shot);
        }
        return shot;
    }

    private static boolean supported(Projectile projectile) {
        return PROJECTILES.get().contains(BuiltInRegistries.ENTITY_TYPE.getKey(projectile.getType()).toString());
    }

    private static boolean mayDamage(ServerLevel level, Projectile projectile) {
        return !(projectile.getOwner() instanceof Mob mob) || EventHooks.canEntityGrief(level, mob);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void impact(ProjectileImpactEvent event) {
        Projectile projectile = event.getProjectile();
        if (!(projectile.level() instanceof ServerLevel level) || !supported(projectile)) return;
        Shot shot = shotFor(projectile, level);
        shot.pendingHit = null;
        if (!(event.getRayTraceResult() instanceof BlockHitResult hit) || hit.getType() != HitResult.Type.BLOCK) return;
        BlockPos pos = hit.getBlockPos().immutable();
        shot.pendingHit = pos;
        if (mayDamage(level, projectile)) advance(level, shot, pos, true, damageChance(true));
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void detonate(ExplosionEvent.Detonate event) {
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        var source = event.getExplosion().getDirectSourceEntity();
        if (source instanceof PrimedTnt || source instanceof MinecartTNT) {
            // TNT has no direct hit. Use only the vanilla blast list, once per detonation.
            applySplash(event, level, new Shot(level), true);
            return;
        }
        if (!(source instanceof Projectile projectile) || !supported(projectile)) {
            // Ordinary explosions cannot finish an eroded brick.
            event.getAffectedBlocks().removeIf(pos -> {
                Block block = loadedState(level, pos).getBlock();
                return BrickStages.supports(block) && BrickStages.next(block) == null;
            });
            return;
        }

        applySplash(event, level, shotFor(projectile, level), mayDamage(level, projectile));
    }

    private static void applySplash(ExplosionEvent.Detonate event, ServerLevel level, Shot shot, boolean allowed) {
        BlockPos center = shot.pendingHit;
        shot.pendingHit = null;
        boolean damage = allowed && event.getExplosion().interactsWithBlocks();
        double chance = damageChance(false);
        // Always shield masonry from ordinary destruction. Queue only successful rolls
        // so block updates cannot modify the explosion list while it is being filtered.
        List<BlockPos> changes = new ArrayList<>();
        event.getAffectedBlocks().removeIf(pos -> {
            Block block = loadedState(level, pos).getBlock();
            if (!BrickStages.supports(block)) return false;
            if (damage && !pos.equals(center) && BrickStages.next(block) != null
                    && shot.succeeds(level, pos, chance)) {
                changes.add(pos.immutable());
            }
            return true;
        });
        if (!damage) return;
        for (BlockPos pos : changes) {
            BlockState state = loadedState(level, pos);
            Block next = BrickStages.next(state.getBlock());
            if (next != null) level.setBlock(pos, next.withPropertiesOf(state), Block.UPDATE_ALL);
        }
        if (center != null) {
            // Scan the 26 neighbors with a reusable cursor. The shot already tracks duplicates.
            for (BlockPos pos : BlockPos.betweenClosed(center.offset(-1, -1, -1), center.offset(1, 1, 1))) {
                if (!pos.equals(center)) advance(level, shot, pos, false, chance);
            }
        }
    }

    // Modded explosions can include positions outside loaded chunks. Never request terrain for a damage check.
    private static BlockState loadedState(ServerLevel level, BlockPos pos) {
        LevelChunk chunk = level.getChunkSource().getChunkNow(pos.getX() >> 4, pos.getZ() >> 4);
        return chunk == null ? Blocks.AIR.defaultBlockState() : chunk.getBlockState(pos);
    }

    static double damageChance(boolean direct) {
        return (direct ? DIRECT : SPLASH).getAsInt() * CHANCE_MULTIPLIER.getAsDouble() / 100.0;
    }

    private static void advance(ServerLevel level, Shot shot, BlockPos pos, boolean direct, double chance) {
        BlockState state = loadedState(level, pos);
        if (!BrickStages.supports(state.getBlock())) return;
        Block next = BrickStages.next(state.getBlock());
        if (next == null && !direct) return;
        if (!shot.succeeds(level, pos, chance)) return;
        if (next == null) {
            level.destroyBlock(pos, false);
        } else {
            level.setBlock(pos.immutable(), next.withPropertiesOf(state), Block.UPDATE_ALL);
        }
    }

    private BrickDamage() {}
}
