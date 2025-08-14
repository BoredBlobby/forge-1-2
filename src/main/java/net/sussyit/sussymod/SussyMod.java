package net.sussyit.sussymod;

import com.mojang.logging.LogUtils;

import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.sussyit.sussymod.block.ModBlocks;
import net.sussyit.sussymod.entity.ModEntities;
import net.sussyit.sussymod.entity.client.*;
import net.sussyit.sussymod.entity.client.ghasts.DepressedGhastRenderer;
import net.sussyit.sussymod.events.MobDeathHandler;
import net.sussyit.sussymod.item.ModItems;
import net.sussyit.sussymod.sound.ModSounds;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(SussyMod.MOD_ID)
public class SussyMod {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "sussymod";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    public SussyMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModEntities.register(modEventBus);

        ModSounds.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(MobDeathHandler.class);




        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);
        // Register our mod's ForgeConfigSpec so that Forge can create and load the config file for us
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {


    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.AMOGUS);
            event.accept(ModItems.STAR_DROP);
        }
        if(event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(ModBlocks.MOEW_BLOCK);
        }
        if(event.getTabKey() == CreativeModeTabs.REDSTONE_BLOCKS) {
            event.accept(ModBlocks.MAGIC_BLOCK);
        }
        if(event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.RADIATION_STAFF);
        }
        if(event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(ModItems.EL_PRIMO);
        }
        if(event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            event.accept(ModItems.TRICERATOPS_SPAWN_EGG);
            event.accept(ModItems.CARL_SPAWN_EGG);
            event.accept(ModItems.INFECTED_SPAWN_EGG);
            event.accept(ModItems.DEPRESSED_GHAST_SPAWN_EGG);
            event.accept(ModItems.TRALALERO_TRALALA_SPAWN_EGG);
            event.accept(ModItems.RED_PANDA_SPAWN_EGG);
        }
        if(event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.accept(ModBlocks.CHAIR);
        }
        if(event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(ModItems.CHIPS);
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            EntityRenderers.register(ModEntities.INFECTED.get(), InfectedRenderer::new);
            EntityRenderers.register(ModEntities.TRICERATOPS.get(), TriceratopsRenderer::new);
            EntityRenderers.register(ModEntities.CARL.get(), CarlRenderer::new);
            EntityRenderers.register(ModEntities.DEPRESSED_GHAST.get(), DepressedGhastRenderer::new);
            EntityRenderers.register(ModEntities.TRALALERO_TRALALA.get(), TralaleroTralalaRenderer::new);
            EntityRenderers.register(ModEntities.RED_PANDA.get(), RedPandaRenderer::new);
            EntityRenderers.register(ModEntities.CHAIR.get(), ChairRenderer::new);

        }
    }
}
