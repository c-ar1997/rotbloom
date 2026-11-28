package net.car.rotbloom.networking;

import net.car.rotbloom.Rotbloom;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record PwettyPweaseMakeMeALilGhostC2SPacket(Boolean ghost) implements CustomPayload {
    public static final CustomPayload.Id<PwettyPweaseMakeMeALilGhostC2SPacket> ID = new CustomPayload.Id<>(Identifier.of(Rotbloom.MOD_ID,"makeghostc2s"));
    public static final PacketCodec<RegistryByteBuf, PwettyPweaseMakeMeALilGhostC2SPacket> CODEC = PacketCodec.tuple(PacketCodecs.BOOL, PwettyPweaseMakeMeALilGhostC2SPacket::ghost, PwettyPweaseMakeMeALilGhostC2SPacket::new);

    @Override
    public Id<? extends CustomPayload> getId() { return ID; }
}
