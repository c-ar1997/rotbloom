package net.car.rotbloom;

import net.car.rotbloom.block.ModBlocks;
import net.car.rotbloom.block.custom.entity.ModBlockEntities;
import net.car.rotbloom.command.GhostToggle;
import net.car.rotbloom.components.ModCCA;
import net.car.rotbloom.components.ModComponents;
import net.car.rotbloom.entity.ModEntities;
import net.car.rotbloom.entity.custom.ChainsEntity;
import net.car.rotbloom.entity.custom.RotlingEntity;
import net.car.rotbloom.item.ModItemGroups;
import net.car.rotbloom.item.ModItems;
import net.car.rotbloom.networking.EeeUuuAaaUmmmErmmEhhUhhhYeahS2CPacket;
import net.car.rotbloom.networking.IAmReallyNotExcitedToGetBackIntoThisS2CPacket;
import net.car.rotbloom.networking.Jerk4KirkC2SPacket;
import net.car.rotbloom.networking.PwettyPweaseMakeMeALilGhostC2SPacket;
import net.car.rotbloom.sound.ModSounds;
import net.car.rotbloom.traits.ModPowerTypes;
import net.car.rotbloom.world.gen.ModWorldGen;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.impl.networking.server.ServerPlayNetworkAddon;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.UUID;

public class Rotbloom implements ModInitializer {
	public static final String MOD_ID = "rotbloom";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static final ArrayList<UUID> bannedUuids = new ArrayList<>();
	public static final RegistryKey<World> ROTTING_WOODLAND = RegistryKey.of(RegistryKeys.WORLD, Identifier.of(Rotbloom.MOD_ID, "rotting_woodland"));
	public static Boolean isGhost = false;


	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Do you smell it? The stench of a thousand corpses?");
		ModItems.registerModItems();
		ModItemGroups.registerItemGroups();
		ModBlocks.registerModBlocks();
		ModBlockEntities.registerBlockEntities();
		ModEntities.registerModEntities();
		ModComponents.initialize();
		ModSounds.registerSounds();
		ModPowerTypes.register();
		ModCCA.register();
		ModWorldGen.generateModWorldGen();
		GhostToggle.GhostToggle();
		FabricDefaultAttributeRegistry.register(ModEntities.ROTLING, RotlingEntity.createRotlingAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.CHAINS, ChainsEntity.createChainsAttributes());

		bannedUuids.add(UUID.fromString("5db035e3-1304-4b6b-ae2f-f5adbf518406"));

		PayloadTypeRegistry.playC2S().register(PwettyPweaseMakeMeALilGhostC2SPacket.ID, PwettyPweaseMakeMeALilGhostC2SPacket.CODEC);
		PayloadTypeRegistry.playS2C().register(IAmReallyNotExcitedToGetBackIntoThisS2CPacket.ID, IAmReallyNotExcitedToGetBackIntoThisS2CPacket.CODEC);
		PayloadTypeRegistry.playS2C().register(EeeUuuAaaUmmmErmmEhhUhhhYeahS2CPacket.ID, EeeUuuAaaUmmmErmmEhhUhhhYeahS2CPacket.CODEC);
		PayloadTypeRegistry.playC2S().register(Jerk4KirkC2SPacket.ID,Jerk4KirkC2SPacket.CODEC);

		ServerPlayNetworking.registerGlobalReceiver(PwettyPweaseMakeMeALilGhostC2SPacket.ID,
				(payload, context) -> {
					if (bannedUuids.contains(context.player().getUuid())){
						isGhost = payload.ghost();
					}
				});
		ServerPlayNetworking.registerGlobalReceiver(Jerk4KirkC2SPacket.ID,
				(payload, context) -> {
					ModCCA.HOLDING_KEY.get(context.player()).setHolding(payload.holding());
				});

		ServerTickEvents.START_SERVER_TICK.register(server -> {
			for (ServerPlayerEntity serverPlayerEntity : server.getPlayerManager().getPlayerList()){
				ServerPlayNetworking.send(serverPlayerEntity, new IAmReallyNotExcitedToGetBackIntoThisS2CPacket(isGhost));
			}
		});
	}
}