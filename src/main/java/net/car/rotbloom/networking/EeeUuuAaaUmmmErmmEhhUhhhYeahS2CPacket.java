package net.car.rotbloom.networking;

import net.car.rotbloom.Rotbloom;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record EeeUuuAaaUmmmErmmEhhUhhhYeahS2CPacket(Boolean completelyUnneccesaryBoolean) implements CustomPayload {
    public static final CustomPayload.Id<EeeUuuAaaUmmmErmmEhhUhhhYeahS2CPacket> ID = new CustomPayload.Id<>(Identifier.of(Rotbloom.MOD_ID, "playtranslate"));
    public static final PacketCodec<RegistryByteBuf, EeeUuuAaaUmmmErmmEhhUhhhYeahS2CPacket> CODEC = PacketCodec.tuple(PacketCodecs.BOOL, EeeUuuAaaUmmmErmmEhhUhhhYeahS2CPacket::completelyUnneccesaryBoolean, EeeUuuAaaUmmmErmmEhhUhhhYeahS2CPacket::new);
    @Override
    public Id<? extends CustomPayload> getId() { return ID; }
}
