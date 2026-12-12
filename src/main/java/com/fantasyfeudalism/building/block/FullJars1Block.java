package com.fantasyfeudalism.building.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

public class FullJars1Block extends Block {
    public static final DirectionProperty FACING = DirectionalBlock.FACING;

    public FullJars1Block() {
        super(BlockBehaviour.Properties.of().sound(SoundType.GLASS).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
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
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(3, 0, 6, 6, 5, 9), box(3.5, 5, 6.5, 5.5, 7, 8.5), box(7, 0, 2, 10, 5, 5), box(7.5, 5, 2.5, 9.5, 7, 4.5), box(7, 0, 9, 10, 5, 12), box(7.5, 5, 9.5, 9.5, 7, 11.5), box(12, 0, 8, 15, 5, 11),
                    box(12.5, 5, 8.5, 14.5, 7, 10.5), box(3, 0, 12, 6, 5, 15), box(3.5, 5, 12.5, 5.5, 7, 14.5));
            case NORTH -> Shapes.or(box(10, 0, 7, 13, 5, 10), box(10.5, 5, 7.5, 12.5, 7, 9.5), box(6, 0, 11, 9, 5, 14), box(6.5, 5, 11.5, 8.5, 7, 13.5), box(6, 0, 4, 9, 5, 7), box(6.5, 5, 4.5, 8.5, 7, 6.5), box(1, 0, 5, 4, 5, 8),
                    box(1.5, 5, 5.5, 3.5, 7, 7.5), box(10, 0, 1, 13, 5, 4), box(10.5, 5, 1.5, 12.5, 7, 3.5));
            case EAST -> Shapes.or(box(6, 0, 10, 9, 5, 13), box(6.5, 5, 10.5, 8.5, 7, 12.5), box(2, 0, 6, 5, 5, 9), box(2.5, 5, 6.5, 4.5, 7, 8.5), box(9, 0, 6, 12, 5, 9), box(9.5, 5, 6.5, 11.5, 7, 8.5), box(8, 0, 1, 11, 5, 4),
                    box(8.5, 5, 1.5, 10.5, 7, 3.5), box(12, 0, 10, 15, 5, 13), box(12.5, 5, 10.5, 14.5, 7, 12.5));
            case WEST -> Shapes.or(box(7, 0, 3, 10, 5, 6), box(7.5, 5, 3.5, 9.5, 7, 5.5), box(11, 0, 7, 14, 5, 10), box(11.5, 5, 7.5, 13.5, 7, 9.5), box(4, 0, 7, 7, 5, 10), box(4.5, 5, 7.5, 6.5, 7, 9.5), box(5, 0, 12, 8, 5, 15),
                    box(5.5, 5, 12.5, 7.5, 7, 14.5), box(1, 0, 3, 4, 5, 6), box(1.5, 5, 3.5, 3.5, 7, 5.5));
            case UP -> Shapes.or(box(10, 6, 0, 13, 9, 5), box(10.5, 6.5, 5, 12.5, 8.5, 7), box(6, 2, 0, 9, 5, 5), box(6.5, 2.5, 5, 8.5, 4.5, 7), box(6, 9, 0, 9, 12, 5), box(6.5, 9.5, 5, 8.5, 11.5, 7), box(1, 8, 0, 4, 11, 5),
                    box(1.5, 8.5, 5, 3.5, 10.5, 7), box(10, 12, 0, 13, 15, 5), box(10.5, 12.5, 5, 12.5, 14.5, 7));
            case DOWN -> Shapes.or(box(10, 7, 11, 13, 10, 16), box(10.5, 7.5, 9, 12.5, 9.5, 11), box(6, 11, 11, 9, 14, 16), box(6.5, 11.5, 9, 8.5, 13.5, 11), box(6, 4, 11, 9, 7, 16), box(6.5, 4.5, 9, 8.5, 6.5, 11), box(1, 5, 11, 4, 8, 16),
                    box(1.5, 5.5, 9, 3.5, 7.5, 11), box(10, 1, 11, 13, 4, 16), box(10.5, 1.5, 9, 12.5, 3.5, 11));
        };
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return super.getStateForPlacement(context).setValue(FACING, context.getNearestLookingDirection().getOpposite());
    }

    public BlockState rotate(BlockState state, Rotation rot) {
        return state.setValue(FACING, rot.rotate(state.getValue(FACING)));
    }

    public BlockState mirror(BlockState state, Mirror mirrorIn) {
        return state.rotate(mirrorIn.getRotation(state.getValue(FACING)));
    }
}
