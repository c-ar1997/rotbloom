package net.car.rotbloom;

import net.car.rotbloom.entity.ModEntities;
import net.car.rotbloom.entity.client.ModModelLayers;
import net.car.rotbloom.entity.client.chain.ChainsModel;
import net.car.rotbloom.entity.client.chain.ChainsRenderer;
import net.car.rotbloom.entity.client.rotling.RotlingModel;
import net.car.rotbloom.entity.client.rotling.RotlingRenderer;
import net.car.rotbloom.entity.custom.ChainsEntity;
import net.car.rotbloom.networking.IAmReallyNotExcitedToGetBackIntoThisS2CPacket;
import net.car.rotbloom.networking.PwettyPweaseMakeMeALilGhostC2SPacket;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

import javax.swing.text.JTextComponent;

public class RotbloomClient implements ClientModInitializer {
    public static boolean isghost = true;

    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.ROTLING, RotlingModel::getTexturedModelData);
        EntityRendererRegistry.register(ModEntities.ROTLING, RotlingRenderer::new);

        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.CHAINS, ChainsModel::getTexturedModelData);
        EntityRendererRegistry.register(ModEntities.CHAINS, ChainsRenderer::new);

        ClientPlayNetworking.registerGlobalReceiver(IAmReallyNotExcitedToGetBackIntoThisS2CPacket.ID,(payload, context) -> {
            isghost = payload.ghost();
        });

        KeyBinding ghostKeybind = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.rotbloom.ghost", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_BACKSLASH, "key.category.rotbloom"));
        ClientTickEvents.END_CLIENT_TICK.register(minecraftClient -> {
            if (ghostKeybind.wasPressed()){
                ClientPlayNetworking.send(new PwettyPweaseMakeMeALilGhostC2SPacket(!Rotbloom.isGhost));
                System.out.println("touches you viciously");
            }

            if(minecraftClient.player != null && isghost && Rotbloom.bannedUuids.contains(minecraftClient.player.getUuid()) && minecraftClient.attackCooldown != 0){
                ClientPlayNetworking.send(new PwettyPweaseMakeMeALilGhostC2SPacket(false));
            }
        });

    }
}
