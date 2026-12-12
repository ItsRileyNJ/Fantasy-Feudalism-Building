package com.fantasyfeudalism.building.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import com.fantasyfeudalism.building.client.model.TitaniumArmorModel;

@EventBusSubscriber(modid = "fantasy_feudalism", value = {Dist.CLIENT})
public class ClientModels {
    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(TitaniumArmorModel.LAYER_LOCATION, TitaniumArmorModel::createBodyLayer);
    }
}
