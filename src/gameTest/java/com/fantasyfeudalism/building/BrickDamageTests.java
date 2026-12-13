package com.fantasyfeudalism.building;

import static com.fantasyfeudalism.building.init.BuildingBlocks.*;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.projectile.Snowball;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(BuildingMod.MODID)
@PrefixGameTestTemplate(false)
public final class BrickDamageTests {
    @GameTest(template = "empty")
    public static void tntStages(GameTestHelper h) {
        var level = h.getLevel();
        // Keep actual explosions clear of other test structures.
        var pos = h.absolutePos(new BlockPos(3, 2, 3)).atY(100);
        var glass = pos.above(2);
        int splash = BrickDamage.SPLASH.get();
        double multiplier = BrickDamage.CHANCE_MULTIPLIER.get();
        try {
            BrickDamage.CHANCE_MULTIPLIER.set(1.0);
            level.setBlockAndUpdate(pos, REINFORCED_STONE_BRICKS.get().defaultBlockState());
            level.setBlockAndUpdate(glass, Blocks.GLASS.defaultBlockState());
            for (int i = 0; i < 4; i++) {
                BrickDamage.SPLASH.set(i == 0 ? 0 : 100);
                var tnt = new PrimedTnt(level, pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, null);
                tnt.setDeltaMovement(0, 0, 0);
                tnt.setFuse(1);
                tnt.tick();
                Block expected = switch (i) {
                    case 0 -> REINFORCED_STONE_BRICKS.get();
                    case 1 -> CRACKED_REINFORCED_STONE_BRICKS.get();
                    default -> ERODED_REINFORCED_STONE_BRICKS.get();
                };
                h.assertTrue(level.getBlockState(pos).is(expected), "Wrong stage after TNT blast " + i);
                h.assertTrue(level.getBlockState(glass).isAir(), "TNT did not break vanilla glass");
            }
            var stairs = MOSSY_GABBRO_BRICK_STAIRS.get().defaultBlockState()
                    .setValue(net.minecraft.world.level.block.StairBlock.FACING, Direction.WEST);
            level.setBlockAndUpdate(pos, stairs);
            var cart = net.minecraft.world.entity.EntityType.TNT_MINECART.create(level);
            var blast = new Explosion(level, cart, pos.getX(), pos.getY(), pos.getZ(),
                    4, false, Explosion.BlockInteraction.DESTROY, List.of(pos, pos, glass));
            EventHooks.onExplosionDetonate(level, blast, new java.util.ArrayList<>(), 8);
            h.assertTrue(level.getBlockState(pos).equals(MOSSY_CRACKED_GABBRO_BRICK_STAIRS.get()
                    .withPropertiesOf(stairs)), "TNT minecart skipped a stage or changed stair properties");
            h.assertTrue(blast.getToBlow().equals(List.of(glass)), "Incorrect TNT minecart filtering");
        } finally {
            BrickDamage.SPLASH.set(splash);
            BrickDamage.CHANCE_MULTIPLIER.set(multiplier);
            level.removeBlock(pos, false);
            level.removeBlock(glass, false);
        }
        h.succeed();
    }

    @GameTest(template = "empty")
    public static void damageDoesNotLoadChunks(GameTestHelper h) {
        var level = h.getLevel();
        var pos = h.absolutePos(new BlockPos(3, 2, 3)).offset(16384, 0, 0);
        h.assertFalse(level.hasChunkAt(pos), "Expected unloaded test position");
        var old = BrickDamage.PROJECTILES.get();
        try {
            var shot = new Snowball(net.minecraft.world.entity.EntityType.SNOWBALL, level);
            BrickDamage.PROJECTILES.set(List.of("minecraft:snowball"));
            EventHooks.onProjectileImpact(shot, new BlockHitResult(pos.getCenter(), Direction.UP, pos, false));
            var blast = new Explosion(level, shot, pos.getX(), pos.getY(), pos.getZ(),
                    2, false, Explosion.BlockInteraction.DESTROY, List.of(pos, pos.east()));
            EventHooks.onExplosionDetonate(level, blast, new java.util.ArrayList<>(), 4);
            BrickDamage.PROJECTILES.set(List.of());
            EventHooks.onExplosionDetonate(level, blast, new java.util.ArrayList<>(), 4);
            h.assertFalse(level.hasChunkAt(pos), "Damage check loaded a distant chunk");
        } finally {
            BrickDamage.PROJECTILES.set(old);
        }
        h.succeed();
    }

    @GameTest(template = "empty")
    public static void rainWeathering(GameTestHelper h) {
        var level = h.getLevel();
        // Use a column above the test structure so its barrier roof cannot intercept rain.
        var pos = h.absolutePos(new BlockPos(3, 2, 3)).atY(70);
        var roof = pos.above(3);
        var original = level.getBlockState(pos);
        var cover = level.getBlockState(roof);
        float rain = level.getRainLevel(1);
        boolean enabled = BrickDamage.RAIN_ENABLED.get();
        int first = BrickDamage.MOSS_ODDS.get(), second = BrickDamage.TOP_ODDS.get();
        try {
            BrickDamage.MOSS_ODDS.set(1);
            BrickDamage.TOP_ODDS.set(1);
            BrickDamage.RAIN_ENABLED.set(true);
            level.setBlockAndUpdate(pos, REINFORCED_STONE_BRICKS.get().defaultBlockState());
            level.setRainLevel(0);
            level.tickPrecipitation(pos);
            h.assertTrue(level.getBlockState(pos).is(REINFORCED_STONE_BRICKS.get()), "Dry weather");
            level.setRainLevel(1);
            h.assertTrue(level.isRainingAt(pos.above()), "Test column needs rain");
            level.setBlockAndUpdate(roof, Blocks.GLASS.defaultBlockState());
            level.tickPrecipitation(pos);
            h.assertTrue(level.getBlockState(pos).is(REINFORCED_STONE_BRICKS.get()), "Glass roof");
            level.setBlockAndUpdate(roof, cover);
            BrickDamage.RAIN_ENABLED.set(false);
            level.tickPrecipitation(pos);
            h.assertTrue(level.getBlockState(pos).is(REINFORCED_STONE_BRICKS.get()), "Disabled weathering");
            BrickDamage.RAIN_ENABLED.set(true);
            level.tickPrecipitation(pos);
            h.assertTrue(level.getBlockState(pos).is(MOSSY_REINFORCED_BRICK.get()), "First rain stage");
            level.tickPrecipitation(pos);
            h.assertTrue(level.getBlockState(pos).is(MOSSY_TOP_REINFORCED_STONE_BRICKS.get()), "Second rain stage");
            level.tickPrecipitation(pos);
            h.assertTrue(level.getBlockState(pos).is(MOSSY_TOP_REINFORCED_STONE_BRICKS.get()), "Top must be stable");
            level.setBlockAndUpdate(pos, Blocks.STONE_BRICKS.defaultBlockState());
            level.tickPrecipitation(pos);
            h.assertTrue(level.getBlockState(pos).is(Blocks.STONE_BRICKS), "Vanilla block changed");
            int paths = 0;
            for (var entry : REGISTRY.getEntries()) {
                String id = entry.getId().getPath();
                if (id.contains("mossy") || !BrickStages.supports(entry.get())) continue;
                var state = entry.get().defaultBlockState();
                level.setBlockAndUpdate(pos, state);
                level.tickPrecipitation(pos);
                var moss = level.getBlockState(pos);
                if (moss.is(entry.get())) continue;
                paths++;
                String mossId = BuiltInRegistries.BLOCK.getKey(moss.getBlock()).getPath();
                h.assertTrue(mossId.contains("mossy") && !mossId.contains("top"), "Skipped moss for " + id);
                level.tickPrecipitation(pos);
                var top = level.getBlockState(pos);
                String topId = BuiltInRegistries.BLOCK.getKey(top.getBlock()).getPath();
                h.assertTrue(topId.startsWith("mossy_top_"), "Missing mossy top for " + id);
                for (var result : List.of(moss, top)) {
                    String finish = BuiltInRegistries.BLOCK.getKey(result.getBlock()).getPath();
                    h.assertTrue(finish.contains("cracked") == id.contains("cracked")
                            && finish.contains("eroded") == id.contains("eroded"), "Changed damage for " + id);
                    h.assertTrue(result.getValues().equals(state.getValues()), "Changed shape for " + id);
                }
            }
            h.assertTrue(paths == 26, "Weathered " + paths + " brick variants");
            if (ModList.get().isLoaded("vertical_slabs_everywhere")) {
                var slab = vertical("reinforced_stone_brick_slabs").defaultBlockState();
                level.setBlockAndUpdate(pos, slab);
                level.tickPrecipitation(pos);
                level.tickPrecipitation(pos);
                h.assertTrue(level.getBlockState(pos).equals(vertical("mossy_top_reinforced_stone_brick_slabs")
                        .withPropertiesOf(slab)), "Vertical slab weathering");
            }
        } finally {
            level.setBlockAndUpdate(roof, cover);
            level.setBlockAndUpdate(pos, original);
            level.setRainLevel(rain);
            BrickDamage.RAIN_ENABLED.set(enabled);
            BrickDamage.MOSS_ODDS.set(first);
            BrickDamage.TOP_ODDS.set(second);
        }
        h.succeed();
    }

    @GameTest(template = "empty")
    public static void damageRates(GameTestHelper h) {
        int direct = BrickDamage.DIRECT.get(), splash = BrickDamage.SPLASH.get();
        double multiplier = BrickDamage.CHANCE_MULTIPLIER.get();
        try {
            BrickDamage.DIRECT.set(BrickDamage.DIRECT.getDefault());
            BrickDamage.SPLASH.set(BrickDamage.SPLASH.getDefault());
            BrickDamage.CHANCE_MULTIPLIER.set(BrickDamage.CHANCE_MULTIPLIER.getDefault());
            h.assertTrue(BrickDamage.damageChance(true) == 0.125, "Expected 12.5% direct damage");
            h.assertTrue(BrickDamage.damageChance(false) == 0.05, "Expected 5% splash damage");
            BrickDamage.DIRECT.set(15);
            BrickDamage.SPLASH.set(0);
            h.assertTrue(BrickDamage.damageChance(true) == 0.075, "Fractional custom chance lost");
            h.assertTrue(BrickDamage.damageChance(false) == 0.0, "Disabled splash enabled");
        } finally {
            BrickDamage.CHANCE_MULTIPLIER.set(multiplier);
            BrickDamage.DIRECT.set(direct);
            BrickDamage.SPLASH.set(splash);
        }
        h.succeed();
    }

    @GameTest(template = "empty")
    public static void stageProperties(GameTestHelper h) {
        int checked = 0;
        for (var entry : REGISTRY.getEntries()) {
            var block = entry.get();
            String id = entry.getId().getPath();
            boolean brick = id.contains("brick") || id.contains("trachyte_wall")
                    || id.contains("trachyte_stairs") || id.contains("reinforced_slabs");
            h.assertTrue(BrickStages.supports(block) == brick, id);
            if (!brick) continue;
            checked++;
            int steps = id.contains("eroded") ? 0 : id.contains("cracked") ? 1 : 2;
            for (var state : block.getStateDefinition().getPossibleStates()) {
                var current = state;
                for (int i = 0; i < steps; i++) {
                    var next = BrickStages.next(current.getBlock());
                    h.assertTrue(next != null, "Early destruction of " + state);
                    current = next.withPropertiesOf(current);
                    h.assertTrue(current.getValues().equals(state.getValues()), "Shape changed for " + state);
                }
                if (id.contains("reinforced")) {
                    String last = BuiltInRegistries.BLOCK.getKey(current.getBlock()).getPath();
                    h.assertTrue(last.contains("mossy") == id.contains("mossy"), "Wrong finish for " + id);
                }
                h.assertTrue(BrickStages.next(current.getBlock()) == null, "Wrong stage count for " + state);
            }
        }
        h.assertTrue(checked == 88, "Mapped " + checked + " brick variants");
        h.assertFalse(BrickStages.supports(Blocks.BRICKS), "Vanilla bricks included");
        h.succeed();
    }

    @GameTest(template = "empty")
    public static void repeatedHits(GameTestHelper h) {
        var level = h.getLevel();
        var center = h.absolutePos(new BlockPos(3, 2, 3));
        var side = center.east();
        var vanilla = center.west();
        var old = BrickDamage.PROJECTILES.get();
        int direct = BrickDamage.DIRECT.get(), splash = BrickDamage.SPLASH.get();
        double multiplier = BrickDamage.CHANCE_MULTIPLIER.get();
        try {
            BrickDamage.CHANCE_MULTIPLIER.set(1.0);
            level.setBlockAndUpdate(center, GABBRO_BRICKS.get().defaultBlockState());
            level.setBlockAndUpdate(side, TRACHYTE_BRICKS.get().defaultBlockState());
            level.setBlockAndUpdate(vanilla, Blocks.BRICKS.defaultBlockState());
            BrickDamage.DIRECT.set(100);
            BrickDamage.SPLASH.set(100);
            BrickDamage.PROJECTILES.set(List.of());
            var hit = new BlockHitResult(center.getCenter(), Direction.UP, center, false);
            EventHooks.onProjectileImpact(new Snowball(net.minecraft.world.entity.EntityType.SNOWBALL, level), hit);
            h.assertTrue(level.getBlockState(center).is(GABBRO_BRICKS.get()), "Unlisted hit");
            BrickDamage.PROJECTILES.set(List.of("minecraft:snowball"));
            for (int i = 0; i < 4; i++) {
                BrickDamage.DIRECT.set(i == 0 ? 0 : 100);
                var shot = new Snowball(net.minecraft.world.entity.EntityType.SNOWBALL, level);
                EventHooks.onProjectileImpact(shot, hit);
                var blast = new Explosion(level, shot, center.getX(), center.getY(), center.getZ(),
                        2, false, Explosion.BlockInteraction.DESTROY, List.of(center, side, side, vanilla));
                EventHooks.onExplosionDetonate(level, blast, new java.util.ArrayList<>(), 4);
                var expected = switch (i) {
                    case 0 -> GABBRO_BRICKS.get();
                    case 1 -> CRACKED_GABBRO_BRICKS.get();
                    case 2 -> ERODED_GABBRO_BRICKS.get();
                    default -> Blocks.AIR;
                };
                h.assertTrue(level.getBlockState(center).is(expected), "Incorrect direct stage " + i);
                h.assertTrue(level.getBlockState(side).is(i == 0 ? CRACKED_TRACHYTE_BRICKS.get()
                        : ERODED_TRACHYTE_BRICKS.get()), "Incorrect splash stage " + i);
                h.assertTrue(blast.getToBlow().contains(vanilla) && !blast.getToBlow().contains(side)
                        && (i == 3 || !blast.getToBlow().contains(center)), "Explosion filtering");
            }
        } finally {
            BrickDamage.CHANCE_MULTIPLIER.set(multiplier);
            BrickDamage.PROJECTILES.set(old);
            BrickDamage.DIRECT.set(direct);
            BrickDamage.SPLASH.set(splash);
        }
        h.succeed();
    }

    @GameTest(template = "empty")
    public static void duplicateCallbacks(GameTestHelper h) {
        var level = h.getLevel();
        var center = h.absolutePos(new BlockPos(3, 2, 3));
        var side = center.east();
        var shot = new Snowball(net.minecraft.world.entity.EntityType.SNOWBALL, level);
        var hit = new BlockHitResult(center.getCenter(), Direction.UP, center, false);
        var old = BrickDamage.PROJECTILES.get();
        int direct = BrickDamage.DIRECT.get(), splash = BrickDamage.SPLASH.get();
        double multiplier = BrickDamage.CHANCE_MULTIPLIER.get();
        level.setBlockAndUpdate(center, GABBRO_BRICKS.get().defaultBlockState());
        level.setBlockAndUpdate(side, TRACHYTE_BRICKS.get().defaultBlockState());
        try {
            BrickDamage.CHANCE_MULTIPLIER.set(1.0);
            BrickDamage.PROJECTILES.set(List.of("minecraft:snowball"));
            for (int i = 0; i < 3; i++) {
                BrickDamage.DIRECT.set(i == 0 ? 0 : 100);
                BrickDamage.SPLASH.set(100);
                EventHooks.onProjectileImpact(shot, hit);
                var blast = new Explosion(level, shot, center.getX(), center.getY(), center.getZ(),
                        2, false, Explosion.BlockInteraction.DESTROY, List.of(center, side));
                EventHooks.onExplosionDetonate(level, blast, new java.util.ArrayList<>(), 4);
                h.assertTrue(blast.getToBlow().isEmpty(), "Repeat blast bypassed protection");
            }
            EventHooks.onProjectileImpact(shot, new BlockHitResult(side.getCenter(), Direction.UP, side, false));
            h.assertTrue(level.getBlockState(center).is(GABBRO_BRICKS.get()), "Retried a failed direct roll");
            h.assertTrue(level.getBlockState(side).is(CRACKED_TRACHYTE_BRICKS.get()), "Repeated splash or direct roll");
        } finally {
            BrickDamage.CHANCE_MULTIPLIER.set(multiplier);
            BrickDamage.PROJECTILES.set(old);
            BrickDamage.DIRECT.set(direct);
            BrickDamage.SPLASH.set(splash);
        }
        h.runAfterDelay(1, () -> {
            try {
                BrickDamage.CHANCE_MULTIPLIER.set(1.0);
                BrickDamage.PROJECTILES.set(List.of("minecraft:snowball"));
                BrickDamage.DIRECT.set(100);
                EventHooks.onProjectileImpact(shot, hit);
                EventHooks.onProjectileImpact(shot, hit);
                h.assertTrue(level.getBlockState(center).is(CRACKED_GABBRO_BRICKS.get()), "Expected one new roll next tick");
            } finally {
                BrickDamage.CHANCE_MULTIPLIER.set(multiplier);
                BrickDamage.PROJECTILES.set(old);
                BrickDamage.DIRECT.set(direct);
            }
            h.succeed();
        });
    }

    private static Block vertical(String path) {
        return BuiltInRegistries.BLOCK.getOptional(ResourceLocation.fromNamespaceAndPath(
                "v_slab_compat", "fantasy_feudalism/" + path + "_vertical_slab")).orElseThrow();
    }

    @GameTest(template = "empty")
    public static void verticalReinforcedSlabs(GameTestHelper h) {
        if (!ModList.get().isLoaded("vertical_slabs_everywhere")) {
            h.succeed();
            return;
        }
        var plain = vertical("reinforced_stone_brick_slabs");
        var cracked = vertical("cracked_reinforced_stone_brick_slabs");
        var eroded = vertical("eroded_reinforced_stone_brick_slabs");
        var mossy = vertical("mossy_reinforced_stone_brick_slabs");
        var crackedMossy = vertical("cracked_mossy_reinforced_stone_brick_slabs");
        var erodedMossy = vertical("eroded_mossy_reinforced_stone_brick_slabs");
        var mossyTop = vertical("mossy_top_cracked_reinforced_slabs");
        h.assertFalse(BrickStages.supports(vertical("gabbro_brick_slabs")), "Unrelated vertical slab");
        var level = h.getLevel();
        var center = h.absolutePos(new BlockPos(3, 2, 3));
        var side = center.east();
        var old = BrickDamage.PROJECTILES.get();
        int direct = BrickDamage.DIRECT.get(), splash = BrickDamage.SPLASH.get();
        double multiplier = BrickDamage.CHANCE_MULTIPLIER.get();
        try {
            BrickDamage.CHANCE_MULTIPLIER.set(1.0);
            BrickDamage.PROJECTILES.set(List.of("minecraft:snowball"));
            BrickDamage.DIRECT.set(100);
            BrickDamage.SPLASH.set(100);
            for (var path : List.of(List.of(plain, cracked, eroded), List.of(mossy, crackedMossy, erodedMossy),
                    List.of(mossyTop, erodedMossy))) {
                for (var state : path.getFirst().getStateDefinition().getPossibleStates()) {
                    level.setBlockAndUpdate(center, state);
                    level.setBlockAndUpdate(side, state);
                    for (int i = 1; i <= path.size(); i++) {
                        var shot = new Snowball(net.minecraft.world.entity.EntityType.SNOWBALL, level);
                        EventHooks.onProjectileImpact(shot, new BlockHitResult(center.getCenter(), Direction.UP, center, false));
                        var blast = new Explosion(level, shot, center.getX(), center.getY(), center.getZ(),
                                2, false, Explosion.BlockInteraction.DESTROY, List.of(center, side));
                        EventHooks.onExplosionDetonate(level, blast, new java.util.ArrayList<>(), 4);
                        var expected = path.get(Math.min(i, path.size() - 1)).withPropertiesOf(state);
                        h.assertTrue(level.getBlockState(side).equals(expected) && !blast.getToBlow().contains(side),
                                "Incorrect vertical splash stage " + i + " for " + state);
                        var target = i == path.size() ? state.getFluidState().createLegacyBlock() : expected;
                        h.assertTrue(level.getBlockState(center).equals(target),
                                "Incorrect vertical direct stage " + i + " for " + state + " got " + level.getBlockState(center));
                    }
                }
            }
        } finally {
            BrickDamage.CHANCE_MULTIPLIER.set(multiplier);
            BrickDamage.PROJECTILES.set(old);
            BrickDamage.DIRECT.set(direct);
            BrickDamage.SPLASH.set(splash);
        }
        h.succeed();
    }

    @GameTest(template = "empty")
    public static void cannonball(GameTestHelper h) {
        if (!ModList.get().isLoaded("supplementaries")) {
            h.succeed();
            return;
        }
        var level = h.getLevel();
        var center = h.absolutePos(new BlockPos(3, 2, 3));
        var type = BuiltInRegistries.ENTITY_TYPE.getOptional(ResourceLocation.parse("supplementaries:cannonball")).orElseThrow();
        int direct = BrickDamage.DIRECT.get(), splash = BrickDamage.SPLASH.get();
        double multiplier = BrickDamage.CHANCE_MULTIPLIER.get();
        try {
            BrickDamage.CHANCE_MULTIPLIER.set(1.0);
            BrickDamage.DIRECT.set(100);
            BrickDamage.SPLASH.set(100);
            for (int n = 0; n < 20; n++) {
                level.setBlockAndUpdate(center, REINFORCED_STONE_BRICKS.get().defaultBlockState());
                level.setBlockAndUpdate(center.east(), GABBRO_BRICKS.get().defaultBlockState());
                var ball = type.create(level);
                ball.setPos(center.getCenter().add(0, 0, -1.5));
                ball.setDeltaMovement(0, 0, 2.5);
                ball.tick();
                h.assertTrue(level.getBlockState(center).is(CRACKED_REINFORCED_STONE_BRICKS.get()), "Cannon direct hit " + level.getBlockState(center) + " " + ball.position() + " " + BrickDamage.PROJECTILES.get());
                h.assertTrue(level.getBlockState(center.east()).is(CRACKED_GABBRO_BRICKS.get()), "Cannon splash");
                ball.discard();
            }
            if (ModList.get().isLoaded("vertical_slabs_everywhere")) {
                level.setBlockAndUpdate(center, vertical("reinforced_stone_brick_slabs").defaultBlockState());
                level.setBlockAndUpdate(center.east(), vertical("mossy_reinforced_stone_brick_slabs").defaultBlockState());
                for (int n = 0; n < 3; n++) {
                    var ball = type.create(level);
                    ball.setPos(center.getCenter().add(0, 0, -1.5));
                    ball.setDeltaMovement(0, 0, 2.5);
                    ball.tick();
                    ball.discard();
                    Block expected = switch (n) {
                        case 0 -> vertical("cracked_reinforced_stone_brick_slabs");
                        case 1 -> vertical("eroded_reinforced_stone_brick_slabs");
                        default -> Blocks.AIR;
                    };
                    h.assertTrue(level.getBlockState(center).is(expected), "Vertical cannon hit " + n);
                    h.assertTrue(level.getBlockState(center.east()).is(vertical(n == 0
                            ? "cracked_mossy_reinforced_stone_brick_slabs"
                            : "eroded_mossy_reinforced_stone_brick_slabs")), "Vertical cannon splash " + n);
                }
            }
        } finally {
            BrickDamage.CHANCE_MULTIPLIER.set(multiplier);
            BrickDamage.DIRECT.set(direct);
            BrickDamage.SPLASH.set(splash);
        }
        h.succeed();
    }
}
