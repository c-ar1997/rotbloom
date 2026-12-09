package net.car.rotbloom.traits.types;

import io.github.apace100.apoli.condition.EntityCondition;
import io.github.apace100.apoli.power.Power;
import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.PowerType;
import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.traits.ModPowerTypes;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public class FarmerPowerType extends PowerType {

    public FarmerPowerType() {
        super();
    }

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return ModPowerTypes.FARMER;
    }

    @Override
    public boolean isActive() {
        return true;
    }
}
