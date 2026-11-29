package net.car.rotbloom.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.car.rotbloom.Rotbloom;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.UUID;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @Shadow
    protected UUID uuid;

    @ModifyReturnValue(method = "shouldSpawnSprintingParticles", at =@At("RETURN"))
    public boolean rotbloom$imSoBigAndRoundAndYouWontKnow(boolean original) {
        if((Entity) (Object) this instanceof PlayerEntity player) {
            if ((Rotbloom.bannedUuids.contains(uuid) && Rotbloom.isGhost == true)) {
                return false;
            }
        }
        return original;
    }

    @Inject(method = "playStepSound", at = @At("HEAD"), cancellable = true)
    protected void rotbloom$hushLittleBabyDontYouCryEverythingIsGonnaBeAlright(BlockPos pos, BlockState state, CallbackInfo ci){
        if ((Entity) (Object) this instanceof PlayerEntity player && Rotbloom.bannedUuids.contains(uuid) && Rotbloom.isGhost == true) {
            ci.cancel();
        }
    }

}
