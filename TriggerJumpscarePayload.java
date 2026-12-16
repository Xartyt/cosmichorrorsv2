package com.cosmichorror.net;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.minecraft.util.Uuids;

import java.util.UUID;

/** Admin istemcisi -> sunucu: su oyuncuya jumpscare gonder. */
public record TriggerJumpscarePayload(UUID target) implements CustomPayload {
    public static final CustomPayload.Id<TriggerJumpscarePayload> ID =
            new CustomPayload.Id<>(Identifier.of("cosmichorror", "trigger_jumpscare"));
    public static final PacketCodec<RegistryByteBuf, TriggerJumpscarePayload> CODEC =
            PacketCodec.tuple(Uuids.PACKET_CODEC, TriggerJumpscarePayload::target, TriggerJumpscarePayload::new);

    @Override
    public CustomPayload.Id<? extends CustomPayload> getId() {
        return ID;
    }
}
