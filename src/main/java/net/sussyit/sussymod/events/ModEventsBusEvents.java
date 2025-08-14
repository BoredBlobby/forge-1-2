package net.sussyit.sussymod.events;

import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.sussyit.sussymod.SussyMod;
import net.sussyit.sussymod.entity.ModEntities;
import net.sussyit.sussymod.entity.client.*;
import net.sussyit.sussymod.entity.client.ghasts.DepressedGhastModel;
import net.sussyit.sussymod.entity.custom.*;
import net.sussyit.sussymod.entity.custom.ghasts.DepressedGhastEntity;
import net.sussyit.sussymod.entity.custom.RedPandaEntity;

//enitty rendering and attribute registration during the mod loading phase
@Mod.EventBusSubscriber(modid = SussyMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEventsBusEvents {
    //Registers the layer definition of the custom entity and the TriceratopsModel::createBodyLayer defines the geometry
    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(TriceratopsModel.LAYER_LOCATION, TriceratopsModel::createBodyLayer);
        event.registerLayerDefinition(CarlModel.LAYER_LOCATION, CarlModel::createBodyLayer);
        event.registerLayerDefinition(InfectedModel.LAYER_LOCATION, InfectedModel::createBodyLayer);
        event.registerLayerDefinition(DepressedGhastModel.LAYER_LOCATION, DepressedGhastModel::createBodyLayer);
        event.registerLayerDefinition(TralaleroTralalaModel.LAYER_LOCATION, TralaleroTralalaModel::createBodyLayer);
        event.registerLayerDefinition(RedPandaModel.LAYER_LOCATION, RedPandaModel::createBodyLayer);

    }

    //Registers the attributes of the Entity(health, speed, attack dammage etc.)
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.TRICERATOPS.get(), TriceratopsEntity.createAttributes().build());
        event.put(ModEntities.CARL.get(), CarlEntity.createAttributes().build());
        event.put(ModEntities.INFECTED.get(), InfectedEntity.createAttributes().build());
        event.put(ModEntities.DEPRESSED_GHAST.get(), DepressedGhastEntity.createAttributes().build());
        event.put(ModEntities.TRALALERO_TRALALA.get(), TralaleroTralalaEntity.createAttributes().build());
        event.put(ModEntities.RED_PANDA.get(), RedPandaEntity.createAttributes().build());
    }


}
