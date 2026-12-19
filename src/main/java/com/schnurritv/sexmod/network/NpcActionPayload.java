package com.schnurritv.sexmod.network;

import com.schnurritv.sexmod.SexMod;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/**
 * Client -> server NPC action request.
 */
public record NpcActionPayload(int entityId, String action) implements CustomPacketPayload {
    public static final Type<NpcActionPayload> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath(SexMod.MOD_ID, "npc_action"));

    public static final StreamCodec<RegistryFriendlyByteBuf, NpcActionPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, NpcActionPayload::entityId,
            ByteBufCodecs.STRING_UTF8, NpcActionPayload::action,
            NpcActionPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
