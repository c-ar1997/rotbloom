package net.car.rotbloom.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(InGameHud.class)
public interface InGameHudInvoker {
    @Invoker("renderSpyglassOverlay")
    void rotbloom$iFuckingHATEInvokersWhyTheFuckHasMinecraftDecidedToMakeALLOFTHEIRFUCKINGMETHODSPRIVATEIFUCKINGHATEYOUMINECRAFTWITHAPASSIONWHYAREYOULIKETHISKILLYOURSELFMICROSOFT(DrawContext context, float scale);
}
