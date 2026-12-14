package net.car.rotbloom.datagen;

import net.car.rotbloom.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        getOrCreateTagBuilder(BlockTags.DIRT)
                .add(ModBlocks.ROTTED_GRASS_BLOCK)
                .add(ModBlocks.ROTTED_DIRT);
        getOrCreateTagBuilder(BlockTags.SHOVEL_MINEABLE)
                .add(ModBlocks.ROTTED_GRASS_BLOCK)
                .add(ModBlocks.ROTTED_DIRT);

        getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE)
                .add(ModBlocks.ROTSTONE)
                .add(ModBlocks.COBBLED_ROTSTONE);

        getOrCreateTagBuilder(BlockTags.AXE_MINEABLE)
                .add(ModBlocks.BLIGHTWOOD)
                .add(ModBlocks.BLIGHTWOOD_PLANKS)
                .add(ModBlocks.BLIGHTWOOD_LOG)
                .add(ModBlocks.STRIPPED_BLIGHTWOOD)
                .add(ModBlocks.STRIPPED_BLIGHTWOOD_LOG)
                .add(ModBlocks.BLIGHTWOOD_PLANKS)
                .add(ModBlocks.BLIGHTWOOD_STAIRS)
                .add(ModBlocks.BLIGHTWOOD_SLAB)
                .add(ModBlocks.BLIGHTWOOD_BUTTON)
                .add(ModBlocks.BLIGHTWOOD_FENCE)
                .add(ModBlocks.BLIGHTWOOD_FENCE_GATE)
                .add(ModBlocks.BLIGHTWOOD_DOOR)
                .add(ModBlocks.BLIGHTWOOD_TRAPDOOR)
                .add(ModBlocks.BLIGHTBARK_PRESSURE_PLATE)
                .add(ModBlocks.BLIGHTBARK_PLANKS)
                .add(ModBlocks.BLIGHTBARK_STAIRS)
                .add(ModBlocks.BLIGHTBARK_SLAB)
                .add(ModBlocks.BLIGHTBARK_BUTTON)
                .add(ModBlocks.BLIGHTBARK_FENCE)
                .add(ModBlocks.BLIGHTBARK_FENCE_GATE)
                .add(ModBlocks.BLIGHTBARK_DOOR)
                .add(ModBlocks.BLIGHTBARK_TRAPDOOR)
                .add(ModBlocks.BLIGHTBARK_PRESSURE_PLATE);

        getOrCreateTagBuilder(BlockTags.LOGS_THAT_BURN)
                .add(ModBlocks.BLIGHTWOOD_LOG)
                .add(ModBlocks.STRIPPED_BLIGHTWOOD_LOG)
                .add(ModBlocks.BLIGHTWOOD)
                .add(ModBlocks.STRIPPED_BLIGHTWOOD);

        getOrCreateTagBuilder(BlockTags.FENCES)
                .add(ModBlocks.BLIGHTBARK_FENCE)
                .add(ModBlocks.BLIGHTWOOD_FENCE);
        getOrCreateTagBuilder(BlockTags.FENCE_GATES)
                .add(ModBlocks.BLIGHTBARK_FENCE_GATE)
                .add(ModBlocks.BLIGHTWOOD_FENCE_GATE);
        getOrCreateTagBuilder(BlockTags.WOODEN_FENCES)
                .add(ModBlocks.BLIGHTBARK_FENCE_GATE)
                .add(ModBlocks.BLIGHTWOOD_FENCE);
    }
}
