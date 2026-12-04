package net.car.rotbloom.block.custom;

import com.mojang.serialization.MapCodec;
import net.car.rotbloom.RotbloomClient;
import net.car.rotbloom.block.custom.entity.RuneBlockEntity;
import net.car.rotbloom.components.ModComponents;
import net.car.rotbloom.item.ModItems;
import net.car.rotbloom.sound.ModSounds;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.stream.IntStream;

public class RuneBlock extends WallSignBlock {
    public RuneBlock(WoodType woodType, Settings settings) {
        super(woodType, settings);
    }

    @Override
    public String getTranslationKey() {
        return "poopoo penis";
    }

    @Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (stack.isOf(ModItems.RUNE_TRANSLATOR)){
            stack.set(ModComponents.IS_READING, true);
            if (world.isClient()){
                world.playSound(player,player.getBlockPos(), ModSounds.TRANSLATOR_READ, SoundCategory.PLAYERS,1f, 1f);
                RuneBlockEntity rune = (RuneBlockEntity)world.getBlockEntity(pos);
                RotbloomClient.charPosArray = IntStream.range(0,(rune.getFrontText().getMessage(rune.getLine(),false).getString().length())).toArray();
            }
             return ItemActionResult.SUCCESS;
        }
        return super.onUseWithItem(stack, state, world, pos, player, hand, hit);
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new RuneBlockEntity(pos,state);
    }
}
