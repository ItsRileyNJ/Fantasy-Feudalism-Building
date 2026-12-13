package com.fantasyfeudalism.building;

import static com.fantasyfeudalism.building.init.BuildingBlocks.*;

import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;

/** The explicit table keeps damage confined to our registered brick variants. */
final class BrickStages {
    private static final Map<Block, Block> NEXT = new IdentityHashMap<>();

    static {
        // Reinforced full
        link(REINFORCED_STONE_BRICKS, CRACKED_REINFORCED_STONE_BRICKS);
        link(CRACKED_REINFORCED_STONE_BRICKS, ERODED_REINFORCED_STONE_BRICKS);
        link(MOSSY_REINFORCED_BRICK, CRACKED_MOSSY_REINFORCED_BRICKS);
        link(CRACKED_MOSSY_REINFORCED_BRICKS, ERODED_MOSSY_REINFORCED_STONE_BRICKS);
        link(MOSSY_TOP_CRACKED_REINFORCED_STONE_BRICKS, ERODED_MOSSY_REINFORCED_STONE_BRICKS);
        NEXT.put(ERODED_MOSSY_REINFORCED_STONE_BRICKS.get(), null);
        NEXT.put(ERODED_REINFORCED_STONE_BRICKS.get(), null);
        // Reinforced stairs
        link(REINFORCED_STONE_BRICK_STAIRS, CRACKED_REINFORCED_STONE_BRICK_STAIRS);
        link(MOSSY_REINFORCED_STONE_BRICK_STAIRS, CRACKED_MOSSY_REINFORCED_STONE_BRICK_STAIRS);
        link(CRACKED_REINFORCED_STONE_BRICK_STAIRS, ERODED_REINFORCED_STONE_BRICK_STAIRS);
        link(CRACKED_MOSSY_REINFORCED_STONE_BRICK_STAIRS, ERODED_MOSSY_REINFORCED_STONE_BRICK_STAIRS);
        link(MOSSY_TOP_CRACKED_REINFORCED_STONE_BRICK_STAIRS, ERODED_MOSSY_REINFORCED_STONE_BRICK_STAIRS);
        NEXT.put(ERODED_MOSSY_REINFORCED_STONE_BRICK_STAIRS.get(), null);
        NEXT.put(ERODED_REINFORCED_STONE_BRICK_STAIRS.get(), null);
        // Reinforced slabs
        link(REINFORCED_STONE_BRICK_SLABS, CRACKED_REINFORCED_STONE_BRICK_SLABS);
        link(MOSSY_REINFORCED_STONE_BRICK_SLABS, CRACKED_MOSSY_REINFORCED_STONE_BRICK_SLABS);
        link(CRACKED_REINFORCED_STONE_BRICK_SLABS, ERODED_REINFORCED_STONE_BRICK_SLABS);
        link(CRACKED_MOSSY_REINFORCED_STONE_BRICK_SLABS, ERODED_MOSSY_REINFORCED_STONE_BRICK_SLABS);
        link(MOSSY_TOP_CRACKED_REINFORCED_SLABS, ERODED_MOSSY_REINFORCED_STONE_BRICK_SLABS);
        NEXT.put(ERODED_MOSSY_REINFORCED_STONE_BRICK_SLABS.get(), null);
        NEXT.put(ERODED_REINFORCED_STONE_BRICK_SLABS.get(), null);
        registerVertical(REINFORCED_STONE_BRICK_SLABS.get());
        registerVertical(MOSSY_REINFORCED_STONE_BRICK_SLABS.get());
        registerVertical(MOSSY_TOP_CRACKED_REINFORCED_SLABS.get());
        // Reinforced wall
        link(REINFORCED_STONE_BRICK_WALL, CRACKED_REINFORCED_STONE_BRICK_WALL);
        link(CRACKED_REINFORCED_STONE_BRICK_WALL, ERODED_REINFORCED_STONE_BRICK_WALL);
        link(MOSSY_REINFORCED_STONE_BRICK_WALL, CRACKED_MOSSY_REINFORCED_STONE_BRICK_WALLS);
        link(CRACKED_MOSSY_REINFORCED_STONE_BRICK_WALLS, ERODED_MOSSY_REINFORCED_STONE_BRICK_WALL);
        link(MOSSY_TOP_CRACKED_REINFORCED_STONE_BRICK_WALL, ERODED_MOSSY_REINFORCED_STONE_BRICK_WALL);
        NEXT.put(ERODED_MOSSY_REINFORCED_STONE_BRICK_WALL.get(), null);
        NEXT.put(ERODED_REINFORCED_STONE_BRICK_WALL.get(), null);
        // Trachyte full
        link(TRACHYTE_BRICKS, CRACKED_TRACHYTE_BRICKS);
        link(MOSSY_TRACHYTE_BRICKS, MOSSY_CRACKED_TRACHYTE_BRICKS);
        link(MOSSY_CRACKED_TRACHYTE_BRICKS, ERODED_TRACHYTE_BRICKS);
        link(MOSSY_TOP_TRACHYTE_BRICKS, MOSSY_CRACKED_TRACHYTE_BRICKS);
        link(CRACKED_TRACHYTE_BRICKS, ERODED_TRACHYTE_BRICKS);
        NEXT.put(ERODED_TRACHYTE_BRICKS.get(), null);
        // Trachyte stairs
        link(TRACHYTE_BRICK_STAIRS, CRACKED_TRACHYTE_BRICK_STAIRS);
        link(MOSSY_TRACHYTE_BRICK_STAIRS, CRACKED_MOSSY_TRACHYTE_BRICK_STAIRS);
        link(CRACKED_TRACHYTE_BRICK_STAIRS, ERODED_TRACHYTE_BRICK_STAIRS);
        link(CRACKED_MOSSY_TRACHYTE_BRICK_STAIRS, ERODED_TRACHYTE_BRICK_STAIRS);
        link(MOSSY_TOP_TRACHYTE_STAIRS, CRACKED_MOSSY_TRACHYTE_BRICK_STAIRS);
        NEXT.put(ERODED_TRACHYTE_BRICK_STAIRS.get(), null);
        // Trachyte slabs
        link(TRACHYTE_BRICK_SLABS, CRACKED_TRACHYTE_BRICK_SLABS);
        link(MOSSY_TRACHYTE_BRICK_SLABS, CRACKED_TRACHYTE_BRICK_SLABS);
        link(CRACKED_TRACHYTE_BRICK_SLABS, ERODED_TRACHYTE_BRICK_SLABS);
        link(MOSSY_TOP_TRACHYTE_BRICK_SLABS, CRACKED_TRACHYTE_BRICK_SLABS);
        NEXT.put(ERODED_TRACHYTE_BRICK_SLABS.get(), null);
        // Trachyte wall
        link(TRACHYTE_WALLS, CRACKED_TRACHYTE_WALLS);
        link(CRACKED_TRACHYTE_WALLS, ERODED_TRACHYTE_WALLS);
        link(MOSSY_TRACHYTE_WALLS, CRACKED_TRACHYTE_WALLS);
        NEXT.put(ERODED_TRACHYTE_WALLS.get(), null);
        // Gabbro full
        link(GABBRO_BRICKS, CRACKED_GABBRO_BRICKS);
        link(CRACKED_GABBRO_BRICKS, ERODED_GABBRO_BRICKS);
        link(MOSSY_CRACKED_GABBRO_BRICKS, ERODED_GABBRO_BRICKS);
        link(MOSSY_GABBRO_BRICKS, MOSSY_CRACKED_GABBRO_BRICKS);
        link(MOSSY_TOP_GABBRO_BRICKS, MOSSY_CRACKED_GABBRO_BRICKS);
        NEXT.put(ERODED_GABBRO_BRICKS.get(), null);
        // Gabbro stairs
        link(GABBRO_BRICK_STAIRS, CRACKED_GABBRO_BRICK_STAIRS);
        link(CRACKED_GABBRO_BRICK_STAIRS, ERODED_GABBRO_BRICK_STAIRS);
        link(MOSSY_CRACKED_GABBRO_BRICK_STAIRS, ERODED_GABBRO_BRICK_STAIRS);
        link(MOSSY_GABBRO_BRICK_STAIRS, MOSSY_CRACKED_GABBRO_BRICK_STAIRS);
        link(MOSSY_TOP_GABBRO_BRICK_STAIRS, MOSSY_CRACKED_GABBRO_BRICK_STAIRS);
        NEXT.put(ERODED_GABBRO_BRICK_STAIRS.get(), null);
        // Gabbro slabs
        link(GABBRO_BRICK_SLABS, CRACKED_GABBRO_BRICK_SLABS);
        link(CRACKED_GABBRO_BRICK_SLABS, ERODED_GABBRO_BRICK_SLABS);
        link(MOSSY_CRACKED_GABBRO_BRICK_SLABS, ERODED_GABBRO_BRICK_SLABS);
        link(MOSSY_GABBRO_BRICK_SLABS, MOSSY_CRACKED_GABBRO_BRICK_SLABS);
        link(MOSSY_TOP_GABBRO_BRICK_SLABS, MOSSY_CRACKED_GABBRO_BRICK_SLABS);
        NEXT.put(ERODED_GABBRO_BRICK_SLABS.get(), null);
        // Gabbro wall
        link(GABBRO_BRICK_WALLS, CRACKED_GABBRO_BRICK_WALLS);
        link(CRACKED_GABBRO_BRICK_WALLS, ERODED_GABBRO_BRICK_WALLS);
        link(MOSSY_GABBRO_BRICK_WALLS, MOSSY_CRACKED_GABBRO_BRICK_WALLS);
        link(MOSSY_CRACKED_GABBRO_BRICK_WALLS, ERODED_GABBRO_BRICK_WALLS);
        NEXT.put(ERODED_GABBRO_BRICK_WALLS.get(), null);
        // Moss-covered tops preserve the underlying damage stage.
        link(MOSSY_TOP_REINFORCED_STONE_BRICKS, MOSSY_TOP_CRACKED_REINFORCED_STONE_BRICKS);
        link(MOSSY_TOP_REINFORCED_STONE_BRICK_STAIRS, MOSSY_TOP_CRACKED_REINFORCED_STONE_BRICK_STAIRS);
        NEXT.put(MOSSY_TOP_ERODED_REINFORCED_STONE_BRICKS.get(), null);
        NEXT.put(MOSSY_TOP_ERODED_REINFORCED_STONE_BRICK_STAIRS.get(), null);
        link(MOSSY_TOP_REINFORCED_STONE_BRICK_SLABS, MOSSY_TOP_CRACKED_REINFORCED_SLABS);
        registerVertical(MOSSY_TOP_REINFORCED_STONE_BRICK_SLABS.get());
        NEXT.put(MOSSY_TOP_ERODED_REINFORCED_STONE_BRICK_SLABS.get(), null);
        registerVertical(MOSSY_TOP_ERODED_REINFORCED_STONE_BRICK_SLABS.get());
        NEXT.put(MOSSY_TOP_ERODED_REINFORCED_STONE_BRICK_WALL.get(), null);
        link(MOSSY_TOP_REINFORCED_STONE_BRICK_WALL, MOSSY_TOP_CRACKED_REINFORCED_STONE_BRICK_WALL);
        link(MOSSY_TOP_CRACKED_TRACHYTE_BRICKS, ERODED_TRACHYTE_BRICKS);
        link(MOSSY_TOP_CRACKED_TRACHYTE_BRICK_STAIRS, ERODED_TRACHYTE_BRICK_STAIRS);
        link(MOSSY_TOP_TRACHYTE_WALLS, CRACKED_TRACHYTE_WALLS);
        link(MOSSY_TOP_CRACKED_GABBRO_BRICKS, ERODED_GABBRO_BRICKS);
        link(MOSSY_TOP_CRACKED_GABBRO_BRICK_STAIRS, ERODED_GABBRO_BRICK_STAIRS);
        link(MOSSY_TOP_CRACKED_GABBRO_BRICK_SLABS, ERODED_GABBRO_BRICK_SLABS);
        link(MOSSY_TOP_GABBRO_BRICK_WALLS, MOSSY_CRACKED_GABBRO_BRICK_WALLS);
        link(MOSSY_TOP_CRACKED_GABBRO_BRICK_WALLS, ERODED_GABBRO_BRICK_WALLS);
    }

    // Vertical Slabs Everywhere 1.0.1 strips only singular "_slab". Our IDs end in "_slabs".
    // Resolve from the eroded end so a missing variant never becomes a destruction step.
    private static Block registerVertical(Block source) {
        Block next = NEXT.get(source);
        Block target = next == null ? null : registerVertical(next);
        if (next != null && target == null) return null;

        Block vertical = verticalOf(source);
        if (vertical != null) NEXT.put(vertical, target);
        return vertical;
    }

    static Block verticalOf(Block source) {
        ResourceLocation id = BuiltInRegistries.BLOCK.getKey(source);
        ResourceLocation verticalId = ResourceLocation.fromNamespaceAndPath("v_slab_compat",
                id.getNamespace() + "/" + id.getPath() + "_vertical_slab");
        return BuiltInRegistries.BLOCK.getOptional(verticalId).orElse(null);
    }

    private static void link(DeferredBlock<Block> from, DeferredBlock<Block> to) {
        NEXT.put(from.get(), to.get());
    }

    static boolean supports(Block block) {
        return NEXT.containsKey(block);
    }

    static Block next(Block block) {
        return NEXT.get(block);
    }

    private BrickStages() {}
}
