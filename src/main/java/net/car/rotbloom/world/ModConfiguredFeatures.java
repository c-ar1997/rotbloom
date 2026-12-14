package net.car.rotbloom.world;

import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.block.ModBlocks;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.stateprovider.SimpleBlockStateProvider;


public class ModConfiguredFeatures {
    public static final RegistryKey<ConfiguredFeature<?, ?>> ROTTED_GRASS_KEY = registerKey("rotten_grass");
    public static final RegistryKey<ConfiguredFeature<?, ?>> TALL_ROTTED_GRASS_KEY = registerKey("tall_rotten_grass");

    public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> context) {
        register(context, ROTTED_GRASS_KEY, Feature.RANDOM_PATCH,
                createRandomPatchFeatureConfig(BlockStateProvider.of(ModBlocks.ROTTED_GRASS), 32));
        register(context, TALL_ROTTED_GRASS_KEY, Feature.RANDOM_PATCH,
                createRandomPatchFeatureConfig(BlockStateProvider.of(ModBlocks.TALL_ROTTED_GRASS), 32));
    }

    private static RandomPatchFeatureConfig createRandomPatchFeatureConfig(SimpleBlockStateProvider of, int i) {
        return ConfiguredFeatures.createRandomPatchFeatureConfig(i, PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(of)));
    }

    public static RegistryKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(Rotbloom.MOD_ID, name));
    }

    private static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<ConfiguredFeature<?, ?>> context,
                                                                                   RegistryKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}
