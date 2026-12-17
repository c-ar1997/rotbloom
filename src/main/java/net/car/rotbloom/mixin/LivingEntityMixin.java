package net.car.rotbloom.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import io.github.apace100.apoli.component.PowerHolderComponent;
import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.item.custom.MarshmallowStickItem;
import net.car.rotbloom.traits.types.CursedByRotPowerType;
import net.car.rotbloom.traits.types.EbbAndFlowPowerType;
import net.car.rotbloom.traits.types.EnragedPowerType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.explosion.ExplosionBehavior;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity {
    @Shadow public abstract void readCustomDataFromNbt(NbtCompound nbt);

    @Shadow
    public abstract ItemStack getStackInHand(Hand hand);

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

    @Inject(method = "damage", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;isDead()Z", ordinal = 1))
    public void rotbloom$myMainGoalIsToBlowUpAndActLikeIDontKnowNobodyHaHaHa(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir){
        if ((LivingEntity) (Object) this instanceof ServerPlayerEntity plr){
            if (PowerHolderComponent.hasPowerType(plr, EnragedPowerType.class) && !plr.getWorld().isClient()){
                plr.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED,100,0),plr);
                if(plr.isDead()){
                    plr.getWorld().createExplosion(plr,source,null,plr.getPos(),5.0F,false, World.ExplosionSourceType.NONE);
                }
            }

        }
    }

    @Inject(method = "swingHand(Lnet/minecraft/util/Hand;Z)V", at = @At("HEAD"), cancellable = true)
    private void rotbloom$doNOTMoveBro(Hand hand, boolean fromServerPlayer, CallbackInfo ci){
        ItemStack stack = this.getStackInHand(hand);
        if (stack.getItem() instanceof MarshmallowStickItem) {
            if (!(((LivingEntity) Object.class.cast(this)).getUuid().equals(MinecraftClient.getInstance().player.getUuid()) && MinecraftClient.getInstance().options.getPerspective().isFirstPerson())) {
                ci.cancel();
            }
        }
    }


    // thank you pookie crab for letting me plagiarize ALLLLLLLLLLLLL ur code
}
