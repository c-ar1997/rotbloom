package net.car.rotbloom.traits.types;

import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.PowerType;
import net.car.rotbloom.traits.ModPowerTypes;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import org.jetbrains.annotations.NotNull;

public class EbbAndFlowPowerType extends PowerType {
    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return ModPowerTypes.EBB_AND_FLOW;
    }

    @Override
    public boolean isActive() {
        return true;
    }
}
