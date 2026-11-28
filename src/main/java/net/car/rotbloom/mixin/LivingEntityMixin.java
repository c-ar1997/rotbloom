package net.car.rotbloom.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.command.GhostToggle;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.UUID;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity {
    @Shadow public abstract void readCustomDataFromNbt(NbtCompound nbt);

    public LivingEntityMixin(EntityType<?> entityType, World world) {
        super(entityType, world);
    }


    @WrapWithCondition(method = "tickStatusEffects", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;addParticle(Lnet/minecraft/particle/ParticleEffect;DDDDDD)V"))
    private boolean rotbloom$potionsArentRealIfYouBelieveEnough(World world, ParticleEffect particleEffect, double a, double b, double c, double d, double e, double f) {
        return !((LivingEntity) (Object) this instanceof PlayerEntity player && Rotbloom.bannedUuids.contains(player.getUuid()) && Rotbloom.isGhost);
    }
    @Inject(method = "canTarget(Lnet/minecraft/entity/LivingEntity;)Z", at = @At("HEAD"), cancellable = true)
    private void rotbloom$canTarget(LivingEntity entity, CallbackInfoReturnable<Boolean> cir) {
        if(entity instanceof PlayerEntity player &&  Rotbloom.bannedUuids.contains(player.getUuid()) && Rotbloom.isGhost){
            cir.setReturnValue(false);
        }
    }

    @WrapWithCondition(method = "pushAwayFrom", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;pushAwayFrom(Lnet/minecraft/entity/Entity;)V"))
    protected boolean rotbloom$hashtagskinnyqueen(Entity instance, Entity entity){
        if((instance instanceof PlayerEntity || entity instanceof PlayerEntity) && !(Rotbloom.bannedUuids.contains(entity.getUuid()) || Rotbloom.bannedUuids.contains(instance.getUuid()))){
            return !Rotbloom.isGhost;
        }
        return true;
    }

    // thank you pookie crab for letting me plagiarize ALLLLLLLLLLLLL ur code
}
