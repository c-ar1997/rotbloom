package net.car.rotbloom;

import net.car.rotbloom.block.ModBlocks;
import net.car.rotbloom.block.custom.entity.ModBlockEntities;
import net.car.rotbloom.block.custom.entity.RuneBlockEntity;
import net.car.rotbloom.block.custom.entity.renderer.ShaderTestRenderer;
import net.car.rotbloom.components.ModComponents;
import net.car.rotbloom.entity.ModEntities;
import net.car.rotbloom.entity.client.ModModelLayers;
import net.car.rotbloom.entity.client.chain.ChainsModel;
import net.car.rotbloom.entity.client.chain.ChainsRenderer;
import net.car.rotbloom.entity.client.rotling.RotlingModel;
import net.car.rotbloom.entity.client.rotling.RotlingRenderer;
import net.car.rotbloom.entity.custom.ChainsEntity;
import net.car.rotbloom.item.ModItems;
import net.car.rotbloom.networking.EeeUuuAaaUmmmErmmEhhUhhhYeahS2CPacket;
import net.car.rotbloom.networking.IAmReallyNotExcitedToGetBackIntoThisS2CPacket;
import net.car.rotbloom.networking.PwettyPweaseMakeMeALilGhostC2SPacket;
import net.car.rotbloom.shaders.RotbloomShaderRegistry;
import net.car.rotbloom.shaders.RotbloomShaderRenderer;
import net.car.rotbloom.sound.ModSounds;
import net.car.rotbloom.sound.instances.TranslatorSoundInstance;
import net.car.rotbloom.util.ContextGetter;
import net.car.rotbloom.util.ModModelPredicates;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;
import net.minecraft.client.util.InputUtil;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import nishio.lazuli_lib.core.miscellaneous.LazuliClock;
import org.lwjgl.glfw.GLFW;

import javax.swing.text.JTextComponent;
import java.time.chrono.MinguoEra;
import java.util.stream.IntStream;

public class RotbloomClient implements ClientModInitializer {
    public static boolean isghost = false;
    public static boolean isTranslated = false;
    public static int i = 0;
    public static int[] charPosArray;
    public static int currentStringLength;
    public static int currentLine = 0;
    public static String currentTranslated;
    public static String currentUntranslatedString;
    public static StringBuilder currentUntranslated;
    public static LazuliClock.Cronometer cronometer = LazuliClock.newCronometer();
    public static long lastCharEdit = 0L;

    public static String untranslated = "ꖎ∷ᒷᒲ╎!¡ᓭ⚍ᒲ↸ꖎ∷ᓭ╎ℸᔑᒲᒷℸ ̣ᓵリᓭᒷᓵℸ ̣ᒷℸ⚍∷ᔑ↸╎!¡╎ᓭᓵ╎リ⊣ᒷꖎ╎ℸ̣ᓭᒷ↸↸ᒷ╎⚍ᓭᒲ↸ℸ̣ᒷᒲ!¡∷╎リᓵ╎↸╎↸⚍リℸ̣⚍ℸ̣ꖎᔑʖ∷ᒷᒷℸꖎ∷ᒷᒲ╎!¡ᓭ⚍ᒲ↸ꖎ∷ᓭ╎ℸ ̣ᔑᒲᒷℸ̣ᓵリᓭᒷᓵℸ ̣ᒷℸ ̣⚍∷ᔑ↸╎!¡╎ᓭᓵ╎リ⊣ᒷꖎ╎ℸ ̣ᓭᒷ↸↸ᒷ╎⚍ᓭᒲ↸ℸ ̣ᒷᒲ!¡∷╎リᓵ╎↸╎↸⚍リℸ ̣⚍ℸ ̣ꖎᔑʖ∷ᒷᒷℸ";

    public void translateSign(DrawContext drawContext, TextRenderer textRenderer, MinecraftClient client){
        if (currentUntranslatedString != null && currentTranslated != null && currentUntranslated != null && charPosArray != null){
            long time = System.currentTimeMillis();
            if (!isTranslated && (time - lastCharEdit) >= 50L){
                lastCharEdit = time;
                if (i < currentStringLength - 1){
                    currentUntranslated.setCharAt(charPosArray[i], currentTranslated.charAt(charPosArray[i]));
                    i++;
                } else {
                    isTranslated = true;
                }
            }

            drawContext.drawTooltip(textRenderer, Text.of("("+(currentLine + 1)+"/4) " + currentUntranslated.toString()),
                    client.getWindow().getScaledWidth() / 2 - (textRenderer.getWidth(Text.of("("+(currentLine + 1)+"/4) " + currentUntranslated.toString())) / 2) - (client.getWindow().getScaledWidth() / 90),
                    client.getWindow().getScaledHeight() / 2 + (client.getWindow().getScaledWidth() / 190));
        }
    }

    @Override
    public void onInitializeClient() {
        cronometer.start();
        KeyBinding scrollLeft = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.rotbloom.scroll_left", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_LEFT, "key.category.rotbloom"));
        KeyBinding scrollRight = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.rotbloom.scroll_right", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT, "key.category.rotbloom"));
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.ROTLING, RotlingModel::getTexturedModelData);
        EntityRendererRegistry.register(ModEntities.ROTLING, RotlingRenderer::new);
        BlockEntityRendererFactories.register(ModBlockEntities.SHADER_TEST_ENTITY, ShaderTestRenderer::new);
        ModModelPredicates.registerModelPredicateProviders();

        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.CHAINS, ChainsModel::getTexturedModelData);
        EntityRendererRegistry.register(ModEntities.CHAINS, ChainsRenderer::new);
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.ROTTED_GRASS, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.TALL_ROTTED_GRASS, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.BLIGHTWOOD_DOOR, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.BLIGHTWOOD_TRAPDOOR, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.BLIGHTBARK_DOOR, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.BLIGHTBARK_TRAPDOOR, RenderLayer.getCutout());

        RotbloomShaderRegistry.register();
        RotbloomShaderRenderer.register();
        ContextGetter.register();

        ClientPlayNetworking.registerGlobalReceiver(IAmReallyNotExcitedToGetBackIntoThisS2CPacket.ID,(payload, context) -> {
            isghost = payload.ghost();
        });

        ClientPlayNetworking.registerGlobalReceiver(EeeUuuAaaUmmmErmmEhhUhhhYeahS2CPacket.ID, (payload, context) -> {
            TranslatorSoundInstance instance = new TranslatorSoundInstance(ModSounds.TRANSLATOR_READ, SoundCategory.PLAYERS, net.minecraft.util.math.random.Random.create());
            MinecraftClient.getInstance().getSoundManager().play(instance);
        });

        KeyBinding ghostKeybind = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.rotbloom.ghost", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_BACKSLASH, "key.category.rotbloom"));
        ClientTickEvents.END_CLIENT_TICK.register(minecraftClient -> {
            if (ghostKeybind.wasPressed()){
                ClientPlayNetworking.send(new PwettyPweaseMakeMeALilGhostC2SPacket(!RotbloomClient.isghost));
            }
        });



        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            TextRenderer textRenderer = client.textRenderer;

            HitResult ray = client.crosshairTarget;
            if (client.player.getMainHandStack().isOf(ModItems.RUNE_TRANSLATOR)){
                if (ray != null && ray.getType() == HitResult.Type.BLOCK
                        && client.world.getBlockEntity(((BlockHitResult)ray).getBlockPos())
                        instanceof RuneBlockEntity runeBlockEntity){
                    if (Boolean.TRUE.equals(client.player.getMainHandStack().get(ModComponents.IS_READING))) {
                        if (isTranslated){
                            drawContext.drawTooltip(textRenderer, Text.of("("+(currentLine + 1)+"/4) " + runeBlockEntity.getLine(currentLine).getString()),
                                    client.getWindow().getScaledWidth() / 2 - (textRenderer.getWidth(Text.of("("+(currentLine + 1)+"/4) " + runeBlockEntity.getLine(currentLine).getString())) / 2) - (client.getWindow().getScaledWidth() / 90),
                                    client.getWindow().getScaledHeight() / 2 + (client.getWindow().getScaledWidth() / 190));
                            currentTranslated = null;
                            currentUntranslated = null;
                            currentUntranslatedString = null;
                            currentStringLength = 0;
                        } else {
                            translateSign(drawContext,textRenderer,client);
                        }
                    } else {
                        if (currentUntranslated == null){
                            drawContext.drawTooltip(textRenderer, Text.of("("+(currentLine + 1)+"/4) " + untranslated.substring(0,runeBlockEntity.getLine(currentLine).getString().length())),
                                    client.getWindow().getScaledWidth() / 2 - (textRenderer.getWidth(Text.of("("+(currentLine + 1)+"/4) " + untranslated.substring(0,runeBlockEntity.getLine(currentLine).getString().length()))) / 2) - (client.getWindow().getScaledWidth() / 90),
                                    client.getWindow().getScaledHeight() / 2 + (client.getWindow().getScaledWidth() / 190));
                        }
                        isTranslated = false;
                        i = 0;
                        cronometer.reset();
                    }
                    if(scrollLeft.wasPressed()){
                        if (currentLine != 0){
                            currentLine--;
                            client.player.playSound(ModSounds.TRANSLATOR_SCROLL,1f,1f);
                        }
                    }
                    if (scrollRight.wasPressed()){
                        if (currentLine != 3){
                            currentLine++;
                            client.player.playSound(ModSounds.TRANSLATOR_SCROLL,1f,1f);
                        }
                    }
                } else {
                    currentTranslated = null;
                    currentUntranslated = null;
                    currentUntranslatedString = null;
                    currentLine = 0;
                    currentStringLength = 0;
                }
            }
        });
    }
}
