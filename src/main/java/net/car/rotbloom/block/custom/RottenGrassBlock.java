package net.car.rotbloom.block.custom;

import com.mojang.serialization.MapCodec;
import net.car.rotbloom.block.ModBlocks;
import net.car.rotbloom.mixin.SpreadableBlockAccessor;
import net.car.rotbloom.world.ModConfiguredFeatures;
import net.minecraft.block.BlockState;
import net.minecraft.block.Fertilizable;
import net.minecraft.block.GrassBlock;
import net.minecraft.block.SpreadableBlock;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.gen.feature.ConfiguredFeature;

public class RottenGrassBlock extends SpreadableBlock implements Fertilizable {
    public static final MapCodec<RottenGrassBlock> CODEC = createCodec(RottenGrassBlock::new);
    public RottenGrassBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected MapCodec<? extends SpreadableBlock> getCodec() {
        return CODEC;
    }


    @Override
    public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {return world.getBlockState(pos.up()).isAir();}

    @Override
    public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {return true;}

    @Override
    protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        if (!((SpreadableBlockAccessor)this).rotbloom$canThisStupidAssBlockNotSuffocate(state, world, pos)) {
            world.setBlockState(pos, ModBlocks.ROTTED_DIRT.getDefaultState());
        } else {
            if (world.getLightLevel(pos.up()) >= 9) {
                BlockState blockState = this.getDefaultState();

                for (int i = 0; i < 4; i++) {
                    BlockPos blockPos = pos.add(random.nextInt(3) - 1, random.nextInt(5) - 3, random.nextInt(3) - 1);
                    if (world.getBlockState(blockPos).isOf(ModBlocks.ROTTED_DIRT) && ((SpreadableBlockAccessor)this).rotbloom$canISpreadYouWideOpen(blockState, world, blockPos)) {
                        world.setBlockState(blockPos, blockState);
                    }
                }
            }
        }
    }

    @Override
    public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
        world.getRegistryManager()
                .getOptional(RegistryKeys.CONFIGURED_FEATURE)
                .flatMap(key -> key.getEntry(ModConfiguredFeatures.ROTTED_GRASS_KEY))
                .ifPresent(entry -> ((ConfiguredFeature)entry.value()).generate(world, world.getChunkManager().getChunkGenerator(), random, pos.up()));
    }
}