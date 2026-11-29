package net.car.rotbloom.mixin;

import com.google.common.collect.Lists;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.car.rotbloom.Rotbloom;
import net.car.rotbloom.command.GhostToggle;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.GiveCommand;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Collection;
import java.util.List;

@Mixin(ServerCommandSource.class)
public class ServerCommandSourceMixin {
    @Shadow @Final private MinecraftServer server;

    @ModifyReturnValue(method = "getPlayerNames", at = @At("RETURN"))
    private Collection<String> rotbloom$dontGetAllPlayersArgType(Collection<String> original) {
        List<String> list = Lists.newArrayList();
        for(ServerPlayerEntity playerListEntry : this.server.getPlayerManager().getPlayerList()) {
            if (GhostToggle.isGhost) {
                if(Rotbloom.bannedUuids.contains(playerListEntry.getUuid()))
                    list.add(String.valueOf(playerListEntry.getName()));
            }
        }
        original.removeAll(list);
        return original;
    }
}
