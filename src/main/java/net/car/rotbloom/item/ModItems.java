package net.car.rotbloom.item;

import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.components.ModComponents;
import net.car.rotbloom.item.custom.*;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.component.type.FoodComponents;
import net.minecraft.item.Item;
import net.minecraft.item.SwordItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

import java.util.IdentityHashMap;
import java.util.UUID;

public class ModItems {
    public static final Item HOSTILE_SOUL = registerItem("hostile_soul", new Item(new Item.Settings().rarity(Rarity.RARE)));
    public static final Item PASSIVE_SOUL = registerItem("passive_soul", new Item(new Item.Settings().rarity(Rarity.UNCOMMON)));
    public static final Item BOSS_SOUL = registerItem("boss_soul", new Item(new Item.Settings().rarity(Rarity.EPIC)));
    public static final Item ROTTEN_BONE = registerItem("rotten_bone", new Item(new Item.Settings().rarity(Rarity.UNCOMMON)));
    public static final Item WITHER_BONE = registerItem("wither_bone", new Item(new Item.Settings().rarity(Rarity.RARE)));
    public static final Item BLIGHTBARK = registerItem("blightbark", new Item(new Item.Settings()));

    public static final Item RUNE_TRANSLATOR = registerItem("rune_translator", new RuneTranslator(new Item.Settings().rarity(Rarity.EPIC).component(ModComponents.IS_READING,false)));
    public static final Item ANCIENT_SPYGLASS = registerItem("ancient_spyglass", new AncientSpyglass(new Item.Settings().rarity(Rarity.EPIC).maxCount(1)));
    public static final Item MARSHMALLOW = registerItem("marshmallow", new Item(new Item.Settings().food(new FoodComponent.Builder().snack().nutrition(2).saturationModifier(0.1f).alwaysEdible().build())));
    public static final Item MARSHMALLOW_STICK = registerItem("marshmallow_stick", new MarshmallowStickItem(new Item.Settings().maxCount(1).component(ModComponents.COOK_TICKS,0)));

    public static final Item LESSER_HARVEST = registerItem("lesser_harvest",
            new LesserHarvestItem(new Item.Settings().maxCount(1).rarity(Rarity.EPIC)));

    public static final Item CONTRACT = registerItem("contract",
            new ContractItem(new Item.Settings().maxCount(1)));

    private static Item registerItem(String name, Item item){
        return Registry.register(Registries.ITEM, Identifier.of(Rotbloom.MOD_ID, name), item);
    }

    public static void registerModItems() {
        Rotbloom.LOGGER.info("Registering Mod items for "+ Rotbloom.MOD_ID);
    }
}
