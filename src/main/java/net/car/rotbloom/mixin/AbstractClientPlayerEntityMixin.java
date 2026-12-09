package net.car.rotbloom.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.authlib.GameProfile;
import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.RotbloomClient;
import net.car.rotbloom.command.GhostToggle;
import net.car.rotbloom.item.ModItems;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.figuramc.figura.model.rendering.AvatarRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractClientPlayerEntity.class)
public abstract class AbstractClientPlayerEntityMixin extends PlayerEntity {
    public AbstractClientPlayerEntityMixin(World world, BlockPos pos, float yaw, GameProfile profile) {
        super(world, pos, yaw, profile);
    }
    @Override
    public boolean shouldRender(double cameraX, double cameraY, double cameraZ) {
        if (Rotbloom.bannedUuids.contains(this.getUuid()) && (MinecraftClient.getInstance().getCameraEntity().getRotationVecClient().dotProduct(this.getPos().subtract(cameraX, cameraY, cameraZ).normalize()) > 0.4 ||
                this.isInSneakingPose() ||
                MinecraftClient.getInstance().options.getPerspective().isFrontView())) {
            if (MinecraftClient.getInstance().options.getPerspective().isFirstPerson() && MinecraftClient.getInstance().player.getActiveItem().isOf(ModItems.ANCIENT_SPYGLASS)){
                return true;
            }
            return !RotbloomClient.isghost;
        }
        return super.shouldRender(cameraX, cameraY, cameraZ);
    }

    @Override
    public boolean shouldRenderName() {
        Entity cameraEntity = MinecraftClient.getInstance().cameraEntity;
        if (Rotbloom.bannedUuids.contains(this.getUuid()) && !MinecraftClient.getInstance().player.getActiveItem().isOf(ModItems.ANCIENT_SPYGLASS) &&(MinecraftClient.getInstance().getCameraEntity().getRotationVecClient().dotProduct(this.getPos().subtract(cameraEntity.getX(), cameraEntity.getY(), cameraEntity.getZ()).normalize()) > 0.5 ||
                this.isInSneakingPose() ||
                MinecraftClient.getInstance().options.getPerspective().isFrontView())){
            return !RotbloomClient.isghost;
        }
        return super.shouldRenderName();
    }

    @ModifyReturnValue(method = "getFovMultiplier",at = @At("RETURN"))
    public float rotbloom$pleaseLetMeSeeMore(float original){
        if (MinecraftClient.getInstance().player.getActiveItem().isOf(ModItems.ANCIENT_SPYGLASS) && MinecraftClient.getInstance().options.getPerspective().isFirstPerson()){
            return 1f;
        }
        return original;
    }
}
