package net.sussyit.sussymod.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.sussyit.sussymod.SussyMod;
import net.sussyit.sussymod.entity.custom.*;
import net.sussyit.sussymod.entity.custom.ghasts.DepressedGhastEntity;
import net.sussyit.sussymod.entity.custom.RedPandaEntity;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, SussyMod.MOD_ID);

    public static final RegistryObject<EntityType<TriceratopsEntity>> TRICERATOPS =
            ENTITY_TYPES.register("triceratops",   () -> EntityType.Builder.of(TriceratopsEntity::new, MobCategory.CREATURE)
                    .sized(1.5f,1.5f).build("triceratops"));

    public static final RegistryObject<EntityType<CarlEntity>> CARL =
            ENTITY_TYPES.register("carl", () -> EntityType.Builder.of(CarlEntity::new, MobCategory.CREATURE)
                    .sized(1.5f, 1.5f).build("carl"));

    public static final RegistryObject<EntityType<InfectedEntity>> INFECTED =
            ENTITY_TYPES.register("infected", () -> EntityType.Builder.of(InfectedEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f).build("infected"));

    public static final RegistryObject<EntityType<DepressedGhastEntity>> DEPRESSED_GHAST =
            ENTITY_TYPES.register("depressed_ghast", () -> EntityType.Builder.of(DepressedGhastEntity::new, MobCategory.MONSTER)
                    .sized(3.5f, 3.5f).build("depressed_ghast"));

    public static final RegistryObject<EntityType<TralaleroTralalaEntity>> TRALALERO_TRALALA =
            ENTITY_TYPES.register("tralalero_tralala",   () -> EntityType.Builder.of(TralaleroTralalaEntity::new, MobCategory.CREATURE)
                    .sized(2f,2f).build("tralalero_tralala"));

    public static final RegistryObject<EntityType<RedPandaEntity>> RED_PANDA =
            ENTITY_TYPES.register("red_panda",   () -> EntityType.Builder.of(RedPandaEntity::new, MobCategory.CREATURE)
                    .sized(0.6f,0.9f).build("red_panda"));

    public static final RegistryObject<EntityType<ChairEntity>> CHAIR =
            ENTITY_TYPES.register("chair_entity", () -> EntityType.Builder.of(ChairEntity::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f).build("chair_entity"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
