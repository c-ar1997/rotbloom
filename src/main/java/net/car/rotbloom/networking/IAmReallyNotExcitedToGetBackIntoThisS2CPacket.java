package net.car.rotbloom.networking;

import net.car.rotbloom.Rotbloom;
import net.fabricmc.fabric.api.entity.event.v1.EntityElytraEvents;
import net.minecraft.data.DataGenerator;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record IAmReallyNotExcitedToGetBackIntoThisS2CPacket(Boolean ghost) implements CustomPayload {
    public static final CustomPayload.Id<IAmReallyNotExcitedToGetBackIntoThisS2CPacket> ID = new CustomPayload.Id<>(Identifier.of(Rotbloom.MOD_ID, "ghosts2c"));
    public static final PacketCodec<RegistryByteBuf, IAmReallyNotExcitedToGetBackIntoThisS2CPacket> CODEC = PacketCodec.tuple(PacketCodecs.BOOL, IAmReallyNotExcitedToGetBackIntoThisS2CPacket::ghost, IAmReallyNotExcitedToGetBackIntoThisS2CPacket::new);

    @Override
    public Id<? extends CustomPayload> getId() { return ID; }

    // this is the one thats sent every tick
}
