package net.car.rotbloom.datagen;

import net.car.rotbloom.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLootTableProvider;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.data.DataWriter;
import net.minecraft.loot.LootTable;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class ModLootTableProvider extends FabricBlockLootTableProvider {

    public ModLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        addDrop(ModBlocks.SMALL_HUSK);
        addDrop(ModBlocks.RITUAL);
        addDrop(ModBlocks.RUNE);

        // rotstone
        addDrop(ModBlocks.ROTSTONE, block -> drops(ModBlocks.ROTSTONE,ModBlocks.COBBLED_ROTSTONE));
        addDrop(ModBlocks.ROTSTONE_BRICKS);
        addDrop(ModBlocks.ROTTED_DIRT);
        // blightwood
        addDrop(ModBlocks.BLIGHTWOOD);
        addDrop(ModBlocks.STRIPPED_BLIGHTWOOD);
        addDrop(ModBlocks.BLIGHTWOOD_LOG);
        addDrop(ModBlocks.STRIPPED_BLIGHTWOOD_LOG);
        addDrop(ModBlocks.BLIGHTWOOD_PLANKS);
        addDrop(ModBlocks.BLIGHTWOOD_SLAB,slabDrops(ModBlocks.BLIGHTWOOD_SLAB));
        addDrop(ModBlocks.BLIGHTWOOD_STAIRS);
        addDrop(ModBlocks.BLIGHTWOOD_FENCE);
        addDrop(ModBlocks.BLIGHTWOOD_FENCE_GATE);
        addDrop(ModBlocks.BLIGHTWOOD_BUTTON);
        addDrop(ModBlocks.BLIGHTWOOD_PRESSURE_PLATE);
        addDrop(ModBlocks.BLIGHTWOOD_DOOR,doorDrops(ModBlocks.BLIGHTWOOD_DOOR));
        // blightbark
        addDrop(ModBlocks.BLIGHTBARK_PLANKS);
        addDrop(ModBlocks.BLIGHTBARK_SLAB,slabDrops(ModBlocks.BLIGHTBARK_SLAB));
        addDrop(ModBlocks.BLIGHTBARK_STAIRS);
        addDrop(ModBlocks.BLIGHTBARK_FENCE);
        addDrop(ModBlocks.BLIGHTBARK_FENCE_GATE);
        addDrop(ModBlocks.BLIGHTBARK_BUTTON);
        addDrop(ModBlocks.BLIGHTBARK_PRESSURE_PLATE);
        addDrop(ModBlocks.BLIGHTBARK_DOOR,doorDrops(ModBlocks.BLIGHTWOOD_DOOR));
        //
        addDrop(ModBlocks.ROTTED_GRASS_BLOCK, block -> drops(ModBlocks.ROTTED_GRASS_BLOCK,ModBlocks.ROTTED_DIRT));
        addDrop(ModBlocks.ROTTED_GRASS,block -> shortPlantDrops(ModBlocks.ROTTED_GRASS));
        addDrop(ModBlocks.TALL_ROTTED_GRASS,block -> tallPlantDrops(ModBlocks.TALL_ROTTED_GRASS,ModBlocks.ROTTED_GRASS));
        addDrop(ModBlocks.COBBLED_ROTSTONE);
    }
}
