package net.car.rotbloom.sound.instances;

import net.car.rotbloom.RotbloomClient;
import net.car.rotbloom.block.custom.entity.RuneBlockEntity;
import net.minecraft.client.sound.*;
import net.minecraft.entity.Entity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.random.Random;
import org.jetbrains.annotations.Nullable;

public class TranslatorSoundInstance extends MovingSoundInstance {

    public TranslatorSoundInstance(SoundEvent soundEvent, SoundCategory soundCategory, Random random) {
        super(soundEvent, soundCategory, random);
        this.repeat = true;
    }

    @Override
    public void tick() {
        if (RotbloomClient.currentUntranslated == null){
            this.setDone();
        }
    }
}
