package com.cosmichorror.net;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

/** Sunucu -> hedef oyuncu: jumpscare efektini baslat. */
public record JumpscarePayload(int duration) implements CustomPayload {
    public static final CustomPayload.Id<JumpscarePayload> ID =
            new CustomPayload.Id<>(Identifier.of("cosmichorror", "jumpscare"));
    public static final PacketCodec<RegistryByteBuf, JumpscarePayload> CODEC =
            PacketCodec.tuple(PacketCodecs.VAR_INT, JumpscarePayload::duration, JumpscarePayload::new);

    @Override
    public CustomPayload.Id<? extends CustomPayload> getId() {
        return ID;
    }
}
