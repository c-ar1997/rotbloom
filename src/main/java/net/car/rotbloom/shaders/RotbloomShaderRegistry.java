package net.car.rotbloom.shaders;

import net.car.rotbloom.Rotbloom;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec2f;
import nishio.lazuli_lib.core.registry.LazuliShaderRegistry;
import nishio.lazuli_lib.core.shaders.LazuliFramebufferShader;
import nishio.lazuli_lib.core.shaders.LazuliShader;
import nishio.lazuli_lib.core.shaders.LazuliUniform;
import nishio.lazuli_lib.core.tools.LazuliShaderDevTools;

public class RotbloomShaderRegistry {
    public static LazuliFramebufferShader SPIRIT_REALM;
    public static LazuliShader TEST_SHADER;

    public static void register(){
        LazuliShaderDevTools.enableGlCompilerErrorMessages();

        SPIRIT_REALM = new LazuliFramebufferShader(
                Identifier.of(Rotbloom.MOD_ID,"spirit_realm2")
        ).addDefaultUniforms().addUniform(new LazuliUniform<>("Time",0f)).register();

        TEST_SHADER = new LazuliShader(
                Identifier.of(Rotbloom.MOD_ID,"test_shader"),
                Identifier.of(Rotbloom.MOD_ID,"test_shader")
        ).addDefaultUniforms()
                .addUniform(new LazuliUniform<>("Time",0f))
                .addUniform(new LazuliUniform<>("InSizeX",0))
                .addUniform(new LazuliUniform<>("InSizeY",0))
                .register();

        LazuliShaderRegistry.close();
    }
}
