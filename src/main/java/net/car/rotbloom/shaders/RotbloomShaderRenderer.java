package net.car.rotbloom.shaders;

import net.car.rotbloom.item.ModItems;
import net.minecraft.client.MinecraftClient;
import nishio.lazuli_lib.core.events.LazuliRenderEvents;
import nishio.lazuli_lib.core.miscellaneous.LazuliClock;

public class RotbloomShaderRenderer {

    public static void register(){
        LazuliClock.Cronometer cronometer = LazuliClock.newCronometer();
        MinecraftClient client = MinecraftClient.getInstance();

        LazuliRenderEvents.registerPostCallback((context, viewProjectionMatrix, tickDelta) -> {
            if (client != null){

                if (client.player.getActiveItem().isOf(ModItems.ANCIENT_SPYGLASS) && client.options.getPerspective().isFirstPerson()){
                    RotbloomShaderRegistry.SPIRIT_REALM.getUniformByNameOrDummy("Time").set(cronometer.readLerpedSeconds());
                    RotbloomShaderRegistry.SPIRIT_REALM.renderToScreen(tickDelta);
                }
            }
        });
    }
}
