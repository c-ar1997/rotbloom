package net.car.rotbloom.traits.types;

import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.PowerType;
import net.car.rotbloom.traits.ModPowerTypes;
import org.jetbrains.annotations.NotNull;

public class EnragedPowerType extends PowerType {
    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return ModPowerTypes.ENRAGED;
    }

    @Override
    public boolean isActive() {
        return true;
    }
}
