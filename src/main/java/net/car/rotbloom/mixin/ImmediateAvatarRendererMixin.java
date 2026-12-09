package net.car.rotbloom.mixin;

import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.RotbloomClient;
import net.car.rotbloom.item.ModItems;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.figuramc.figura.avatar.Avatar;
import org.figuramc.figura.lua.api.RendererAPI;
import org.figuramc.figura.model.rendering.AvatarRenderer;
import org.figuramc.figura.model.rendering.ImmediateAvatarRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Environment(EnvType.CLIENT)
@Mixin(ImmediateAvatarRenderer.class)
public abstract class ImmediateAvatarRendererMixin extends AvatarRenderer {
    public ImmediateAvatarRendererMixin(Avatar avatar) {
        super(avatar);
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    public void rotbloom$notEvenFiguraCanWithstandMySwagger(CallbackInfoReturnable<Integer> cir){
        PlayerEntity plr = MinecraftClient.getInstance().world.getPlayerByUuid(avatar.owner);
        Entity cameraEntity = MinecraftClient.getInstance().cameraEntity;
        if (plr == null) return;
        if (Rotbloom.bannedUuids.contains(plr.getUuid())&& RotbloomClient.isghost && (MinecraftClient.getInstance().getCameraEntity().getRotationVecClient().dotProduct(plr.getPos().subtract(cameraEntity.getX(), cameraEntity.getY(), cameraEntity.getZ()).normalize()) > 0.5 ||
                plr.isInSneakingPose() ||
                MinecraftClient.getInstance().options.getPerspective().isFrontView())){
            if (MinecraftClient.getInstance().options.getPerspective().isFirstPerson() && MinecraftClient.getInstance().player.getActiveItem().isOf(ModItems.ANCIENT_SPYGLASS)){
                return;
            }
            cir.setReturnValue(0);
        }
    }
}
