package net.car.rotbloom.item;

import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {

    public static final ItemGroup ROTBLOOM = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(Rotbloom.MOD_ID,"rotbloom"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.rotbloom"))
                    .icon(() -> new ItemStack(ModItems.BOSS_SOUL)).entries(((displayContext, entries) -> {

                        entries.add(ModItems.PASSIVE_SOUL);
                        entries.add(ModItems.HOSTILE_SOUL);
                        entries.add(ModItems.BOSS_SOUL);
                        entries.add(ModItems.ROTTEN_BONE);
                        entries.add(ModItems.WITHER_BONE);

                        entries.add(ModItems.LESSER_HARVEST);
                        entries.add(ModItems.RUNE_TRANSLATOR);
                        entries.add(ModItems.ANCIENT_SPYGLASS);
                        entries.add(ModItems.CONTRACT);

                        entries.add(ModBlocks.SMALL_HUSK);
                        entries.add(ModBlocks.RITUAL);
                        entries.add(ModBlocks.RUNE);

                        entries.add(ModBlocks.SHADER_TEST);

                        entries.add(ModBlocks.BLIGHTWOOD_LOG);
                        entries.add(ModBlocks.STRIPPED_BLIGHTWOOD_LOG);
                        entries.add(ModBlocks.BLIGHTWOOD);
                        entries.add(ModBlocks.STRIPPED_BLIGHTWOOD);
                        entries.add(ModBlocks.BLIGHTWOOD_PLANKS);
                        entries.add(ModBlocks.BLIGHTWOOD_STAIRS);
                        entries.add(ModBlocks.BLIGHTWOOD_SLAB);
                        entries.add(ModBlocks.BLIGHTWOOD_BUTTON);
                        entries.add(ModBlocks.BLIGHTWOOD_FENCE);
                        entries.add(ModBlocks.BLIGHTWOOD_FENCE_GATE);
                        entries.add(ModBlocks.BLIGHTWOOD_PRESSURE_PLATE);
                        entries.add(ModBlocks.BLIGHTWOOD_TRAPDOOR);
                        entries.add(ModBlocks.BLIGHTWOOD_DOOR);
                        entries.add(ModBlocks.BLIGHTBARK_PLANKS);
                        entries.add(ModBlocks.BLIGHTBARK_STAIRS);
                        entries.add(ModBlocks.BLIGHTBARK_SLAB);
                        entries.add(ModBlocks.BLIGHTBARK_BUTTON);
                        entries.add(ModBlocks.BLIGHTBARK_FENCE);
                        entries.add(ModBlocks.BLIGHTBARK_FENCE_GATE);
                        entries.add(ModBlocks.BLIGHTBARK_PRESSURE_PLATE);
                        entries.add(ModBlocks.BLIGHTBARK_TRAPDOOR);
                        entries.add(ModBlocks.BLIGHTBARK_DOOR);
                        entries.add(ModBlocks.ROTTED_DIRT);
                        entries.add(ModBlocks.ROTTED_GRASS);
                        entries.add(ModBlocks.TALL_ROTTED_GRASS);
                        entries.add(ModBlocks.ROTTED_GRASS_BLOCK);
                        entries.add(ModBlocks.ROTSTONE);
                        entries.add(ModBlocks.ROTSTONE_BRICKS);
                        entries.add(ModBlocks.COBBLED_ROTSTONE);


                    })).build());

    public static void registerItemGroups(){
        Rotbloom.LOGGER.info("Registering Item Groups for" + Rotbloom.MOD_ID);
    }
}
