package net.hioenurs.simplemod.datagen;

import net.hioenurs.simplemod.SimpleMod;
import net.hioenurs.simplemod.block.ModBlocks;
import net.hioenurs.simplemod.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        List<ItemLike> BISMUTH_INGOT_SMELTABLES = List.of(ModItems.RAW_BISMUTH);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.BISMUTH_BLOCK.get())
                .pattern("BBB")
                .pattern("BBB")
                .pattern("BBB")
                .define('B', ModItems.BISMUTH_INGOT.get())
                .unlockedBy("has_bismuth", has(ModItems.BISMUTH_INGOT)).save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.BISMUTH_INGOT.get(), 9)
                .requires(ModBlocks.BISMUTH_BLOCK)
                .unlockedBy("has_bismuth_block", has(ModBlocks.BISMUTH_BLOCK)).save(recipeOutput);

        oreSmelting(recipeOutput, BISMUTH_INGOT_SMELTABLES, RecipeCategory.MISC, ModItems.BISMUTH_INGOT.get(),
                0.25f, 200, "bismuth_ingot");

        stairBuilder(ModBlocks.BISMUTH_STAIRS.get(), Ingredient.of(ModItems.BISMUTH_INGOT)).group("bismuth_ingot")
                .unlockedBy("has_bismuth", has(ModItems.BISMUTH_INGOT)).save(recipeOutput);

        slab(recipeOutput, RecipeCategory.BUILDING_BLOCKS, ModBlocks.BISMUTH_SLAB.get(), ModItems.BISMUTH_INGOT.get());

        buttonBuilder(ModBlocks.BISMUTH_BUTTON.get(), Ingredient.of(ModItems.BISMUTH_INGOT.get())).group("bismuth")
                .unlockedBy("has_bismuth", has(ModItems.BISMUTH_INGOT.get())).save(recipeOutput);
        pressurePlate(recipeOutput, ModBlocks.BISMUTH_PRESSURE_PLATE.get(), ModItems.BISMUTH_INGOT.get());

        fenceBuilder(ModBlocks.BISMUTH_FENCE.get(), Ingredient.of(ModItems.BISMUTH_INGOT.get())).group("bismuth")
                .unlockedBy("has_bismuth", has(ModItems.BISMUTH_INGOT.get())).save(recipeOutput);
        fenceGateBuilder(ModBlocks.BISMUTH_FENCE_GATE.get(), Ingredient.of(ModItems.BISMUTH_INGOT.get())).group("bismuth")
                .unlockedBy("has_bismuth", has(ModItems.BISMUTH_INGOT.get())).save(recipeOutput);
        wall(recipeOutput, RecipeCategory.BUILDING_BLOCKS, ModBlocks.BISMUTH_WALL.get(), ModItems.BISMUTH_INGOT.get());

        doorBuilder(ModBlocks.BISMUTH_DOOR.get(), Ingredient.of(ModItems.BISMUTH_INGOT.get())).group("bismuth")
                .unlockedBy("has_bismuth", has(ModItems.BISMUTH_INGOT.get())).save(recipeOutput);
        trapdoorBuilder(ModBlocks.BISMUTH_TRAPDOOR.get(), Ingredient.of(ModItems.BISMUTH_INGOT.get())).group("bismuth")
                .unlockedBy("has_bismuth", has(ModItems.BISMUTH_INGOT.get())).save(recipeOutput);
    }

    protected static void oreSmelting(RecipeOutput recipeOutput, List<ItemLike> pIngredients, RecipeCategory pCategory,
                                      ItemLike pResult, float pExperience, int pCookingTime, String pGroup) {
        oreCooking(recipeOutput, RecipeSerializer.SMELTING_RECIPE, SmeltingRecipe::new, pIngredients, pCategory,
                pResult, pExperience, pCookingTime, pGroup, "_from_smelting");
    }

    protected static void oreBlasting(RecipeOutput recipeOutput, List<ItemLike> pIngredients, RecipeCategory pCategory,
                                      ItemLike pResult, float pExperience, int pCookingTime, String pGroup) {
        oreCooking(recipeOutput, RecipeSerializer.BLASTING_RECIPE, BlastingRecipe::new, pIngredients, pCategory,
                pResult, pExperience, pCookingTime, pGroup, "_from_blasting");
    }

    protected static <T extends AbstractCookingRecipe> void  oreCooking(RecipeOutput recipeOutput,
                                                                        RecipeSerializer<T> pCookingSerializer,
                                                                        AbstractCookingRecipe.Factory<T> factory,
                                                                        List<ItemLike> pIngredients,
                                                                        RecipeCategory pCategory, ItemLike pResult,
                                                                        float pExperience, int pCookingTime,
                                                                        String pGroup, String pRecipeName) {
        for (ItemLike itemLike : pIngredients) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemLike), pCategory, pResult, pExperience, pCookingTime,
                    pCookingSerializer, factory).group(pGroup).unlockedBy(getHasName(itemLike),
                    has(itemLike)).save(recipeOutput,
                    SimpleMod.MODID + ":" + getItemName(pResult) + pRecipeName + "_" + getItemName(itemLike));
        }
    }
}
