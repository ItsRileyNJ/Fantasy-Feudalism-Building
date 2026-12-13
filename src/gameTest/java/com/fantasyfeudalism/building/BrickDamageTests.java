package com.fantasyfeudalism.building;

import static com.fantasyfeudalism.building.init.BuildingBlocks.*;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.projectile.Snowball;
import net.minecraft.world.level.Explosion;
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
        h.assertTrue(checked == 72, "Mapped " + checked + " brick variants");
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
        try {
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
        level.setBlockAndUpdate(center, GABBRO_BRICKS.get().defaultBlockState());
        level.setBlockAndUpdate(side, TRACHYTE_BRICKS.get().defaultBlockState());
        try {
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
            BrickDamage.PROJECTILES.set(old);
            BrickDamage.DIRECT.set(direct);
            BrickDamage.SPLASH.set(splash);
        }
        h.runAfterDelay(1, () -> {
            try {
                BrickDamage.PROJECTILES.set(List.of("minecraft:snowball"));
                BrickDamage.DIRECT.set(100);
                EventHooks.onProjectileImpact(shot, hit);
                EventHooks.onProjectileImpact(shot, hit);
                h.assertTrue(level.getBlockState(center).is(CRACKED_GABBRO_BRICKS.get()), "Expected one new roll next tick");
            } finally {
                BrickDamage.PROJECTILES.set(old);
                BrickDamage.DIRECT.set(direct);
            }
            h.succeed();
        });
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
        try {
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
        } finally {
            BrickDamage.DIRECT.set(direct);
            BrickDamage.SPLASH.set(splash);
        }
        h.succeed();
    }
}
