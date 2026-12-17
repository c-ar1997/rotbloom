package net.car.rotbloom.datagen;

import net.car.rotbloom.block.ModBlocks;
import net.car.rotbloom.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.block.Blocks;
import net.minecraft.data.server.recipe.CookingRecipeJsonBuilder;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter exporter) {
        // blightwood
        offerShapelessRecipe(exporter,ModBlocks.BLIGHTWOOD_PLANKS,ModBlocks.BLIGHTWOOD_LOG,"",4);
        createStairsRecipe(ModBlocks.BLIGHTWOOD_STAIRS, Ingredient.ofItems(ModBlocks.BLIGHTWOOD_PLANKS))
                .criterion(hasItem(ModBlocks.BLIGHTWOOD_PLANKS),conditionsFromItem(ModBlocks.BLIGHTWOOD_PLANKS));
        offerSlabRecipe(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLIGHTWOOD_SLAB, ModBlocks.BLIGHTWOOD_PLANKS);
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS,ModBlocks.BLIGHTWOOD_BUTTON)
                .input(ModBlocks.BLIGHTWOOD_PLANKS)
                .criterion(hasItem(ModBlocks.BLIGHTWOOD_PLANKS),conditionsFromItem(ModBlocks.BLIGHTWOOD_PLANKS)).offerTo(exporter);
        createFenceRecipe(ModBlocks.BLIGHTWOOD_FENCE, Ingredient.ofItems(ModBlocks.BLIGHTWOOD_PLANKS))
                .criterion(hasItem(ModBlocks.BLIGHTWOOD_PLANKS),conditionsFromItem(ModBlocks.BLIGHTWOOD_PLANKS)).offerTo(exporter);
        createFenceGateRecipe(ModBlocks.BLIGHTWOOD_FENCE_GATE, Ingredient.ofItems(ModBlocks.BLIGHTWOOD_PLANKS))
                .criterion(hasItem(ModBlocks.BLIGHTWOOD_PLANKS),conditionsFromItem(ModBlocks.BLIGHTWOOD_PLANKS)).offerTo(exporter);
        offerPressurePlateRecipe(exporter,ModBlocks.BLIGHTWOOD_PRESSURE_PLATE,ModBlocks.BLIGHTWOOD_PLANKS);
        createDoorRecipe(ModBlocks.BLIGHTWOOD_DOOR,Ingredient.ofItems(ModBlocks.BLIGHTWOOD_PLANKS))
                .criterion(hasItem(ModBlocks.BLIGHTWOOD_PLANKS),conditionsFromItem(ModBlocks.BLIGHTWOOD_PLANKS)).offerTo(exporter);
        offerWallRecipe(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLIGHTWOOD_TRAPDOOR, ModBlocks.BLIGHTWOOD_PLANKS);
        // blightbark
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS,ModBlocks.BLIGHTBARK_PLANKS,4)
                .input('#', ModItems.BLIGHTBARK)
                .pattern("##")
                .pattern("##")
                .criterion(hasItem(ModItems.BLIGHTBARK), conditionsFromItem(ModItems.BLIGHTBARK))
                .offerTo(exporter);
        createStairsRecipe(ModBlocks.BLIGHTBARK_STAIRS, Ingredient.ofItems(ModBlocks.BLIGHTBARK_PLANKS))
                .criterion(hasItem(ModBlocks.BLIGHTBARK_PLANKS),conditionsFromItem(ModBlocks.BLIGHTBARK_PLANKS));
        offerSlabRecipe(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLIGHTBARK_SLAB, ModBlocks.BLIGHTBARK_PLANKS);
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS,ModBlocks.BLIGHTBARK_BUTTON)
                .input(ModBlocks.BLIGHTBARK_PLANKS)
                .criterion(hasItem(ModBlocks.BLIGHTBARK_PLANKS),conditionsFromItem(ModBlocks.BLIGHTBARK_PLANKS)).offerTo(exporter);
        createFenceRecipe(ModBlocks.BLIGHTBARK_FENCE, Ingredient.ofItems(ModBlocks.BLIGHTBARK_PLANKS))
                .criterion(hasItem(ModBlocks.BLIGHTBARK_PLANKS),conditionsFromItem(ModBlocks.BLIGHTBARK_PLANKS)).offerTo(exporter);
        createFenceGateRecipe(ModBlocks.BLIGHTBARK_FENCE_GATE, Ingredient.ofItems(ModBlocks.BLIGHTBARK_PLANKS))
                .criterion(hasItem(ModBlocks.BLIGHTBARK_PLANKS),conditionsFromItem(ModBlocks.BLIGHTBARK_PLANKS)).offerTo(exporter);
        offerPressurePlateRecipe(exporter,ModBlocks.BLIGHTBARK_PRESSURE_PLATE,ModBlocks.BLIGHTBARK_PLANKS);
        createDoorRecipe(ModBlocks.BLIGHTBARK_DOOR,Ingredient.ofItems(ModBlocks.BLIGHTBARK_PLANKS))
                .criterion(hasItem(ModBlocks.BLIGHTBARK_PLANKS),conditionsFromItem(ModBlocks.BLIGHTBARK_PLANKS)).offerTo(exporter);
        offerWallRecipe(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLIGHTBARK_TRAPDOOR, ModBlocks.BLIGHTBARK_PLANKS);
        // rotstone
        CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItems(ModBlocks.COBBLED_ROTSTONE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROTSTONE.asItem(), 0.1F, 200)
                .criterion("has_cobblestone", conditionsFromItem(ModBlocks.COBBLED_ROTSTONE))
                .offerTo(exporter);
        offer2x2CompactingRecipe(exporter,RecipeCategory.BUILDING_BLOCKS,ModBlocks.ROTSTONE_BRICKS,ModBlocks.ROTSTONE);
        ShapedRecipeJsonBuilder.create(RecipeCategory.FOOD,ModItems.MARSHMALLOW_STICK,1)
                .input('#', Items.STICK)
                .input('$', ModItems.MARSHMALLOW)
                .pattern("$")
                .pattern("#")
                .criterion(hasItem(ModItems.MARSHMALLOW), conditionsFromItem(ModItems.MARSHMALLOW))
                .offerTo(exporter);
    }
}
