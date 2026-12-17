package net.car.rotbloom.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import io.github.apace100.apoli.component.PowerHolderComponent;
import net.car.rotbloom.components.ModCCA;
import net.car.rotbloom.components.ModComponents;
import net.car.rotbloom.datagen.ModItemTagProvider;
import net.car.rotbloom.item.ModItems;
import net.car.rotbloom.item.custom.MarshmallowStickItem;
import net.car.rotbloom.traits.types.CursedByRotPowerType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = PlayerEntity.class, priority = 0)
public abstract class PlayerEntityMixin extends LivingEntity {
    protected PlayerEntityMixin(EntityType<? extends LivingEntity> entityType, World world) {
        super(entityType, world);
    }

    @Inject(method = "resetLastAttackedTicks", at = @At("HEAD"), cancellable = true)
    private void rotbloom$noAttackTicksForU(CallbackInfo ci){
        if (this.getMainHandStack().getItem() instanceof MarshmallowStickItem){
            ci.cancel();
        }
    }

    @ModifyReturnValue(method = "isUsingSpyglass", at = @At("RETURN"))
    public boolean rotbloom$isUsingSpyglassANDMYCOOLASSFREAKINGSPYGLASS(boolean original){
        if (this.getActiveItem().isOf(ModItems.ANCIENT_SPYGLASS)){
            return true;
        }
        return original;
    }

    @Inject(method = "eatFood",at = @At("HEAD"))
    public void rotbloom$localBosnianTeenagerBlowsTheirHeadSmooveOffAfterHavingToDealWithClientServerInconsistenciesFor50Years(World world, ItemStack stack, FoodComponent foodComponent, CallbackInfoReturnable<ItemStack> cir){
        if (world.isClient()) return;

        PlayerEntity plr = (PlayerEntity) (Object) this;
        if (stack.getComponents().contains(ModComponents.FOOD_BONUS)) {
            int foodBonus = stack.get(ModComponents.FOOD_BONUS).intValue();
            float satBonus = (float)foodBonus * 0.2f;
            plr.getHungerManager().add(foodBonus,satBonus);
        }
        if (PowerHolderComponent.hasPowerType(MinecraftClient.getInstance().player, CursedByRotPowerType.class)){
            if (stack.isIn(ModItemTagProvider.ROT_CONSUMABLE)){
                plr.getHungerManager().add(3,5f);
                plr.removeStatusEffectInternal(StatusEffects.HUNGER);
            } else {
                plr.addStatusEffect(new StatusEffectInstance(StatusEffects.HUNGER,600,0),MinecraftClient.getInstance().player);
            }
        }
    }

}
