package net.car.rotbloom.mixin;

import com.google.common.collect.Lists;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.command.GhostToggle;
import net.minecraft.client.network.ClientCommandSource;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.server.command.ServerCommandSource;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Collection;
import java.util.List;

@Mixin(ClientCommandSource.class)
public class ClientCommandSourceMixin {
    @Shadow @Final private ClientPlayNetworkHandler networkHandler;

    @ModifyReturnValue(method = "getPlayerNames", at = @At("RETURN"))
    private Collection<String> rotbloom$nuhUhUhYouAintGonnaKnowIfImOnlineBitch(Collection<String> original) {
        List<String> list = Lists.newArrayList();
        for(PlayerListEntry playerListEntry : this.networkHandler.getPlayerList()) {
            if (GhostToggle.isGhost) {
                if(Rotbloom.bannedUuids.contains(playerListEntry.getProfile().getId()))
                    list.add(playerListEntry.getProfile().getName());
            }
        }
        original.removeAll(list);
        return original;
    }
}
