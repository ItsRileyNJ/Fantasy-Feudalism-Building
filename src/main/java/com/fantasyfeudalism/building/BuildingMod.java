package com.fantasyfeudalism.building;

import com.fantasyfeudalism.building.init.BuildingBlocks;
import com.fantasyfeudalism.building.init.BuildingItems;
import com.fantasyfeudalism.building.init.BuildingTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;

@Mod(BuildingMod.MODID)
public final class BuildingMod {
    public static final String MODID = "fantasy_feudalism";

    public BuildingMod(IEventBus bus, ModContainer container) {
        container.registerConfig(ModConfig.Type.SERVER, BrickDamage.CONFIG);
        BuildingBlocks.REGISTRY.register(bus);
        BuildingItems.REGISTRY.register(bus);
        BuildingTabs.REGISTRY.register(bus);
    }
}
