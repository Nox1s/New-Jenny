package com.schnurritv.sexmod.network;

import com.schnurritv.sexmod.entity.BaseNpcEntity;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

/**
 * Fabric payload networking replacement for old Forge channel {@code sexmodchannel} ({@code at}).
 */
public final class ModNetworking {
    private ModNetworking() {
    }

    public static void register() {
        PayloadTypeRegistry.clientboundPlay().register(NpcSyncPayload.TYPE, NpcSyncPayload.STREAM_CODEC);
        PayloadTypeRegistry.serverboundPlay().register(NpcActionPayload.TYPE, NpcActionPayload.STREAM_CODEC);

        ServerPlayNetworking.registerGlobalReceiver(NpcActionPayload.TYPE, (payload, context) ->
                context.server().execute(() -> {
                    ServerPlayer player = context.player();
                    if (!(player.level() instanceof ServerLevel level)) {
                        return;
                    }
                    Entity entity = level.getEntity(payload.entityId());
                    if (entity instanceof BaseNpcEntity npc) {
                        npc.setAction(payload.action());
                        npc.syncToClients();
                    }
                }));
    }

    public static void sendToTracking(BaseNpcEntity npc, NpcSyncPayload payload) {
        for (ServerPlayer player : PlayerLookup.tracking(npc)) {
            ServerPlayNetworking.send(player, payload);
        }
    }
}
