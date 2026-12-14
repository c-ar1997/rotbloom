package net.car.rotbloom.mixin;

import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.RotbloomClient;
import net.car.rotbloom.block.ModBlocks;
import net.car.rotbloom.block.custom.entity.RitualBlockEntity;
import net.car.rotbloom.components.LastPosComponent;
import net.car.rotbloom.components.ModCCA;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.DimensionEffects;
import net.minecraft.network.message.MessageType;
import net.minecraft.network.message.SentMessage;
import net.minecraft.network.message.SignedMessage;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;
import net.minecraft.world.TeleportTarget;
import net.minecraft.world.World;
import org.ladysnake.cca.api.v3.component.ComponentKey;
import org.ladysnake.cca.api.v3.component.ComponentRegistry;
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
        if (sender instanceof ServerPlayerEntity){
            if(Objects.equals(this.message.getContent().getString(), "poop")){
                getRitual(sender);
                if (ritual != null && ritual.isActive){
                    if(sender.getServer().getWorld(Rotbloom.ROTTING_WOODLAND) != null) {
                        ServerWorld world = sender.getServer().getWorld(Rotbloom.ROTTING_WOODLAND);
                        world.getBlockState(new BlockPos(sender.getBlockX(),
                                world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                                        sender.getBlockPos().getX(),
                                        sender.getBlockPos().getZ()),sender.getBlockZ()));
                        ModCCA.LAST_POS_KEY.maybeGet(sender).get().setPos(sender.getBlockPos());
                        sender.teleportTo(new TeleportTarget(world,
                                new Vec3d(sender.getX(),
                                        world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                                                sender.getBlockPos().getX(),
                                                sender.getBlockPos().getZ()),sender.getZ()),
                                sender.getVelocity(),
                                sender.getYaw(),
                                sender.getPitch(),
                                TeleportTarget.NO_OP));
                    }
                }
            } else if (Objects.equals(this.message.getContent().getString(), "sigma")) {
                if (sender.getWorld().getRegistryKey() == Rotbloom.ROTTING_WOODLAND){
                    if (sender.getServer().getWorld(World.OVERWORLD) != null) {
                        sender.teleportTo(new TeleportTarget(sender.getServer().getWorld(World.OVERWORLD),
                                ModCCA.LAST_POS_KEY.maybeGet(sender).get().getPos().toCenterPos(),
                                sender.getVelocity(),
                                sender.getYaw(),
                                sender.getPitch(),
                                TeleportTarget.NO_OP));
                    }
                }
            }
        }
    }
}
