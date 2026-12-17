package net.car.rotbloom.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.car.rotbloom.item.ModItems;
import net.car.rotbloom.item.custom.MarshmallowStickItem;
import net.car.rotbloom.networking.Jerk4KirkC2SPacket;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MinecraftClient.class)
public class MinecraftClientMixin {

    @Shadow
    @Final
    public GameOptions options;

    @Shadow
    @Nullable
    public ClientPlayerEntity player;
    @Unique
    private boolean rotbloom$holding = false;

    @WrapOperation(method = "handleInputEvents", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/MinecraftClient;doAttack()Z"))
    private boolean rotbloom$dontFuckingSwingYouSwine(MinecraftClient instance, Operation<Boolean> original){
        if (this.player != null && (this.player.getMainHandStack().getItem() instanceof MarshmallowStickItem)) {
            return false;
        }
        return original.call(instance);
    }

    @WrapOperation(method = "handleInputEvents", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/MinecraftClient;handleBlockBreaking(Z)V"))
    private void rotbloom$holding(MinecraftClient instance, boolean breaking, Operation<Void> original){
        boolean holding = this.options.attackKey.isPressed();
        if (holding != this.rotbloom$holding) {
            this.rotbloom$holding = holding;
            ClientPlayNetworking.send(new Jerk4KirkC2SPacket(holding));
        }
        if (this.player == null || !(this.player.getMainHandStack().getItem() instanceof MarshmallowStickItem)) {
            original.call(instance, breaking);
        }
    }
}
