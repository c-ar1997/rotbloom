package net.car.rotbloom.mixin.powers;

import io.github.apace100.apoli.component.PowerHolderComponent;
import net.car.rotbloom.components.ModComponents;
import net.car.rotbloom.traits.types.FarmerPowerType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.CraftingRecipe;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.screen.CraftingScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(CraftingScreenHandler.class)
public class CraftingScreenHandlerMixin {

    @Inject(method = "updateResult", at = @At(value = "INVOKE", target = "Lnet/minecraft/inventory/CraftingResultInventory;setStack(ILnet/minecraft/item/ItemStack;)V"),locals = LocalCapture.CAPTURE_FAILHARD)
    private static void rotbloom$injectStraightLardIntoWhateverIMake(ScreenHandler handler, World world, PlayerEntity player, RecipeInputInventory craftingInventory, CraftingResultInventory resultInventory, RecipeEntry<CraftingRecipe> recipe, CallbackInfo ci, CraftingRecipeInput craftingRecipeInput, ServerPlayerEntity serverPlayerEntity, ItemStack itemStack){
        if (isFood(itemStack) && PowerHolderComponent.hasPowerType(player, FarmerPowerType.class)){
            FoodComponent food = itemStack.getItem().getComponents().get(DataComponentTypes.FOOD);
            int foodBonus = (int) Math.ceil(((float)food.nutrition()) / 3F);
            if (foodBonus < 1){
                foodBonus = 1;
            }
            itemStack.set(ModComponents.FOOD_BONUS,foodBonus);
            System.out.println("RAAAH I RAAANNN BRAAGHAGHAHAAAAAAA kms (crafting edition)");
        }
    }

    private static boolean isFood(ItemStack itemStack){
        return itemStack.getComponents().contains(DataComponentTypes.FOOD);
    }
}
