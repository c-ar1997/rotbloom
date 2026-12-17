package net.car.rotbloom.datagen;

import net.car.rotbloom.block.ModBlocks;
import net.car.rotbloom.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.block.Blocks;
import net.minecraft.data.client.*;
import net.minecraft.util.Identifier;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        blockStateModelGenerator.registerSimpleState(ModBlocks.SMALL_HUSK);
        blockStateModelGenerator.registerSimpleState(ModBlocks.RUNE);
        blockStateModelGenerator.registerSimpleState(ModBlocks.RITUAL);

        Identifier identifier = TextureMap.getId(ModBlocks.ROTTED_DIRT);
        Identifier normalModelId = TexturedModel.CUBE_BOTTOM_TOP.upload(ModBlocks.ROTTED_GRASS_BLOCK, blockStateModelGenerator.modelCollector);
        TextureMap textureMap = new TextureMap()
                .put(TextureKey.BOTTOM, identifier)
                .inherit(TextureKey.BOTTOM, TextureKey.PARTICLE)
                .put(TextureKey.TOP, TextureMap.getSubId(ModBlocks.ROTTED_GRASS_BLOCK, "_top"))
                .put(TextureKey.SIDE, TextureMap.getSubId(ModBlocks.ROTTED_GRASS_BLOCK, "_snow"));
        Identifier snowyModelId = Models.CUBE_BOTTOM_TOP.upload(ModBlocks.ROTTED_GRASS_BLOCK, "_snow", textureMap, blockStateModelGenerator.modelCollector);

        blockStateModelGenerator.registerTopSoil(ModBlocks.ROTTED_GRASS_BLOCK,normalModelId,BlockStateVariant.create().put(VariantSettings.MODEL, snowyModelId));
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ROTTED_DIRT);
        blockStateModelGenerator.registerTintableCross(ModBlocks.ROTTED_GRASS, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerDoubleBlock(ModBlocks.TALL_ROTTED_GRASS, BlockStateModelGenerator.TintType.NOT_TINTED);

        blockStateModelGenerator.registerLog(ModBlocks.BLIGHTWOOD_LOG).log(ModBlocks.BLIGHTWOOD_LOG).wood(ModBlocks.BLIGHTWOOD);
        blockStateModelGenerator.registerLog(ModBlocks.STRIPPED_BLIGHTWOOD_LOG).log(ModBlocks.STRIPPED_BLIGHTWOOD_LOG).wood(ModBlocks.STRIPPED_BLIGHTWOOD);

        BlockStateModelGenerator.BlockTexturePool blightwoodPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.BLIGHTWOOD_PLANKS);
        blightwoodPool.stairs(ModBlocks.BLIGHTWOOD_STAIRS);
        blightwoodPool.slab(ModBlocks.BLIGHTWOOD_SLAB);
        blightwoodPool.button(ModBlocks.BLIGHTWOOD_BUTTON);
        blightwoodPool.pressurePlate(ModBlocks.BLIGHTWOOD_PRESSURE_PLATE);
        blightwoodPool.fence(ModBlocks.BLIGHTWOOD_FENCE);
        blightwoodPool.fenceGate(ModBlocks.BLIGHTWOOD_FENCE_GATE);
        blockStateModelGenerator.registerDoor(ModBlocks.BLIGHTWOOD_DOOR);
        blockStateModelGenerator.registerOrientableTrapdoor(ModBlocks.BLIGHTWOOD_TRAPDOOR);

        BlockStateModelGenerator.BlockTexturePool blightbarkPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.BLIGHTBARK_PLANKS);
        blightbarkPool.stairs(ModBlocks.BLIGHTBARK_STAIRS);
        blightbarkPool.slab(ModBlocks.BLIGHTBARK_SLAB);
        blightbarkPool.button(ModBlocks.BLIGHTBARK_BUTTON);
        blightbarkPool.pressurePlate(ModBlocks.BLIGHTBARK_PRESSURE_PLATE);
        blightbarkPool.fence(ModBlocks.BLIGHTBARK_FENCE);
        blightbarkPool.fenceGate(ModBlocks.BLIGHTBARK_FENCE_GATE);
        blockStateModelGenerator.registerDoor(ModBlocks.BLIGHTBARK_DOOR);
        blockStateModelGenerator.registerOrientableTrapdoor(ModBlocks.BLIGHTBARK_TRAPDOOR);

        blockStateModelGenerator.registerMirrorable(ModBlocks.ROTSTONE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ROTSTONE_BRICKS);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.COBBLED_ROTSTONE);

    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.HOSTILE_SOUL, Models.GENERATED);
        itemModelGenerator.register(ModItems.PASSIVE_SOUL, Models.GENERATED);
        itemModelGenerator.register(ModItems.BOSS_SOUL, Models.GENERATED);
        itemModelGenerator.register(ModItems.ROTTEN_BONE, Models.GENERATED);
        itemModelGenerator.register(ModItems.WITHER_BONE, Models.GENERATED);
        itemModelGenerator.register(ModItems.CONTRACT, Models.GENERATED);
        itemModelGenerator.register(ModItems.BLIGHTBARK, Models.GENERATED);

        itemModelGenerator.register(ModItems.LESSER_HARVEST, Models.HANDHELD);
    }
}
