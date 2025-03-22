package net.sussyit.sussymod.item;


import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.ForgeTier;
import net.sussyit.sussymod.util.ModTags;

public class ModToolTiers {
    public static final Tier STARDROP = new ForgeTier(30, 4, 1.0f, 20,
            ModTags.Blocks.NEEDS_EL_PRIMO, () -> Ingredient.of(Items.MILK_BUCKET),
            ModTags.Blocks.INCORRECT_FOR_EL_PRIMO);
}
