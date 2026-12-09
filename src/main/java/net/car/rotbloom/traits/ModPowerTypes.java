package net.car.rotbloom.traits;

import io.github.apace100.apoli.power.Power;
import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.PowerType;
import io.github.apace100.apoli.registry.ApoliRegistries;
import io.github.apace100.calio.data.SerializableData;
import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.traits.types.FarmerPowerType;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModPowerTypes {
    // FUUUUUCK THIS BULLSHIIIT WHY DO NONE OF YOU FUCKIGN DOCUMENT YOUR MODS PROPERLY!!!!!
    // IF YOU MAKE A MOD THATS SUPPOSED TO BE EASILY ADDED ONTO AND EVEN **DATADRIVEN** MAKE SOME GODDAMN DOCUMENTS FOR HTE FUCKING MODDING SIDE OF IT!!!!
    // THIS IS THE FIRST TIME IVE SEEN A MOD FUCKING PRIORITIZE DATAPACK CREATORS OVER MOD DEVS

    // Farmer trait
    public static final PowerConfiguration<PowerType> FARMER = Registry.register(
            ApoliRegistries.POWER_TYPE,
            Identifier.of(Rotbloom.MOD_ID,"farmer"),
            PowerConfiguration.simple(
                    Identifier.of(Rotbloom.MOD_ID,"farmer"),
                    FarmerPowerType::new
            )
    );

    public static void register(){
        Rotbloom.LOGGER.info("Registering traits for " + Rotbloom.MOD_ID);
    }


}
