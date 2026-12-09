package net.car.rotbloom.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.RotbloomClient;
import net.car.rotbloom.item.ModItems;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(InGameHud.class)
public class InGameHudMixin{
    private float spyglassScale;
    private final MinecraftClient client;
    private static final Identifier ANCIENT_SPYGLASS_SCOPE = Identifier.of(Rotbloom.MOD_ID,"textures/misc/ancient_spyglass_scope.png");

    public InGameHudMixin(MinecraftClient client) {
        this.client = client;
    }


    @WrapWithCondition(method = "renderCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lnet/minecraft/util/Identifier;IIII)V", ordinal = 1))
    private boolean kromium$iAintHereUrJustSchizo(DrawContext instance, Identifier texture, int x, int y, int width, int height){
        if(MinecraftClient.getInstance().targetedEntity != null && MinecraftClient.getInstance().targetedEntity instanceof PlayerEntity player && Rotbloom.bannedUuids.contains(player.getUuid()) && RotbloomClient.isghost){
            return false;
        }
        return true;
    }

    @ModifyArgs(method = "renderSpyglassOverlay", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawTexture(Lnet/minecraft/util/Identifier;IIIFFIIII)V", ordinal = 0))
    private void rotbloom$renderCoolerSpyglass(Args args){
        if (client.player.getActiveItem().isOf(ModItems.ANCIENT_SPYGLASS)){
            args.set(0,ANCIENT_SPYGLASS_SCOPE);
        }
    }

    @ModifyArgs(method = "renderMiscOverlays", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/InGameHud;renderSpyglassOverlay(Lnet/minecraft/client/gui/DrawContext;F)V", ordinal = 0))
    private void rotbloom$dontLookFiftyFuckingKilometersAway(Args args){
        if (client.player.getActiveItem().isOf(ModItems.ANCIENT_SPYGLASS)){
            //args.set(1,1f);
        }
    }

    /*
    //I FUCKING HATE MYSELF
    @Inject(method = "renderMiscOverlays", at = @At("HEAD"))
    private void rotbloom$makeMySpyglassWorkPlzThanks(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci){
        float f = tickCounter.getLastFrameDuration();
        this.spyglassScale = MathHelper.lerp(0.5F * f, this.spyglassScale, 1.125F);
        if (this.client.options.getPerspective().isFirstPerson()) {
            if (this.client.player.isUsingItem() && this.client.player.getActiveItem().isOf(ModItems.ANCIENT_SPYGLASS)) {
                ((InGameHudInvoker)this).rotbloom$iFuckingHATEInvokersWhyTheFuckHasMinecraftDecidedToMakeALLOFTHEIRFUCKINGMETHODSPRIVATEIFUCKINGHATEYOUMINECRAFTWITHAPASSIONWHYAREYOULIKETHISKILLYOURSELFMICROSOFT(context,spyglassScale);
            } else {
                this.spyglassScale = 0.5f;
            }
        }
    }

     */
}
