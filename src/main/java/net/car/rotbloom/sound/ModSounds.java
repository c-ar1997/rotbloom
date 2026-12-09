package net.car.rotbloom.sound;

import net.car.rotbloom.Rotbloom;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class ModSounds {

    public static final SoundEvent TRANSLATOR_READ = registerSoundEvent("translator_read");
    public static final SoundEvent TRANSLATOR_SCROLL = registerSoundEvent("translator_scroll");
    public static final SoundEvent ANCIENT_SPYGLASS_USE = registerSoundEvent("ancient_spyglass_use");
    public static final SoundEvent ANCIENT_SPYGLASS_STOP = registerSoundEvent("ancient_spyglass_stop");

    private static SoundEvent registerSoundEvent(String name) {
        Identifier id =  Identifier.of(Rotbloom.MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

    public static void registerSounds() {
        Rotbloom.LOGGER.info("Registering Sounds for " + Rotbloom.MOD_ID);
    }
}
