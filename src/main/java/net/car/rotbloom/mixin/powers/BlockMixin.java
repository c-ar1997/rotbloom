package net.car.rotbloom.mixin.powers;

import io.github.apace100.apoli.component.PowerHolderComponent;
import net.car.rotbloom.traits.ModPowerTypes;
import net.car.rotbloom.traits.types.FarmerPowerType;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.CropBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Block.class)
public abstract class BlockMixin {

    @Shadow
    public static void dropStacks(BlockState state, World world, BlockPos pos) {
        throw new UnsupportedOperationException("Implemented via mixin");
    }

    @Inject(method = "afterBreak", at = @At("TAIL"))
    private void rotbloom$imSoFatAndGreedy(World world, PlayerEntity player, BlockPos pos, BlockState state, BlockEntity blockEntity, ItemStack tool, CallbackInfo ci) {
        if (state.getBlock() instanceof CropBlock){
            if (player != null && PowerHolderComponent.hasPowerType(player,FarmerPowerType.class)){
                dropStacks(state,world,pos);
            }
        }
    }
}
