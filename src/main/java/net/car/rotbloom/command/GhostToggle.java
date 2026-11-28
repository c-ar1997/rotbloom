package net.car.rotbloom.command;

import net.car.rotbloom.Rotbloom;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.Text;

public class GhostToggle {
    public static boolean isGhost = true;

    public static void GhostToggle() {
        CommandRegistrationCallback.EVENT.register((commandDispatcher, commandRegistryAccess, registrationEnvironment) -> {
            commandDispatcher.register(CommandManager.literal("ghost").executes(commandContext -> {
                if (Rotbloom.bannedUuids.contains(commandContext.getSource().getPlayer().getUuid())) {

                }
                return 0;
            }));
        });
    }
}
