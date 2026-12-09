package net.car.rotbloom.mixin.powers;

import net.car.rotbloom.components.ModComponents;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.text.TranslatableTextContent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(Item.class)
@Environment(EnvType.CLIENT)
public class ItemMixin {
    @Inject(method = "appendTooltip", at = @At("HEAD"))
    private void rotbloom$lookAtHowFatYouAre(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType type, CallbackInfo ci){
        if (stack != null){
            if (stack.getComponents().contains(ModComponents.FOOD_BONUS)){
                int bonus = stack.getComponents().get(ModComponents.FOOD_BONUS).intValue();
                tooltip.add(Text.translatable("tooltip.rotbloom.foodbonus").append("§8" + bonus));
            }
        }
    }
}
