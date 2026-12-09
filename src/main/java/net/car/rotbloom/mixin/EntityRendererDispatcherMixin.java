package net.car.rotbloom.mixin;

import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.RotbloomClient;
import net.car.rotbloom.item.ModItems;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.WorldView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderDispatcher.class)
public class EntityRendererDispatcherMixin {
    @Inject(method = "renderShadow", at = @At("HEAD"), cancellable = true)
    private static void rotbloom$bleehhIAmVampireIHaveNoShadow(MatrixStack matrices, VertexConsumerProvider vertexConsumers, Entity entity, float opacity, float tickDelta, WorldView world, float radius, CallbackInfo ci){
        Entity cameraEntity = MinecraftClient.getInstance().cameraEntity;
        if (entity instanceof PlayerEntity plr){
            if (RotbloomClient.isghost&& Rotbloom.bannedUuids.contains(plr.getUuid()) && (MinecraftClient.getInstance().getCameraEntity().getRotationVecClient().dotProduct(plr.getPos().subtract(cameraEntity.getX(), cameraEntity.getY(), cameraEntity.getZ()).normalize()) > 0.5 ||
                    plr.isInSneakingPose() ||
                    MinecraftClient.getInstance().options.getPerspective().isFrontView())){
                if (MinecraftClient.getInstance().options.getPerspective().isFirstPerson() && MinecraftClient.getInstance().player.getActiveItem().isOf(ModItems.ANCIENT_SPYGLASS)){
                    return;
                }
                ci.cancel();
            }
        }
    }
}
