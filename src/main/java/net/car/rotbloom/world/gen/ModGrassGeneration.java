package net.car.rotbloom.world.gen;

import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.world.ModPlacedFeatures;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.gen.GenerationStep;

public class ModGrassGeneration {
    public static void generateGrass() {
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(RegistryKey.of(RegistryKeys.BIOME, Identifier.of(Rotbloom.MOD_ID,"rotting_woodlands"))),
                GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.ROTTED_GRASS_PLACED_KEY);
    }
}
