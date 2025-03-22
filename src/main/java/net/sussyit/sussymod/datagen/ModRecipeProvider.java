package net.sussyit.sussymod.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;
import net.sussyit.sussymod.SussyMod;
import net.sussyit.sussymod.block.ModBlocks;
import net.sussyit.sussymod.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {


    public ModRecipeProvider(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pRegistries) {
        super(pOutput, pRegistries);
    }

    @Override
    protected void buildRecipes(RecipeOutput pRecipeOutput) {

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.AMOGUS.get())
                .pattern("AAA")
                .pattern("ABA")
                .pattern("A A")
                .define('A', Blocks.RED_WOOL)
                .define('B', Blocks.GLASS_PANE)
                .unlockedBy("has_red-wool", has(Blocks.RED_WOOL))
                .unlockedBy("has_glass_pane", has(Blocks.GLASS_PANE))
                .save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, ModBlocks.MAGIC_BLOCK.get())
                .pattern("AAA")
                .pattern("ABA")
                .pattern("AAA")
                .define('A', Blocks.SLIME_BLOCK)
                .define('B', Blocks.REDSTONE_BLOCK)
                .unlockedBy("has_slime_block", has(Blocks.SLIME_BLOCK))
                .unlockedBy("has_redstone_block", has(Blocks.REDSTONE_BLOCK))
                .save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.EL_PRIMO.get())
                .pattern("AAA")
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModItems.STAR_DROP.get())
                .unlockedBy(getHasName(ModItems.STAR_DROP.get()), has(ModItems.STAR_DROP.get()))
                .save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOEW_BLOCK.get())
                .pattern("AAA")
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModItems.AMOGUS.get())
                .unlockedBy(getHasName(ModItems.AMOGUS.get()), has(ModItems.AMOGUS.get()))
                .save(pRecipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.AMOGUS.get(), 9)
                .requires(ModBlocks.MOEW_BLOCK.get())
                .unlockedBy(getHasName(ModBlocks.MOEW_BLOCK.get()), has(ModBlocks.MOEW_BLOCK.get()))
                .save(pRecipeOutput, SussyMod.MOD_ID + ":amogus_from_moew_block");

        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(Items.BAKED_POTATO), // Input
                        RecipeCategory.FOOD,              // Recipe category
                        ModItems.CHIPS.get(),              // Output
                        0.2F,                              // XP reward
                        200                                // Cooking time (default: 10 sec)
                )
                .unlockedBy(getHasName(Items.BAKED_POTATO), has(Items.BAKED_POTATO)) // Unlock condition
                .save(pRecipeOutput, SussyMod.MOD_ID + "chips_from_smelting");


    }
}
