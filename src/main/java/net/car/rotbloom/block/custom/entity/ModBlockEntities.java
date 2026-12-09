package net.car.rotbloom.block.custom.entity;

import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.block.ModBlocks;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlockEntities {

    public static final BlockEntityType<RuneBlockEntity> RUNE_BLOCK_ENTITY =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of(Rotbloom.MOD_ID, "rune_entity"),
                    BlockEntityType.Builder.create(RuneBlockEntity::new, ModBlocks.RUNE).build());
    public static final BlockEntityType<RitualBlockEntity> RITUAL_BLOCK_ENTITY =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of(Rotbloom.MOD_ID, "ritual_entity"),
                    BlockEntityType.Builder.create(RitualBlockEntity::new, ModBlocks.RITUAL).build());

    public static void registerBlockEntities(){
        Rotbloom.LOGGER.info("Registering Block Entities for " + Rotbloom.MOD_ID);
    }
}
