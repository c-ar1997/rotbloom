package net.car.rotbloom.networking;

import net.car.rotbloom.Rotbloom;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record Jerk4KirkC2SPacket(Boolean holding) implements CustomPayload {
    public static final CustomPayload.Id<Jerk4KirkC2SPacket> ID = new CustomPayload.Id<>(Identifier.of(Rotbloom.MOD_ID,"holding"));
    public static final PacketCodec<RegistryByteBuf, Jerk4KirkC2SPacket> CODEC = PacketCodec.tuple(PacketCodecs.BOOL, Jerk4KirkC2SPacket::holding, Jerk4KirkC2SPacket::new);

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
