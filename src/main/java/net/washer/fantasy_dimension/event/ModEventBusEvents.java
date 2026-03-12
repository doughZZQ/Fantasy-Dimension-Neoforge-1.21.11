package net.washer.fantasy_dimension.event;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.washer.fantasy_dimension.FantasyDimension;
import net.washer.fantasy_dimension.entity.ModEntities;
import net.washer.fantasy_dimension.entity.custom_entity.JungleTribeManEntity;
import net.washer.fantasy_dimension.entity.custom_entity.PumpkinManEntity;
import net.washer.fantasy_dimension.entity.custom_model.JungleTribeManModel;
import net.washer.fantasy_dimension.entity.custom_model.PumpkinManModel;
import net.washer.fantasy_dimension.entity.custom_renderer.JungleTribeManRenderer;
import net.washer.fantasy_dimension.entity.custom_renderer.PumpkinManRenderer;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
@EventBusSubscriber(modid = FantasyDimension.MOD_ID)
public class ModEventBusEvents {


    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.PUMPKIN_MAN.get(), PumpkinManEntity.createAttributes().build());
        event.put(ModEntities.JUNGLE_TRIBE_MAN.get(), JungleTribeManEntity.createAttributes().build());
    }

    @SubscribeEvent // on the mod event bus only on the physical client
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        // Add our layer here.
        event.registerLayerDefinition(PumpkinManModel.LAYER_LOCATION, PumpkinManModel::createBodyLayer);
        event.registerLayerDefinition(JungleTribeManModel.LAYER_LOCATION, JungleTribeManModel::createBodyLayer);
    }

    @SubscribeEvent // on the mod event bus only on the physical client
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.PUMPKIN_MAN.get(), PumpkinManRenderer::new);
        event.registerEntityRenderer(ModEntities.JUNGLE_TRIBE_MAN.get(), JungleTribeManRenderer::new);
    }
}
