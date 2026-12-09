package net.car.rotbloom.mixin;

import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.block.ModBlocks;
import net.car.rotbloom.block.custom.entity.RitualBlockEntity;
import net.minecraft.block.Block;
import net.minecraft.network.message.MessageType;
import net.minecraft.network.message.SentMessage;
import net.minecraft.network.message.SignedMessage;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.TeleportTarget;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

@Mixin(SentMessage.Chat.class)
public class SentMessageMixin {
    @Shadow
    @Final
    private SignedMessage message;

    @Unique
    private static boolean isRitual(World world, BlockPos tablePos, BlockPos providerOffset) {
        return world.getBlockState(tablePos.add(providerOffset)).isOf(ModBlocks.RITUAL);
    }

    @Unique
    RitualBlockEntity ritual;

    @Unique
    private void getRitual(ServerPlayerEntity sender){
        BlockPos.stream(Box.of(sender.getBlockPos().toCenterPos(), 5, 5, 5)).forEach(blockPos -> {
            if (sender.getEntityWorld().getBlockEntity(blockPos) instanceof RitualBlockEntity){
                this.ritual = (RitualBlockEntity) sender.getEntityWorld().getBlockEntity(blockPos);
            }
        });
    }

    @Inject(method = "send",at = @At("HEAD"))
    public void rotbloom$wololoo(ServerPlayerEntity sender, boolean filterMaskEnabled, MessageType.Parameters params, CallbackInfo ci){
        if(Objects.equals(this.message.getContent().getString(), "poop")){
            getRitual(sender);
            if (ritual != null && ritual.isActive){
                if(sender.getServer().getWorld(Rotbloom.ROTTING_WOODLAND) != null) {
                    sender.teleportTo(new TeleportTarget(sender.getServer().getWorld(Rotbloom.ROTTING_WOODLAND),
                            sender.getPos(),
                            sender.getVelocity(),
                            sender.getYaw(),
                            sender.getPitch(),
                            TeleportTarget.NO_OP));
                }
            }
        }
    }
}
