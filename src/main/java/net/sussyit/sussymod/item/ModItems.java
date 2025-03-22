package net.sussyit.sussymod.item;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.sussyit.sussymod.SussyMod;
import net.sussyit.sussymod.entity.ModEntities;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, SussyMod.MOD_ID);

    public static final RegistryObject<Item> AMOGUS = ITEMS.register("amogus",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> STAR_DROP = ITEMS.register("star_drop",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RADIATION_STAFF = ITEMS.register("radiation_staff",
            () -> new Item(new Item.Properties().stacksTo(1)));


    public static final RegistryObject<Item> EL_PRIMO = ITEMS.register("el_primo",
            () -> new KnockbackSwordItem(ModToolTiers.STARDROP, new Item.Properties()
                    .attributes(KnockbackSwordItem.createAttributes(ModToolTiers.STARDROP, 0, -3.7f))));
    public static final RegistryObject<Item> CHIPS = ITEMS.register("chips",
            () -> new Item(new Item.Properties().food(ModFoodProperties.CHIPS)));
    public static final RegistryObject<Item> TRICERATOPS_SPAWN_EGG = ITEMS.register("triceratops_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.TRICERATOPS, 0x53524b, 0xdac741, new Item.Properties()));

    public static final RegistryObject<Item> CARL_SPAWN_EGG = ITEMS.register("carl_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.CARL, 0xffceb4, 0xdac741, new Item.Properties()));

    public static final RegistryObject<Item> INFECTED_SPAWN_EGG = ITEMS.register("infected_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.INFECTED, 0xffceb4, 0xdac741, new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
