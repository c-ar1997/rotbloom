package net.car.rotbloom.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.RotbloomClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(InGameHud.class)
public class InGameHudMixin {
    @WrapWithCondition(method = "renderCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lnet/minecraft/util/Identifier;IIII)V", ordinal = 1))
    private boolean kromium$iAmNotHereYuukiIsJustSchizo(DrawContext instance, Identifier texture, int x, int y, int width, int height){
        if(MinecraftClient.getInstance().targetedEntity != null && MinecraftClient.getInstance().targetedEntity instanceof PlayerEntity player && Rotbloom.bannedUuids.contains(player.getUuid()) && RotbloomClient.isghost){
            return false;
        }
        return true;
    }
}
