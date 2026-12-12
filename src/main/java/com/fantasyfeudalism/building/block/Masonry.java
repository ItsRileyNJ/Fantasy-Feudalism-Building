package com.fantasyfeudalism.building.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;

/** Each registration needs its own mutable properties. Preserve the original light and blast overrides. */
public final class Masonry {
    private Masonry() {}

    public static Properties toolStone() {
        return Properties.of().mapColor(MapColor.STONE).sound(SoundType.STONE).strength(1.7f, 10f).requiresCorrectToolForDrops();
    }

    public static Properties stone() {
        return Properties.of().mapColor(MapColor.STONE).sound(SoundType.STONE).strength(1.7f, 10f);
    }

    public static Properties wall() {
        return Properties.of().mapColor(MapColor.STONE).sound(SoundType.STONE).strength(1.7f, 10f)
                .noOcclusion().isRedstoneConductor((bs, br, bp) -> false).forceSolidOn();
    }

    public static Properties gravel() {
        return Properties.of().mapColor(MapColor.STONE).sound(SoundType.SAND).strength(1f, 0.6f);
    }

    public static Properties openGravel() {
        return Properties.of().mapColor(MapColor.STONE).sound(SoundType.SAND).strength(1f, 0.6f)
                .noOcclusion().isRedstoneConductor((bs, br, bp) -> false);
    }

    public static Properties plainToolStone() {
        return Properties.of().sound(SoundType.STONE).strength(1.7f, 10f).requiresCorrectToolForDrops();
    }

    public static Properties unbreakable() {
        return Properties.of().mapColor(MapColor.STONE).sound(SoundType.STONE).strength(-1, 3600000);
    }

    public static Properties grass() {
        return Properties.of().mapColor(MapColor.GRASS).sound(SoundType.GRAVEL).strength(1f, 10f);
    }

    public static final class Solid extends Block {

        public Solid(Properties properties) {
            super(properties);
        }

        @Override
        public int getLightBlock(BlockState state, BlockGetter level, BlockPos pos) {
            return 15;
        }
    }

    public static final class Stairs extends StairBlock {
        private final float resistance;
        public Stairs(Properties properties, float resistance) {
            super(Blocks.AIR.defaultBlockState(), properties);
            this.resistance = resistance;
        }

        @Override
        public float getExplosionResistance() {
            return resistance;
        }

        @Override
        public int getLightBlock(BlockState state, BlockGetter level, BlockPos pos) {
            return 0;
        }
    }

    public static final class Wall extends WallBlock {

        public Wall(Properties properties) {
            super(properties);
        }

        @Override
        public int getLightBlock(BlockState state, BlockGetter level, BlockPos pos) {
            return 0;
        }
    }

    public static final class Slab extends SlabBlock {

        public Slab(Properties properties) {
            super(properties);
        }

        @Override
        public int getLightBlock(BlockState state, BlockGetter level, BlockPos pos) {
            return 0;
        }
    }
}
