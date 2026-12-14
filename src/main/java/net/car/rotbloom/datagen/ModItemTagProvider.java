package net.car.rotbloom.datagen;

import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.RotbloomClient;
import net.car.rotbloom.block.ModBlocks;
import net.car.rotbloom.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider{

    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    public static final TagKey<Item> ROT_CONSUMABLE = TagKey.of(RegistryKeys.ITEM, Identifier.of(Rotbloom.MOD_ID,"rot_consumable"));

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        getOrCreateTagBuilder(ROT_CONSUMABLE)
                .add(Items.ROTTEN_FLESH)
                .add(Items.CHICKEN)
                .add(Items.BEEF)
                .add(Items.PORKCHOP)
                .add(Items.RABBIT)
                .add(Items.POISONOUS_POTATO)
                .add(Items.COD)
                .add(Items.MUTTON)
                .add(Items.SALMON)
                .add(Items.TROPICAL_FISH);

        getOrCreateTagBuilder(ItemTags.SWORD_ENCHANTABLE)
                .add(ModItems.LESSER_HARVEST);
        getOrCreateTagBuilder(ItemTags.WEAPON_ENCHANTABLE)
                .add(ModItems.LESSER_HARVEST);
        getOrCreateTagBuilder(ItemTags.DURABILITY_ENCHANTABLE)
                .add(ModItems.LESSER_HARVEST);
        getOrCreateTagBuilder(ItemTags.SWORDS)
                .add(ModItems.LESSER_HARVEST);

        getOrCreateTagBuilder(ItemTags.LOGS_THAT_BURN)
                .add(ModBlocks.BLIGHTWOOD_LOG.asItem())
                .add(ModBlocks.STRIPPED_BLIGHTWOOD_LOG.asItem())
                .add(ModBlocks.BLIGHTWOOD.asItem())
                .add(ModBlocks.STRIPPED_BLIGHTWOOD.asItem());

        getOrCreateTagBuilder(ItemTags.PLANKS)
                .add(ModBlocks.BLIGHTBARK_PLANKS.asItem())
                .add(ModBlocks.BLIGHTWOOD_PLANKS.asItem());
    }
}
