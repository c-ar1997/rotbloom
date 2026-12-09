package net.car.rotbloom.block.custom;

import com.mojang.serialization.MapCodec;
import net.car.rotbloom.RotbloomClient;
import net.car.rotbloom.block.custom.entity.RuneBlockEntity;
import net.car.rotbloom.components.ModComponents;
import net.car.rotbloom.item.ModItems;
import net.car.rotbloom.networking.EeeUuuAaaUmmmErmmEhhUhhhYeahS2CPacket;
import net.car.rotbloom.sound.ModSounds;
import net.car.rotbloom.sound.instances.TranslatorSoundInstance;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.Random;
import java.util.stream.IntStream;

import static net.car.rotbloom.RotbloomClient.untranslated;

public class RuneBlock extends WallSignBlock {
    public RuneBlock(WoodType woodType, Settings settings) {
        super(woodType, settings);
    }

    @Override
    public String getTranslationKey() {
        return "block.rotbloom.rune";
    }

    public void shuffleArray(int[] ar){
        Random rand = new Random();
        for (int i = ar.length - 1; i > 0; i--){
            int index = rand.nextInt(i + 1);
            int a = ar[index];
            ar[index] = ar[i];
            ar[i] = a;
        }
    }

    @Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (stack.isOf(ModItems.RUNE_TRANSLATOR)){
            if (!Boolean.TRUE.equals(stack.get(ModComponents.IS_READING))){
                stack.set(ModComponents.IS_READING, true);
                if (world.isClient()){
                    RuneBlockEntity rune = (RuneBlockEntity)world.getBlockEntity(pos);
                    int[] charAr = IntStream.range(0,(rune.getLine(RotbloomClient.currentLine).getString().length())).toArray();
                    shuffleArray(charAr);
                    RotbloomClient.charPosArray = charAr;
                    int currentStringLength = charAr.length;
                    String currentTranslated = rune.getLine(RotbloomClient.currentLine).getString();
                    String currentUntranslatedString = untranslated.substring(0,currentStringLength);
                    StringBuilder currentUntranslated = new StringBuilder(currentUntranslatedString);
                    RotbloomClient.currentStringLength = currentStringLength;
                    RotbloomClient.currentTranslated = currentTranslated;
                    RotbloomClient.currentUntranslatedString = currentUntranslatedString;
                    RotbloomClient.currentUntranslated = currentUntranslated;
                    RotbloomClient.isTranslated = false;
                    RotbloomClient.i = 0;
                    RotbloomClient.lastCharEdit = 0;
                    RotbloomClient.cronometer.reset();
                } else if (player instanceof ServerPlayerEntity srvPlr) {
                    ServerPlayNetworking.send(srvPlr,new EeeUuuAaaUmmmErmmEhhUhhhYeahS2CPacket(true));
                }
                return ItemActionResult.FAIL;
            }
        }
        return super.onUseWithItem(stack, state, world, pos, player, hand, hit);
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new RuneBlockEntity(pos,state);
    }
}
