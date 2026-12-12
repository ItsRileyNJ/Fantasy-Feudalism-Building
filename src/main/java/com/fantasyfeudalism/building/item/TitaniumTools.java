package com.fantasyfeudalism.building.item;

import com.fantasyfeudalism.building.init.BuildingItems;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

public final class TitaniumTools {
    private TitaniumTools() {}

    // The original tools share stats but use different harvest restrictions.
    private record TitaniumTier(TagKey<Block> drops) implements Tier {
        public int getUses() { return 205; }
        public float getSpeed() { return 12f; }
        public float getAttackDamageBonus() { return 0; }
        public TagKey<Block> getIncorrectBlocksForDrops() { return drops; }
        public int getEnchantmentValue() { return 27; }
        public Ingredient getRepairIngredient() {
            return Ingredient.of(new ItemStack(BuildingItems.TITANIUM_INGOT.get()));
        }
    }

    public static Item axe() {
        Tier tier = new TitaniumTier(BlockTags.INCORRECT_FOR_WOODEN_TOOL);
        return new AxeItem(tier, new Item.Properties().attributes(DiggerItem.createAttributes(tier, 9f, -3f)));
    }

    public static Item hoe() {
        Tier tier = new TitaniumTier(BlockTags.INCORRECT_FOR_WOODEN_TOOL);
        return new HoeItem(tier, new Item.Properties().attributes(DiggerItem.createAttributes(tier, 0f, -3f)));
    }

    public static Item pickaxe() {
        Tier tier = new TitaniumTier(BlockTags.INCORRECT_FOR_DIAMOND_TOOL);
        return new PickaxeItem(tier, new Item.Properties().attributes(DiggerItem.createAttributes(tier, 3.5f, -3f)));
    }

    public static Item shovel() {
        Tier tier = new TitaniumTier(BlockTags.INCORRECT_FOR_WOODEN_TOOL);
        return new ShovelItem(tier, new Item.Properties().attributes(DiggerItem.createAttributes(tier, 4f, -3f)));
    }

    public static Item sword() {
        Tier tier = new TitaniumTier(BlockTags.INCORRECT_FOR_IRON_TOOL);
        return new SwordItem(tier, new Item.Properties().attributes(SwordItem.createAttributes(tier, 5.5f, -2.4f)));
    }
}
