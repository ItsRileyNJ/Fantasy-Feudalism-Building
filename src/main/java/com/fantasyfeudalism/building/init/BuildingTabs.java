package com.fantasyfeudalism.building.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import com.fantasyfeudalism.building.BuildingMod;

@EventBusSubscriber(modid = "fantasy_feudalism")
public class BuildingTabs {
    public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, BuildingMod.MODID);
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> FANTASY_FEUDALISM = REGISTRY.register("fantasy_feudalism",
            () -> CreativeModeTab.builder().title(Component.translatable("item_group.fantasy_feudalism.fantasy_feudalism")).icon(() -> new ItemStack(BuildingBlocks.REINFORCED_STONE_BRICKS.get())).displayItems((parameters, tabData) -> {
                tabData.accept(BuildingBlocks.REINFORCED_STONE_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.CRACKED_REINFORCED_STONE_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_REINFORCED_BRICK.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_REINFORCED_STONE_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.CRACKED_MOSSY_REINFORCED_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.REINFORCED_STONE_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_REINFORCED_STONE_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_REINFORCED_STONE_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.CRACKED_REINFORCED_STONE_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.CRACKED_MOSSY_REINFORCED_STONE_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_CRACKED_REINFORCED_STONE_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_CRACKED_REINFORCED_STONE_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.ERODED_MOSSY_REINFORCED_STONE_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_ERODED_REINFORCED_STONE_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.ERODED_REINFORCED_STONE_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.ERODED_MOSSY_REINFORCED_STONE_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_ERODED_REINFORCED_STONE_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.ERODED_REINFORCED_STONE_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.REINFORCED_STONE_BRICK_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_REINFORCED_STONE_BRICK_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_REINFORCED_STONE_BRICK_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.CRACKED_REINFORCED_STONE_BRICK_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.CRACKED_MOSSY_REINFORCED_STONE_BRICK_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.ERODED_MOSSY_REINFORCED_STONE_BRICK_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_ERODED_REINFORCED_STONE_BRICK_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.ERODED_REINFORCED_STONE_BRICK_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_CRACKED_REINFORCED_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.REINFORCED_STONE_BRICK_WALL.get().asItem());
                tabData.accept(BuildingBlocks.CRACKED_REINFORCED_STONE_BRICK_WALL.get().asItem());
                tabData.accept(BuildingBlocks.ERODED_MOSSY_REINFORCED_STONE_BRICK_WALL.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_ERODED_REINFORCED_STONE_BRICK_WALL.get().asItem());
                tabData.accept(BuildingBlocks.ERODED_REINFORCED_STONE_BRICK_WALL.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_REINFORCED_STONE_BRICK_WALL.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_REINFORCED_STONE_BRICK_WALL.get().asItem());
                tabData.accept(BuildingBlocks.CRACKED_MOSSY_REINFORCED_STONE_BRICK_WALLS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_CRACKED_REINFORCED_STONE_BRICK_WALL.get().asItem());
                tabData.accept(BuildingBlocks.TRACHYTE_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TRACHYTE_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_CRACKED_TRACHYTE_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_CRACKED_TRACHYTE_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_TRACHYTE_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.CRACKED_TRACHYTE_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.ERODED_TRACHYTE_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.TRACHYTE_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TRACHYTE_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.CRACKED_TRACHYTE_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.ERODED_TRACHYTE_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.CRACKED_MOSSY_TRACHYTE_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_CRACKED_TRACHYTE_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_TRACHYTE_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.TRACHYTE_WALLS.get().asItem());
                tabData.accept(BuildingBlocks.CRACKED_TRACHYTE_WALLS.get().asItem());
                tabData.accept(BuildingBlocks.ERODED_TRACHYTE_WALLS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TRACHYTE_WALLS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_TRACHYTE_WALLS.get().asItem());
                tabData.accept(BuildingBlocks.TRACHYTE_BRICK_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TRACHYTE_BRICK_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.CRACKED_TRACHYTE_BRICK_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.ERODED_TRACHYTE_BRICK_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.TRACHYTE.get().asItem());
                tabData.accept(BuildingBlocks.GRAVEL_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.GRAVEL_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.GRAVEL_CARPET.get().asItem());
                tabData.accept(BuildingBlocks.DARK_GRAVEL.get().asItem());
                tabData.accept(BuildingBlocks.DARK_GRAVEL_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.DARK_GRAVEL_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.DARK_GRAVEL_CARPET.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_TRACHYTE_BRICK_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.SCORCHED_GRASS.get().asItem());
                tabData.accept(BuildingBlocks.GABBRO.get().asItem());
                tabData.accept(BuildingItems.TITANIUM_INGOT.get());
                tabData.accept(BuildingBlocks.GABBRO_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.GABBRO_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.GABBRO_BRICK_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.CRACKED_GABBRO_BRICKS.get().asItem());
            tabData.accept(BuildingBlocks.ERODED_GABBRO_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.ERODED_GABBRO_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_CRACKED_GABBRO_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_CRACKED_GABBRO_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.CRACKED_GABBRO_BRICK_STAIRS.get().asItem());
            tabData.accept(BuildingBlocks.ERODED_GABBRO_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.ERODED_GABBRO_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.CRACKED_GABBRO_BRICK_SLABS.get().asItem());
            tabData.accept(BuildingBlocks.ERODED_GABBRO_BRICK_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.ERODED_GABBRO_BRICK_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_CRACKED_GABBRO_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_CRACKED_GABBRO_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_CRACKED_GABBRO_BRICK_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_CRACKED_GABBRO_BRICK_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_GABBRO_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_GABBRO_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_GABBRO_BRICK_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_GABBRO_BRICKS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_GABBRO_BRICK_STAIRS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_GABBRO_BRICK_SLABS.get().asItem());
                tabData.accept(BuildingBlocks.GABBRO_BRICK_WALLS.get().asItem());
                tabData.accept(BuildingBlocks.CRACKED_GABBRO_BRICK_WALLS.get().asItem());
            tabData.accept(BuildingBlocks.ERODED_GABBRO_BRICK_WALLS.get().asItem());
                tabData.accept(BuildingBlocks.ERODED_GABBRO_BRICK_WALLS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_GABBRO_BRICK_WALLS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_GABBRO_BRICK_WALLS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_CRACKED_GABBRO_BRICK_WALLS.get().asItem());
                tabData.accept(BuildingBlocks.MOSSY_TOP_CRACKED_GABBRO_BRICK_WALLS.get().asItem());
                tabData.accept(BuildingItems.TITANIUM_NUGGET.get());
                tabData.accept(BuildingItems.TITANIUM_AXE.get());
                tabData.accept(BuildingItems.TITANIUM_HOE.get());
                tabData.accept(BuildingItems.TITANIUM_PICKAXE.get());
                tabData.accept(BuildingItems.TITANIUM_SHOVEL.get());
                tabData.accept(BuildingItems.TITANIUM_ARMOR_HELMET.get());
                tabData.accept(BuildingItems.TITANIUM_ARMOR_CHESTPLATE.get());
                tabData.accept(BuildingItems.TITANIUM_ARMOR_LEGGINGS.get());
                tabData.accept(BuildingItems.TITANIUM_ARMOR_BOOTS.get());
                tabData.accept(BuildingItems.TITANIUM_SWORD.get());
                tabData.accept(BuildingBlocks.JARS_LARGE_GROUP.get().asItem());
                tabData.accept(BuildingBlocks.JARS_SPILLED.get().asItem());
                tabData.accept(BuildingBlocks.JARS_SMALL_GROUP.get().asItem());
                tabData.accept(BuildingBlocks.HAMMER_AND_INGOTS.get().asItem());
                tabData.accept(BuildingBlocks.CHISEL_AND_TONGS.get().asItem());
            }).build());

    @SubscribeEvent
    public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
        if (tabData.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {

            tabData.accept(BuildingBlocks.GRAVEL_STAIRS.get().asItem());
            tabData.accept(BuildingBlocks.GRAVEL_SLABS.get().asItem());
            tabData.accept(BuildingBlocks.GRAVEL_CARPET.get().asItem());
            tabData.accept(BuildingBlocks.DARK_GRAVEL_STAIRS.get().asItem());
            tabData.accept(BuildingBlocks.DARK_GRAVEL_SLABS.get().asItem());
            tabData.accept(BuildingBlocks.DARK_GRAVEL_CARPET.get().asItem());
            tabData.accept(BuildingBlocks.GABBRO_BRICKS.get().asItem());
            tabData.accept(BuildingBlocks.GABBRO_BRICK_STAIRS.get().asItem());
            tabData.accept(BuildingBlocks.GABBRO_BRICK_SLABS.get().asItem());
            tabData.accept(BuildingBlocks.CRACKED_GABBRO_BRICKS.get().asItem());
            tabData.accept(BuildingBlocks.ERODED_GABBRO_BRICKS.get().asItem());
            tabData.accept(BuildingBlocks.MOSSY_CRACKED_GABBRO_BRICKS.get().asItem());
            tabData.accept(BuildingBlocks.MOSSY_TOP_CRACKED_GABBRO_BRICKS.get().asItem());
            tabData.accept(BuildingBlocks.CRACKED_GABBRO_BRICK_STAIRS.get().asItem());
            tabData.accept(BuildingBlocks.ERODED_GABBRO_BRICK_STAIRS.get().asItem());
            tabData.accept(BuildingBlocks.CRACKED_GABBRO_BRICK_SLABS.get().asItem());
            tabData.accept(BuildingBlocks.ERODED_GABBRO_BRICK_SLABS.get().asItem());
            tabData.accept(BuildingBlocks.MOSSY_CRACKED_GABBRO_BRICK_STAIRS.get().asItem());
            tabData.accept(BuildingBlocks.MOSSY_TOP_CRACKED_GABBRO_BRICK_STAIRS.get().asItem());
            tabData.accept(BuildingBlocks.MOSSY_CRACKED_GABBRO_BRICK_SLABS.get().asItem());
            tabData.accept(BuildingBlocks.MOSSY_TOP_CRACKED_GABBRO_BRICK_SLABS.get().asItem());
            tabData.accept(BuildingBlocks.MOSSY_GABBRO_BRICKS.get().asItem());
            tabData.accept(BuildingBlocks.MOSSY_GABBRO_BRICK_STAIRS.get().asItem());
            tabData.accept(BuildingBlocks.MOSSY_GABBRO_BRICK_SLABS.get().asItem());
            tabData.accept(BuildingBlocks.MOSSY_TOP_GABBRO_BRICKS.get().asItem());
            tabData.accept(BuildingBlocks.MOSSY_TOP_GABBRO_BRICK_STAIRS.get().asItem());
            tabData.accept(BuildingBlocks.MOSSY_TOP_GABBRO_BRICK_SLABS.get().asItem());
            tabData.accept(BuildingBlocks.GABBRO_BRICK_WALLS.get().asItem());
            tabData.accept(BuildingBlocks.CRACKED_GABBRO_BRICK_WALLS.get().asItem());
            tabData.accept(BuildingBlocks.ERODED_GABBRO_BRICK_WALLS.get().asItem());
            tabData.accept(BuildingBlocks.MOSSY_GABBRO_BRICK_WALLS.get().asItem());
            tabData.accept(BuildingBlocks.MOSSY_TOP_GABBRO_BRICK_WALLS.get().asItem());
            tabData.accept(BuildingBlocks.MOSSY_CRACKED_GABBRO_BRICK_WALLS.get().asItem());
            tabData.accept(BuildingBlocks.MOSSY_TOP_CRACKED_GABBRO_BRICK_WALLS.get().asItem());

        } else if (tabData.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {

            tabData.accept(BuildingBlocks.JARS_LARGE_GROUP.get().asItem());
            tabData.accept(BuildingBlocks.JARS_SPILLED.get().asItem());
            tabData.accept(BuildingBlocks.JARS_SMALL_GROUP.get().asItem());

        } else if (tabData.getTabKey() == CreativeModeTabs.COMBAT) {

            tabData.accept(BuildingItems.TITANIUM_ARMOR_HELMET.get());
            tabData.accept(BuildingItems.TITANIUM_ARMOR_CHESTPLATE.get());
            tabData.accept(BuildingItems.TITANIUM_ARMOR_LEGGINGS.get());
            tabData.accept(BuildingItems.TITANIUM_ARMOR_BOOTS.get());

        } else if (tabData.getTabKey() == CreativeModeTabs.INGREDIENTS) {

            tabData.accept(BuildingItems.TITANIUM_INGOT.get());
            tabData.accept(BuildingItems.TITANIUM_NUGGET.get());

        } else if (tabData.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {

            tabData.accept(BuildingBlocks.TRACHYTE.get().asItem());
            tabData.accept(BuildingBlocks.DARK_GRAVEL.get().asItem());
            tabData.accept(BuildingBlocks.SCORCHED_GRASS.get().asItem());
            tabData.accept(BuildingBlocks.GABBRO.get().asItem());

        } else if (tabData.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {

            tabData.accept(BuildingItems.TITANIUM_AXE.get());
            tabData.accept(BuildingItems.TITANIUM_HOE.get());
            tabData.accept(BuildingItems.TITANIUM_PICKAXE.get());
            tabData.accept(BuildingItems.TITANIUM_SHOVEL.get());
            tabData.accept(BuildingItems.TITANIUM_SWORD.get());

        }
    }
}
