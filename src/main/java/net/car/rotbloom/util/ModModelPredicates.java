package net.car.rotbloom.util;

import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.components.ModComponents;
import net.car.rotbloom.item.ModItems;
import net.minecraft.client.item.ModelPredicateProviderRegistry;
import net.minecraft.util.Identifier;

public class ModModelPredicates {
    public static void registerModelPredicateProviders(){
        ModelPredicateProviderRegistry.register(ModItems.MARSHMALLOW_STICK, Identifier.of(Rotbloom.MOD_ID,"cookstate"),((stack, world, entity, seed) -> {
            int cookTime = stack.getOrDefault(ModComponents.COOK_TICKS,0);
            return cookTime <= 50 ? 0.0F : cookTime <= 100 ? 0.2F : cookTime <= 150 ? 0.4F : cookTime == 151 ? 0.6F : 0.8F;
        }));
    }
}
