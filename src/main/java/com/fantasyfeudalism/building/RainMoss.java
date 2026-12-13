package com.fantasyfeudalism.building;

import static com.fantasyfeudalism.building.init.BuildingBlocks.*;

import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.registries.DeferredBlock;

public final class RainMoss {
    private record Growth(Block target, boolean top) {}
    private static final Map<Block, Growth> GROWTH = new IdentityHashMap<>();

    static {
        stages(REINFORCED_STONE_BRICKS, MOSSY_REINFORCED_BRICK, MOSSY_TOP_REINFORCED_STONE_BRICKS);
        stages(CRACKED_REINFORCED_STONE_BRICKS, CRACKED_MOSSY_REINFORCED_BRICKS, MOSSY_TOP_CRACKED_REINFORCED_STONE_BRICKS);
        stages(REINFORCED_STONE_BRICK_STAIRS, MOSSY_REINFORCED_STONE_BRICK_STAIRS, MOSSY_TOP_REINFORCED_STONE_BRICK_STAIRS);
        stages(CRACKED_REINFORCED_STONE_BRICK_STAIRS, CRACKED_MOSSY_REINFORCED_STONE_BRICK_STAIRS, MOSSY_TOP_CRACKED_REINFORCED_STONE_BRICK_STAIRS);
        stages(ERODED_REINFORCED_STONE_BRICKS, ERODED_MOSSY_REINFORCED_STONE_BRICKS, MOSSY_TOP_ERODED_REINFORCED_STONE_BRICKS);
        stages(ERODED_REINFORCED_STONE_BRICK_STAIRS, ERODED_MOSSY_REINFORCED_STONE_BRICK_STAIRS, MOSSY_TOP_ERODED_REINFORCED_STONE_BRICK_STAIRS);
        stages(REINFORCED_STONE_BRICK_SLABS, MOSSY_REINFORCED_STONE_BRICK_SLABS, MOSSY_TOP_REINFORCED_STONE_BRICK_SLABS);
        stages(CRACKED_REINFORCED_STONE_BRICK_SLABS, CRACKED_MOSSY_REINFORCED_STONE_BRICK_SLABS, MOSSY_TOP_CRACKED_REINFORCED_SLABS);
        stages(ERODED_REINFORCED_STONE_BRICK_SLABS, ERODED_MOSSY_REINFORCED_STONE_BRICK_SLABS, MOSSY_TOP_ERODED_REINFORCED_STONE_BRICK_SLABS);
        stages(ERODED_REINFORCED_STONE_BRICK_WALL, ERODED_MOSSY_REINFORCED_STONE_BRICK_WALL, MOSSY_TOP_ERODED_REINFORCED_STONE_BRICK_WALL);
        stages(REINFORCED_STONE_BRICK_WALL, MOSSY_REINFORCED_STONE_BRICK_WALL, MOSSY_TOP_REINFORCED_STONE_BRICK_WALL);
        stages(CRACKED_REINFORCED_STONE_BRICK_WALL, CRACKED_MOSSY_REINFORCED_STONE_BRICK_WALLS, MOSSY_TOP_CRACKED_REINFORCED_STONE_BRICK_WALL);
        stages(TRACHYTE_BRICKS, MOSSY_TRACHYTE_BRICKS, MOSSY_TOP_TRACHYTE_BRICKS);
        stages(CRACKED_TRACHYTE_BRICKS, MOSSY_CRACKED_TRACHYTE_BRICKS, MOSSY_TOP_CRACKED_TRACHYTE_BRICKS);
        stages(TRACHYTE_BRICK_STAIRS, MOSSY_TRACHYTE_BRICK_STAIRS, MOSSY_TOP_TRACHYTE_STAIRS);
        stages(CRACKED_TRACHYTE_BRICK_STAIRS, CRACKED_MOSSY_TRACHYTE_BRICK_STAIRS, MOSSY_TOP_CRACKED_TRACHYTE_BRICK_STAIRS);
        stages(TRACHYTE_WALLS, MOSSY_TRACHYTE_WALLS, MOSSY_TOP_TRACHYTE_WALLS);
        stages(TRACHYTE_BRICK_SLABS, MOSSY_TRACHYTE_BRICK_SLABS, MOSSY_TOP_TRACHYTE_BRICK_SLABS);
        stages(CRACKED_GABBRO_BRICKS, MOSSY_CRACKED_GABBRO_BRICKS, MOSSY_TOP_CRACKED_GABBRO_BRICKS);
        stages(CRACKED_GABBRO_BRICK_STAIRS, MOSSY_CRACKED_GABBRO_BRICK_STAIRS, MOSSY_TOP_CRACKED_GABBRO_BRICK_STAIRS);
        stages(CRACKED_GABBRO_BRICK_SLABS, MOSSY_CRACKED_GABBRO_BRICK_SLABS, MOSSY_TOP_CRACKED_GABBRO_BRICK_SLABS);
        stages(GABBRO_BRICKS, MOSSY_GABBRO_BRICKS, MOSSY_TOP_GABBRO_BRICKS);
        stages(GABBRO_BRICK_STAIRS, MOSSY_GABBRO_BRICK_STAIRS, MOSSY_TOP_GABBRO_BRICK_STAIRS);
        stages(GABBRO_BRICK_SLABS, MOSSY_GABBRO_BRICK_SLABS, MOSSY_TOP_GABBRO_BRICK_SLABS);
        stages(GABBRO_BRICK_WALLS, MOSSY_GABBRO_BRICK_WALLS, MOSSY_TOP_GABBRO_BRICK_WALLS);
        stages(CRACKED_GABBRO_BRICK_WALLS, MOSSY_CRACKED_GABBRO_BRICK_WALLS, MOSSY_TOP_CRACKED_GABBRO_BRICK_WALLS);
    }

    private static void stages(DeferredBlock<Block> bare, DeferredBlock<Block> moss, DeferredBlock<Block> top) {
        add(bare.get(), moss.get(), top.get());
        if (bare.get() instanceof SlabBlock) {
            add(BrickStages.verticalOf(bare.get()), BrickStages.verticalOf(moss.get()), BrickStages.verticalOf(top.get()));
        }
    }

    private static void add(Block bare, Block moss, Block top) {
        if (moss == null) return;
        if (bare != null) GROWTH.put(bare, new Growth(moss, false));
        if (top != null) GROWTH.put(moss, new Growth(top, true));
    }

    public static void tryGrow(ServerLevel level, BlockPos pos, BlockState state) {
        Growth growth = GROWTH.get(state.getBlock());
        if (growth == null || !BrickDamage.RAIN_ENABLED.getAsBoolean()) return;
        // Vanilla already chose a rainy column. Recheck exposure only on a successful roll.
        int odds = (growth.top() ? BrickDamage.TOP_ODDS : BrickDamage.MOSS_ODDS).getAsInt();
        if (level.random.nextInt(odds) != 0) return;
        BlockPos above = pos.above();
        if (level.isEmptyBlock(above) && level.isRainingAt(above)) {
            level.setBlockAndUpdate(pos, growth.target().withPropertiesOf(state));
        }
    }

    private RainMoss() {}
}
