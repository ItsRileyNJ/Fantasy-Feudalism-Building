package com.fantasyfeudalism.building.block;

import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Blocks;

public class CrackedReinforcedStoneBrickStairsBlock extends StairBlock {
    public CrackedReinforcedStoneBrickStairsBlock() {
        super(Blocks.AIR.defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).sound(SoundType.STONE).strength(1.7f, 10f).requiresCorrectToolForDrops());
    }

    @Override
    public float getExplosionResistance() {
        return 10f;
    }
}
