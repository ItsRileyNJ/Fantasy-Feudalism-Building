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
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import com.fantasyfeudalism.building.init.BuildingBlocks;

public class JarsSmallGroupBlock extends Block {
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;

    public JarsSmallGroupBlock() {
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
            default -> Shapes.or(box(7, 0, 3, 10, 5, 6), box(7.5, 5, 3.5, 9.5, 7, 5.5), box(11, 0, 8, 14, 5, 11), box(11.5, 5, 8.5, 13.5, 7, 10.5), box(3, 0, 6, 6, 5, 9), box(3.5, 5, 6.5, 5.5, 7, 8.5));
            case NORTH -> Shapes.or(box(6, 0, 10, 9, 5, 13), box(6.5, 5, 10.5, 8.5, 7, 12.5), box(2, 0, 5, 5, 5, 8), box(2.5, 5, 5.5, 4.5, 7, 7.5), box(10, 0, 7, 13, 5, 10), box(10.5, 5, 7.5, 12.5, 7, 9.5));
            case EAST -> Shapes.or(box(3, 0, 6, 6, 5, 9), box(3.5, 5, 6.5, 5.5, 7, 8.5), box(8, 0, 2, 11, 5, 5), box(8.5, 5, 2.5, 10.5, 7, 4.5), box(6, 0, 10, 9, 5, 13), box(6.5, 5, 10.5, 8.5, 7, 12.5));
            case WEST -> Shapes.or(box(10, 0, 7, 13, 5, 10), box(10.5, 5, 7.5, 12.5, 7, 9.5), box(5, 0, 11, 8, 5, 14), box(5.5, 5, 11.5, 7.5, 7, 13.5), box(7, 0, 3, 10, 5, 6), box(7.5, 5, 3.5, 9.5, 7, 5.5));
        };
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return super.getStateForPlacement(context).setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    public BlockState rotate(BlockState state, Rotation rot) {
        return state.setValue(FACING, rot.rotate(state.getValue(FACING)));
    }

    public BlockState mirror(BlockState state, Mirror mirrorIn) {
        return state.rotate(mirrorIn.getRotation(state.getValue(FACING)));
    }

    @Override
    public void onPlace(BlockState blockstate, Level world, BlockPos pos, BlockState oldState, boolean moving) {
        super.onPlace(blockstate, world, pos, oldState, moving);
        // Empty jars roll once on placement. Filled groups retain the placed facing.
        if (!world.isClientSide() && Math.random() < 0.5) {
            BlockState filled = BuildingBlocks.JARS_SMALL_GROUP_FILLED.get().defaultBlockState()
                    .setValue(JarsSmallGroupFilledBlock.FACING, blockstate.getValue(FACING));
            world.setBlock(pos, filled, Block.UPDATE_ALL);
        }
    }
}
