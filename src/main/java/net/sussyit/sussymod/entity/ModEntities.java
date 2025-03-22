package net.sussyit.sussymod.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.sussyit.sussymod.SussyMod;
import net.sussyit.sussymod.entity.custom.CarlEntity;
import net.sussyit.sussymod.entity.custom.InfectedEntity;
import net.sussyit.sussymod.entity.custom.TriceratopsEntity;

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

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
