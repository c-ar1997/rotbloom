package net.car.rotbloom.mixin;

import net.minecraft.block.BlockState;
import net.minecraft.block.SpreadableBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(SpreadableBlock.class)
public interface SpreadableBlockAccessor {
    @Invoker("canSurvive")
    boolean rotbloom$canThisStupidAssBlockNotSuffocate(BlockState state, WorldView world, BlockPos pos);
    @Invoker("canSpread")
    boolean rotbloom$canISpreadYouWideOpen(BlockState state, WorldView world, BlockPos pos);
}

