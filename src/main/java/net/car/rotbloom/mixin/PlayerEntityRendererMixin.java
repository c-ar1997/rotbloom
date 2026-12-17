package net.car.rotbloom.mixin;

import net.car.rotbloom.components.ModCCA;
import net.car.rotbloom.item.custom.MarshmallowStickItem;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntityRenderer.class)
public class PlayerEntityRendererMixin {
    @Inject(method = "getArmPose", at = @At("HEAD"), cancellable = true)
    private static void getArmPose(AbstractClientPlayerEntity player, Hand hand, CallbackInfoReturnable<BipedEntityModel.ArmPose> cir) {
        var stackInHand = player.getStackInHand(hand);
        var component = ModCCA.HOLDING_KEY.get(player);
        if (stackInHand.getItem() instanceof MarshmallowStickItem && component.getHolding()) {
            cir.setReturnValue(BipedEntityModel.ArmPose.BLOCK);
        }
    }
}
