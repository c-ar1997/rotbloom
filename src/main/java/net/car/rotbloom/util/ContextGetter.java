package net.car.rotbloom.util;

import nishio.lazuli_lib.core.events.LazuliRenderEvents;
import nishio.lazuli_lib.core.world_rendering.LazuliRenderContext;

public class ContextGetter {
    public static LazuliRenderContext ctx = null;
    public static void register(){
        LazuliRenderEvents.registerRenderCallback(context -> {
            ctx = context;
        });
    }
}
