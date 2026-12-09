package net.car.rotbloom.mixin;

import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.RotbloomClient;
import net.car.rotbloom.item.ModItems;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.CapeFeatureRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CapeFeatureRenderer.class)
public class CapeFeatureRendererMixin {
    @Inject(method = "render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/client/network/AbstractClientPlayerEntity;FFFFFF)V", at = @At("HEAD"), cancellable = true)
    public void rotbloom$getRidOfThatFuckassCape(MatrixStack matrixStack, VertexConsumerProvider vertexConsumerProvider, int i, AbstractClientPlayerEntity abstractClientPlayerEntity, float f, float g, float h, float j, float k, float l, CallbackInfo ci){
        if (abstractClientPlayerEntity == null) return;
        Entity cameraEntity = MinecraftClient.getInstance().cameraEntity;
        if (Rotbloom.bannedUuids.contains(abstractClientPlayerEntity.getUuid()) && RotbloomClient.isghost && (MinecraftClient.getInstance().getCameraEntity().getRotationVecClient().dotProduct(abstractClientPlayerEntity.getPos().subtract(cameraEntity.getX(), cameraEntity.getY(), cameraEntity.getZ()).normalize()) > 0.5 ||
                abstractClientPlayerEntity.isInSneakingPose() ||
                MinecraftClient.getInstance().options.getPerspective().isFrontView())){
            if (MinecraftClient.getInstance().options.getPerspective().isFirstPerson() && MinecraftClient.getInstance().player.getActiveItem().isOf(ModItems.ANCIENT_SPYGLASS)){
                return;
            }
            ci.cancel();
        }
    }
}
