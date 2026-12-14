package net.car.rotbloom.block.custom.entity.renderer;

import com.mojang.blaze3d.systems.RenderSystem;
import net.car.rotbloom.block.custom.entity.ShaderTestEntity;
import net.car.rotbloom.shaders.RotbloomShaderRegistry;
import net.car.rotbloom.util.ContextGetter;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import nishio.lazuli_lib.core.miscellaneous.LazuliClock;
import nishio.lazuli_lib.core.world_rendering.*;
import org.joml.Quaternionf;

public class ShaderTestRenderer implements BlockEntityRenderer<ShaderTestEntity> {
    LazuliClock.Cronometer cronometer = LazuliClock.newCronometer();

    public ShaderTestRenderer(BlockEntityRendererFactory.Context context) {
    }

    @Override
    public void render(ShaderTestEntity entity, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay) {
        LazuliRenderContext ctx = ContextGetter.ctx;
        LazuliBufferBuilder BB = ctx.getLazuliBB(VertexFormat.DrawMode.QUADS);

        LapisRenderer.setShader(RotbloomShaderRegistry.TEST_SHADER);
        LapisRenderer.enableDepthTest();
        RenderSystem.disableBlend();
        RenderSystem.disableCull();
        RotbloomShaderRegistry.TEST_SHADER.setUniform("Time", cronometer.readLerpedSeconds());
        RotbloomShaderRegistry.TEST_SHADER.setUniform("InSizeX",
                MinecraftClient.getInstance().getWindow().getFramebufferWidth());
        RotbloomShaderRegistry.TEST_SHADER.setUniform("InSizeY",
                MinecraftClient.getInstance().getWindow().getFramebufferHeight());
        BB.setRenderSpace(new Transform3D(entity.getPos().toCenterPos(),new Quaternionf()));

        for (int i = 0; i < 2; i++){
            LazuliVertex v1 = new LazuliVertex()
                    .pos(new Vec3d(-0.5,i - 0.5,-0.5))
                    .color(0f,0f,0f,1f)
                    .uv(0,0);
            LazuliVertex v2 = new LazuliVertex()
                    .pos(new Vec3d(0.5,i - 0.5,-0.5))
                    .color(0f,0f,0f,1f)
                    .uv(1,0);
            LazuliVertex v3 = new LazuliVertex()
                    .pos(new Vec3d(0.5,i - 0.5,0.5))
                    .color(0f,0f,0f,1f)
                    .uv(1,1);
            LazuliVertex v4 = new LazuliVertex()
                    .pos(new Vec3d(-0.5,i - 0.5,0.5))
                    .color(0f,0f,0f,1f)
                    .uv(0,1);
            BB.addVertex(v1).addVertex(v2).addVertex(v3).addVertex(v4);
        }
        for (int i = 0; i < 2; i++){
            LazuliVertex v1 = new LazuliVertex()
                    .pos(new Vec3d(-0.5,-0.5,i - 0.5))
                    .color(0f,0f,0f,1f)
                    .uv(0,0);
            LazuliVertex v2 = new LazuliVertex()
                    .pos(new Vec3d(0.5,-0.5,i - 0.5))
                    .color(0f,0f,0f,1f)
                    .uv(1,0);
            LazuliVertex v3 = new LazuliVertex()
                    .pos(new Vec3d(0.5,0.5,i - 0.5))
                    .color(0f,0f,0f,1f)
                    .uv(1,1);
            LazuliVertex v4 = new LazuliVertex()
                    .pos(new Vec3d(-0.5,0.5,i - 0.5))
                    .color(0f,0f,0f,1f)
                    .uv(0,1);
            BB.addVertex(v1).addVertex(v2).addVertex(v3).addVertex(v4);
        }
        for (int i = 0; i < 2; i++){
            LazuliVertex v1 = new LazuliVertex()
                    .pos(new Vec3d(i - 0.5,-0.5,-0.5))
                    .color(0f,0f,0f,1f)
                    .uv(0,0);
            LazuliVertex v2 = new LazuliVertex()
                    .pos(new Vec3d(i - 0.5,-0.5,0.5))
                    .color(0f,0f,0f,1f)
                    .uv(1,0);
            LazuliVertex v3 = new LazuliVertex()
                    .pos(new Vec3d(i - 0.5,0.5,0.5))
                    .color(0f,0f,0f,1f)
                    .uv(1,1);
            LazuliVertex v4 = new LazuliVertex()
                    .pos(new Vec3d(i - 0.5,0.5,-0.5))
                    .color(0f,0f,0f,1f)
                    .uv(0,1);
            BB.addVertex(v1).addVertex(v2).addVertex(v3).addVertex(v4);
        }

        BB.draw();
    }
}
