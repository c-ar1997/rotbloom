package net.car.rotbloom.components;

import net.car.rotbloom.Rotbloom;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import org.ladysnake.cca.api.v3.component.ComponentKey;
import org.ladysnake.cca.api.v3.component.ComponentRegistry;
import org.ladysnake.cca.api.v3.entity.EntityComponentFactoryRegistry;
import org.ladysnake.cca.api.v3.entity.EntityComponentInitializer;

public class ModCCA implements EntityComponentInitializer {
    public static final ComponentKey<LastPosComponent> LAST_POS_KEY =
            ComponentRegistry.getOrCreate(Identifier.of( Rotbloom.MOD_ID,"last_pos_key"), LastPosComponent.class);
    public static final ComponentKey<HoldingComponent> HOLDING_KEY =
            ComponentRegistry.getOrCreate(Identifier.of( Rotbloom.MOD_ID,"holding_key"), HoldingComponent.class);

    @Override
    public void registerEntityComponentFactories(EntityComponentFactoryRegistry registry) {
        registry.registerFor(PlayerEntity.class,LAST_POS_KEY,playerEntity -> new LastPosComponent());
        registry.registerFor(PlayerEntity.class,HOLDING_KEY,playerEntity -> new HoldingComponent());
    }

    public static void register(){
        System.out.println("Registering CCA Components for " + Rotbloom.MOD_ID);
    }
}
