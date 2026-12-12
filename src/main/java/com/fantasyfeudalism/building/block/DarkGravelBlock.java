package com.fantasyfeudalism.building.block;

import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.core.BlockPos;

import com.mojang.serialization.MapCodec;

public class DarkGravelBlock extends FallingBlock {
    public static final MapCodec<DarkGravelBlock> CODEC = simpleCodec(properties -> new DarkGravelBlock());

    public MapCodec<DarkGravelBlock> codec() {
        return CODEC;
    }

    public DarkGravelBlock() {
        super(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).sound(SoundType.SAND).strength(1f, 0.6f));
    }

    @Override
    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 15;
    }
}
