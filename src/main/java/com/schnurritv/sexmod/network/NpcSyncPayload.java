package com.schnurritv.sexmod.network;

import com.schnurritv.sexmod.SexMod;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/**
 * Server -> client NPC state synchronization (replaces old {@code bi} data watcher sync payloads).
 */
public record NpcSyncPayload(int entityId, String modelCode, String action, String ownerUuid, String tribeId)
        implements CustomPacketPayload {
    public static final Type<NpcSyncPayload> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath(SexMod.MOD_ID, "npc_sync"));

    public static final StreamCodec<RegistryFriendlyByteBuf, NpcSyncPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, NpcSyncPayload::entityId,
            ByteBufCodecs.STRING_UTF8, NpcSyncPayload::modelCode,
            ByteBufCodecs.STRING_UTF8, NpcSyncPayload::action,
            ByteBufCodecs.STRING_UTF8, NpcSyncPayload::ownerUuid,
            ByteBufCodecs.STRING_UTF8, NpcSyncPayload::tribeId,
            NpcSyncPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
