package net.car.rotbloom.shaders;

import net.car.rotbloom.Rotbloom;
import net.minecraft.util.Identifier;
import nishio.lazuli_lib.core.registry.LazuliShaderRegistry;
import nishio.lazuli_lib.core.shaders.LazuliFramebufferShader;
import nishio.lazuli_lib.core.shaders.LazuliUniform;
import nishio.lazuli_lib.core.tools.LazuliShaderDevTools;

public class RotbloomShaderRegistry {
    public static LazuliFramebufferShader SPIRIT_REALM;

    public static void register(){
        LazuliShaderDevTools.enableGlCompilerErrorMessages();

        SPIRIT_REALM = new LazuliFramebufferShader(
                Identifier.of(Rotbloom.MOD_ID,"spirit_realm2")
        ).addDefaultUniforms().addUniform(new LazuliUniform<>("Time",0f)).register();

        LazuliShaderRegistry.close();
    }
}
