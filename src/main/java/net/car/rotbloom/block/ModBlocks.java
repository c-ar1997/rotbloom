package net.car.rotbloom.block;

import com.ibm.icu.util.CodePointTrie;
import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.block.custom.*;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlocks {

    public static final Block SMALL_HUSK = registerBlock("small_husk",
            new SmallHusk(FabricBlockSettings.copyOf(Blocks.BONE_BLOCK)));
    public static final Block RUNE = registerBlock("rune",
            new RuneBlock(WoodType.CRIMSON,AbstractBlock.Settings.copy(Blocks.IRON_BLOCK)));
    public static final Block RITUAL = registerBlock("ritual",
            new RitualBlock(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK)));

    public static final Block ROTTED_GRASS_BLOCK = registerBlock("rotten_grass_block",
            new RottenGrassBlock(AbstractBlock.Settings.copy(Blocks.GRASS_BLOCK)));
    public static final Block ROTTED_DIRT = registerBlock("rotten_dirt",
            new Block(AbstractBlock.Settings.copy(Blocks.DIRT)));
    public static final Block ROTTED_GRASS = registerBlock("rotten_grass",
            new RottenGrassPlantBlock(AbstractBlock.Settings.copy(Blocks.SHORT_GRASS)));
    public static final Block TALL_ROTTED_GRASS = registerBlock("tall_rotten_grass",
            new TallPlantBlock(AbstractBlock.Settings.copy(Blocks.TALL_GRASS)));

    public static final Block SHADER_TEST = registerBlock("shader_test",
            new ShaderTest(AbstractBlock.Settings.copy(Blocks.BLACK_CONCRETE)));

    public static final Block ROTSTONE = registerBlock("rotstone",
            new Block(AbstractBlock.Settings.copy(Blocks.STONE) ));
    public static final Block ROTSTONE_BRICKS = registerBlock("rotstone_bricks",
            new Block(AbstractBlock.Settings.copy(Blocks.STONE_BRICKS) ));
    public static final Block COBBLED_ROTSTONE = registerBlock("cobbled_rotstone",
            new Block(AbstractBlock.Settings.copy(Blocks.COBBLESTONE)));

    public static final Block BLIGHTWOOD_LOG = registerBlock("blightwood_log",
            new BlightwoodPillarBlock(AbstractBlock.Settings.copy(Blocks.OAK_LOG)));
    public static final Block BLIGHTWOOD = registerBlock("blightwood",
            new BlightwoodPillarBlock(AbstractBlock.Settings.copy(Blocks.OAK_WOOD)));
    public static final Block STRIPPED_BLIGHTWOOD_LOG = registerBlock("stripped_blightwood_log",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.STRIPPED_OAK_LOG)));
    public static final Block STRIPPED_BLIGHTWOOD = registerBlock("stripped_blightwood",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.STRIPPED_OAK_WOOD)));

    public static final Block BLIGHTWOOD_PLANKS = registerBlock("blightwood_planks",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.JUNGLE_PLANKS)));
    public static final Block BLIGHTWOOD_STAIRS = registerBlock("blightwood_stairs",
            new StairsBlock(ModBlocks.BLIGHTWOOD_PLANKS.getDefaultState(),AbstractBlock.Settings.copy(Blocks.JUNGLE_STAIRS)));
    public static final Block BLIGHTWOOD_SLAB = registerBlock("blightwood_slab",
            new SlabBlock(AbstractBlock.Settings.copy(Blocks.JUNGLE_SLAB)));
    public static final Block BLIGHTWOOD_BUTTON = registerBlock("blightwood_button",
            new ButtonBlock(BlockSetType.JUNGLE,20,AbstractBlock.Settings.copy(Blocks.JUNGLE_BUTTON)));
    public static final Block BLIGHTWOOD_PRESSURE_PLATE = registerBlock("blightwood_pressure_plate",
            new PressurePlateBlock(BlockSetType.JUNGLE,AbstractBlock.Settings.copy(Blocks.JUNGLE_PRESSURE_PLATE)));
    public static final Block BLIGHTWOOD_FENCE = registerBlock("blightwood_fence",
            new FenceBlock(AbstractBlock.Settings.copy(Blocks.JUNGLE_FENCE)));
    public static final Block BLIGHTWOOD_FENCE_GATE = registerBlock("blightwood_fence_gate",
            new FenceGateBlock(WoodType.JUNGLE,AbstractBlock.Settings.copy(Blocks.JUNGLE_SLAB)));
    public static final Block BLIGHTWOOD_DOOR = registerBlock("blightwood_door",
            new DoorBlock(BlockSetType.JUNGLE,AbstractBlock.Settings.copy(Blocks.JUNGLE_DOOR)));
    public static final Block BLIGHTWOOD_TRAPDOOR = registerBlock("blightwood_trapdoor",
            new TrapdoorBlock(BlockSetType.JUNGLE,AbstractBlock.Settings.copy(Blocks.JUNGLE_TRAPDOOR)));

    public static final Block BLIGHTBARK_PLANKS = registerBlock("blightbark_planks",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.JUNGLE_PLANKS)));
    public static final Block BLIGHTBARK_STAIRS = registerBlock("blightbark_stairs",
            new StairsBlock(ModBlocks.BLIGHTBARK_PLANKS.getDefaultState(),AbstractBlock.Settings.copy(Blocks.JUNGLE_STAIRS)));
    public static final Block BLIGHTBARK_SLAB = registerBlock("blightbark_slab",
            new SlabBlock(AbstractBlock.Settings.copy(Blocks.JUNGLE_SLAB)));
    public static final Block BLIGHTBARK_BUTTON = registerBlock("blightbark_button",
            new ButtonBlock(BlockSetType.JUNGLE,20,AbstractBlock.Settings.copy(Blocks.JUNGLE_BUTTON)));
    public static final Block BLIGHTBARK_PRESSURE_PLATE = registerBlock("blightbark_pressure_plate",
            new PressurePlateBlock(BlockSetType.JUNGLE,AbstractBlock.Settings.copy(Blocks.JUNGLE_PRESSURE_PLATE)));
    public static final Block BLIGHTBARK_FENCE = registerBlock("blightbark_fence",
            new FenceBlock(AbstractBlock.Settings.copy(Blocks.JUNGLE_FENCE)));
    public static final Block BLIGHTBARK_FENCE_GATE = registerBlock("blightbark_fence_gate",
            new FenceGateBlock(WoodType.JUNGLE,AbstractBlock.Settings.copy(Blocks.JUNGLE_SLAB)));
    public static final Block BLIGHTBARK_DOOR = registerBlock("blightbark_door",
            new DoorBlock(BlockSetType.JUNGLE,AbstractBlock.Settings.copy(Blocks.JUNGLE_DOOR)));
    public static final Block BLIGHTBARK_TRAPDOOR = registerBlock("blightbark_trapdoor",
            new TrapdoorBlock(BlockSetType.JUNGLE,AbstractBlock.Settings.copy(Blocks.JUNGLE_TRAPDOOR)));

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(Rotbloom.MOD_ID, name), block);
    }

    private static Item registerBlockItem(String name, Block block){
        return Registry.register(Registries.ITEM, Identifier.of(Rotbloom.MOD_ID,name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void registerModBlocks() {
        Rotbloom.LOGGER.info("Registering blocks for: " + Rotbloom.MOD_ID);
    }
}
