package net.car.rotbloom.mixin.powers;

import net.car.rotbloom.components.ModComponents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.player.HungerManager;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HungerManager.class)
public abstract class HungerManagerMixin {
    @Shadow
    public abstract void add(int food, float saturationModifier);

    @Inject(method = "eat", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/HungerManager;addInternal(IF)V", shift = At.Shift.AFTER))
    private void rotbloom$fatty(FoodComponent foodComponent, CallbackInfo ci){
        if (MinecraftClient.getInstance().player != null){
            ItemStack stack = MinecraftClient.getInstance().player.getMainHandStack();
            if (stack != null && stack.getComponents().contains(ModComponents.FOOD_BONUS)){
                System.out.println("RAAAH I RAAANNN BRAAGHAGHAHAAAAAAA kms (fatty edition)");
                int foodBonus = stack.get(ModComponents.FOOD_BONUS).intValue();
                float satBonus = (float)foodBonus * 0.2f;
                this.add(foodBonus,satBonus);
            }
        }
    }
}
