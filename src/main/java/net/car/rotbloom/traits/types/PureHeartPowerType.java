package net.car.rotbloom.traits.types;

import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.PowerType;
import net.car.rotbloom.traits.ModPowerTypes;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import org.jetbrains.annotations.NotNull;

public class PureHeartPowerType extends PowerType {
    @Override
    public @NotNull PowerConfiguration<?> getConfig() {return ModPowerTypes.PURE_HEART;}

    @Override
    public boolean isActive() {
        return true;
    }

    StatusEffectInstance instance = new StatusEffectInstance(StatusEffects.REGENERATION,60,0);

    @Override
    public void serverTick() {
        LivingEntity holder = this.getHolder();
        if (holder instanceof ServerPlayerEntity plr && plr.age % 51 == 0){
            plr.addStatusEffect(instance, plr);
        }
        super.serverTick();
    }

    @Override
    public boolean shouldTick() {
        return true;
    }

    @Override
    public boolean shouldTickWhenInactive() {
        return true;
    }
}
