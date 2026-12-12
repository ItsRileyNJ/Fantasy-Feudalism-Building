package com.fantasyfeudalism.building.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.core.BlockPos;

public class Jars2Block extends Block {
    public Jars2Block() {
        super(BlockBehaviour.Properties.of().sound(SoundType.GLASS).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
    }

    @Override
    public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
        return true;
    }

    @Override
    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 0;
    }

    @Override
    public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return Shapes.or(box(3, 0, 6, 9, 3, 9), box(12, 0, 9.5, 14, 2, 11.5), box(7, 0, 10, 10, 5, 13), box(7.5, 5, 10.5, 9.5, 7, 12.5), box(1, 0, 12, 4, 5, 15), box(1.5, 5, 12.5, 3.5, 7, 14.5), box(1, 0, 2, 4, 5, 5), box(1.5, 5, 2.5, 3.5, 7, 4.5),
                box(9, 0, 5, 16, 0.1, 9), box(10, 0, 1, 13, 5, 4), box(10.5, 5, 1.5, 12.5, 7, 3.5));
    }
}
