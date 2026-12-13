package com.fantasyfeudalism.building;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.block.Block;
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

@EventBusSubscriber(modid = BuildingMod.MODID)
public final class BrickDamage {
    private static final String CANNONBALL = "supplementaries:cannonball";
    static final ModConfigSpec CONFIG;
    static final ModConfigSpec.ConfigValue<List<? extends String>> PROJECTILES;
    static final ModConfigSpec.IntValue DIRECT;
    static final ModConfigSpec.IntValue SPLASH;

    static {
        var builder = new ModConfigSpec.Builder();
        builder.push("brickDamage");
        PROJECTILES = builder.comment("Projectile entity IDs, including namespace. An empty list disables projectile damage.")
                .defineListAllowEmpty("projectiles", List.of(CANNONBALL), () -> CANNONBALL,
                        value -> value instanceof String id && id.contains(":") && ResourceLocation.tryParse(id) != null);
        DIRECT = builder.comment("Percent chance per direct hit to advance one stage or break an eroded brick.")
                .defineInRange("directPercent", 25, 0, 100);
        SPLASH = builder.comment("Percent chance per surrounding brick. Splash stops at eroded.")
                .defineInRange("splashPercent", 10, 0, 100);
        builder.pop();
        CONFIG = builder.build();
    }

    // Some projectiles bounce or never explode. Do not retain them or their levels.
    private record Impact(BlockPos pos, long tick) {}
    private static final Map<Projectile, Impact> IMPACTS = new WeakHashMap<>();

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
        IMPACTS.remove(projectile);
        if (!(event.getRayTraceResult() instanceof BlockHitResult hit) || hit.getType() != HitResult.Type.BLOCK) return;
        BlockPos pos = hit.getBlockPos().immutable();
        IMPACTS.put(projectile, new Impact(pos, level.getGameTime()));
        if (mayDamage(level, projectile)) advance(level, pos, true);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void detonate(ExplosionEvent.Detonate event) {
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        if (!(event.getExplosion().getDirectSourceEntity() instanceof Projectile projectile) || !supported(projectile)) {
            // Ordinary explosions cannot finish an eroded brick.
            event.getAffectedBlocks().removeIf(pos -> {
                Block block = level.getBlockState(pos).getBlock();
                return BrickStages.supports(block) && BrickStages.next(block) == null;
            });
            return;
        }

        // Supplementaries consumes this same mutable list when destroying blocks.
        // Remove masonry before rolling, even if its damage roll fails.
        Set<BlockPos> splash = new HashSet<>();
        event.getAffectedBlocks().removeIf(pos -> {
            if (!BrickStages.supports(level.getBlockState(pos).getBlock())) return false;
            splash.add(pos.immutable());
            return true;
        });
        Impact hit = IMPACTS.remove(projectile);
        if (!mayDamage(level, projectile) || !event.getExplosion().interactsWithBlocks()) return;
        if (hit != null && hit.tick() == level.getGameTime()) {
            // Include the immediate neighbors even when blast resistance stops propagation.
            BlockPos center = hit.pos();
            for (BlockPos pos : BlockPos.betweenClosed(center.offset(-1, -1, -1), center.offset(1, 1, 1))) {
                if (level.hasChunkAt(pos)) splash.add(pos.immutable());
            }
            splash.remove(center);
        }
        for (BlockPos pos : splash) advance(level, pos, false);
    }

    private static void advance(ServerLevel level, BlockPos pos, boolean direct) {
        BlockState state = level.getBlockState(pos);
        if (!BrickStages.supports(state.getBlock())) return;
        Block next = BrickStages.next(state.getBlock());
        if (next == null && !direct) return;
        if (level.random.nextInt(100) >= (direct ? DIRECT : SPLASH).get()) return;
        if (next == null) {
            level.destroyBlock(pos, false);
        } else {
            level.setBlock(pos, next.withPropertiesOf(state), Block.UPDATE_ALL);
        }
    }

    private BrickDamage() {}
}
