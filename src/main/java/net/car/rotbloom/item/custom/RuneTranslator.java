package net.car.rotbloom.item.custom;

import net.car.rotbloom.RotbloomClient;
import net.car.rotbloom.block.ModBlocks;
import net.car.rotbloom.block.custom.RuneBlock;
import net.car.rotbloom.block.custom.entity.ModBlockEntities;
import net.car.rotbloom.block.custom.entity.RuneBlockEntity;
import net.car.rotbloom.components.ModComponents;
import net.car.rotbloom.sound.ModSounds;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.SoundInstanceListener;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import org.lwjgl.glfw.GLFW;

import java.util.Arrays;

public class RuneTranslator extends Item {
    public RuneTranslator(Settings settings) {
        super(settings);
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        super.inventoryTick(stack, world, entity, slot, selected);

        if (entity instanceof PlayerEntity plr){
            if (!stack.get(ModComponents.IS_READING)) return;
            HitResult ray = plr.raycast(5.0D,0.0F,false);

            if (ray != null && ray.getType() == HitResult.Type.BLOCK){
                BlockPos blockPos = ((BlockHitResult) ray).getBlockPos();
                BlockState blockState = world.getBlockState(blockPos);

                if (blockState.isOf(ModBlocks.RUNE) && world.getBlockEntity(blockPos) instanceof RuneBlockEntity runeBlockEntity){
                    if (world.isClient()){
                        if (RotbloomClient.scrollLeft.wasPressed()){
                            runeBlockEntity.setLine(runeBlockEntity.getLine() - 1);
                            runeBlockEntity.markDirty();
                            world.playSound(plr,plr.getBlockPos(), ModSounds.TRANSLATOR_SCROLL, SoundCategory.PLAYERS,1f, 1f);
                        }
                        if (RotbloomClient.scrollRight.wasPressed()){
                            runeBlockEntity.setLine(runeBlockEntity.getLine() + 1);
                            runeBlockEntity.markDirty();
                            world.playSound(plr,plr.getBlockPos(), ModSounds.TRANSLATOR_SCROLL, SoundCategory.PLAYERS,1f, 1f);
                        }
                    }
                } else {
                    stack.set(ModComponents.IS_READING,false);
                }
            }
        }
    }
}
