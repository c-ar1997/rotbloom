package net.car.rotbloom.mixin.powers;

import io.github.apace100.apoli.component.PowerHolderComponent;
import net.car.rotbloom.components.ModComponents;
import net.car.rotbloom.datagen.ModItemTagProvider;
import net.car.rotbloom.traits.types.CursedByRotPowerType;
import net.car.rotbloom.traits.types.FarmerPowerType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.HungerManager;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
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
            if (stack != null){
                if (stack.getComponents().contains(ModComponents.FOOD_BONUS)) {
                    System.out.println("RAAAH I RAAANNN BRAAGHAGHAHAAAAAAA kms (fatty edition)");
                    int foodBonus = stack.get(ModComponents.FOOD_BONUS).intValue();
                    float satBonus = (float)foodBonus * 0.2f;
                    this.add(foodBonus,satBonus);
                }
                if (PowerHolderComponent.hasPowerType(MinecraftClient.getInstance().player, CursedByRotPowerType.class)){
                    if (stack.isIn(ModItemTagProvider.ROT_CONSUMABLE)){
                        this.add(3,5f);
                        MinecraftClient.getInstance().player.removeStatusEffectInternal(StatusEffects.HUNGER);
                    } else {
                        MinecraftClient.getInstance().player.addStatusEffect(new StatusEffectInstance(StatusEffects.HUNGER,600,0),MinecraftClient.getInstance().player);
                    }
                }
            }
        }
    }
}
