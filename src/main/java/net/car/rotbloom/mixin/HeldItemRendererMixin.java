package net.car.rotbloom.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.RotbloomClient;
import net.car.rotbloom.components.ModCCA;
import net.car.rotbloom.item.ModItems;
import net.car.rotbloom.item.custom.MarshmallowStickItem;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class HeldItemRendererMixin {

    @Inject(method = "renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/render/model/json/ModelTransformationMode;ZLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",at = @At("HEAD"), cancellable = true)
    public void rotbloom$canWeRollUpABluntCanWeSmokeA50GrandCanWeSpendAllThatMoneyCanWeSpendItOnMyAuntCanIPutItInSomeSavingsYuhYuhYuh(LivingEntity entity, ItemStack stack, ModelTransformationMode renderMode, boolean leftHanded, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, CallbackInfo ci){
        Entity cameraEntity = MinecraftClient.getInstance().cameraEntity;
        if (entity instanceof PlayerEntity plr){
            if (RotbloomClient.isghost && Rotbloom.bannedUuids.contains(plr.getUuid()) && (MinecraftClient.getInstance().getCameraEntity().getRotationVecClient().dotProduct(plr.getPos().subtract(cameraEntity.getX(), cameraEntity.getY(), cameraEntity.getZ()).normalize()) > 0.5 ||
                    plr.isInSneakingPose() ||
                    MinecraftClient.getInstance().options.getPerspective().isFrontView())){
                if (MinecraftClient.getInstance().options.getPerspective().isFirstPerson() && MinecraftClient.getInstance().player.getActiveItem().isOf(ModItems.ANCIENT_SPYGLASS)){
                    return;
                }
                ci.cancel();
            }
        }
    }

    // yo my coworker be losing his fucking mind LMFAOOOOOOOOO what is this

    @Unique
    private int roastTicks;

    @Inject(method = "updateHeldItems", at = @At("HEAD"))
    private void rotbloom$roasting(CallbackInfo ci){
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) return;
        ItemStack stack = player.getMainHandStack();
        if (!(stack.getItem() instanceof MarshmallowStickItem)) return;
        if (ModCCA.HOLDING_KEY.get(player).getHolding()) {
            this.roastTicks++;
        } else {
            this.roastTicks = 0;
        }
    }

    @WrapOperation(method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;Lnet/minecraft/client/network/ClientPlayerEntity;I)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V"))
    private void rotbloom$marshmallowProgress(HeldItemRenderer instance, AbstractClientPlayerEntity player, float tickDelta, float pitch, Hand hand, float swingProgress, ItemStack item, float equipProgress, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, Operation<Void> original) {
        var marsh = item.getItem() instanceof MarshmallowStickItem;
        var holding = ModCCA.HOLDING_KEY.get(player).getHolding();
        var both = marsh && holding;
        original.call(instance, player, tickDelta, pitch, hand, both ? this.rotbloom$swingRoasting(tickDelta) : swingProgress, item, marsh ? holding ? this.rotbloom$equipRoasting(tickDelta) : 0.0f : equipProgress, matrices, vertexConsumers, light);
    }

    @Unique
    private float rotbloom$swingRoasting(float tickDelta) {
        float delta = this.doubleDelta(MathHelper.clamp(this.roastTicks / 6f, 0f, 1f));
        float prevDelta = this.doubleDelta(MathHelper.clamp((this.roastTicks - 1) / 6f, 0f, 1f));
        float current = 1.0f - delta * 0.06f;
        float prev = 1.0f - prevDelta * 0.06f;
        return 1.0f - (prev + tickDelta * (current - prev));
    }

    @Unique
    private float rotbloom$equipRoasting(float tickDelta) {
        float delta3 = this.doubleDelta(MathHelper.clamp(this.roastTicks / 3f, 0f, 1f));
        float delta6 = this.doubleDelta(MathHelper.clamp(this.roastTicks / 6f, 0f, 1f));
        float prevDelta3 = this.doubleDelta(MathHelper.clamp((this.roastTicks - 1) / 3f, 0f, 1f));
        float prevDelta6 = this.doubleDelta(MathHelper.clamp((this.roastTicks - 1) / 6f, 0f, 1f));
        float current = delta3 * .1f + delta6 * 0.2f;
        float prev = prevDelta3 * .1f + prevDelta6 * 0.2f;
        return 0.5f - (prev + tickDelta * (current - prev));
    }

    @Unique
    private float doubleDelta(float delta) {
        return delta * delta * delta * delta;
    }
}
