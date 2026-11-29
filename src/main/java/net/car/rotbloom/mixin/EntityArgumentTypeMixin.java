package net.car.rotbloom.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.command.GhostToggle;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Collection;

@Mixin(EntityArgumentType.class)
public class EntityArgumentTypeMixin {
    @ModifyReturnValue(method = "getPlayers", at = @At("RETURN"))
    private static Collection<ServerPlayerEntity> rotbloom$nuhUhUhYouAintGonnaKnowIfImOnlineBitch(Collection<ServerPlayerEntity> original) {
        if (GhostToggle.isGhost) { original.removeIf((serverPlayerEntity -> Rotbloom.bannedUuids.contains(serverPlayerEntity.getUuid()))); }
        return original;
    }
}
