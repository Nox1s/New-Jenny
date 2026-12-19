package com.schnurritv.sexmod;

import com.schnurritv.sexmod.client.renderer.NpcGeoEntityRenderer;
import com.schnurritv.sexmod.client.renderer.SexModGeoModels;
import com.schnurritv.sexmod.entity.BaseNpcEntity;
import com.schnurritv.sexmod.mixin.client.EntityRenderersInvoker;
import com.schnurritv.sexmod.network.NpcSyncPayload;
import com.schnurritv.sexmod.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

public final class SexModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        registerFallbackEntityRenderers();
        ClientPlayNetworking.registerGlobalReceiver(NpcSyncPayload.TYPE, (payload, context) ->
                context.client().execute(() -> {
                    if (context.client().level == null) {
                        return;
                    }
                    Entity entity = context.client().level.getEntity(payload.entityId());
                    if (entity instanceof BaseNpcEntity npc) {
                        npc.applySyncPayload(payload);
                    }
                }));
        SexMod.LOGGER.info("SexMod Fabric client initialized");
    }

    /**
     * Temporary fallback until the Bedrock/GeckoLib-compatible entity renderer layer is ported.
     * Every registered entity type gets vanilla's {@link NoopRenderer}, so the client does not
     * report missing renderers; the entities themselves stay invisible for now.
     */
    private static void registerFallbackEntityRenderers() {
        registerNpc(ModEntities.JENNY, SexModGeoModels.JENNY);
        registerNpc(ModEntities.ELLIE, SexModGeoModels.ELLIE);
        registerNpc(ModEntities.SLIME, SexModGeoModels.SLIME);
        registerNpc(ModEntities.BIA, SexModGeoModels.BIA);
        registerNpc(ModEntities.BEE, SexModGeoModels.BEE);
        registerNpc(ModEntities.ALLIE, SexModGeoModels.ALLIE);
        registerNpc(ModEntities.KOBOLD, SexModGeoModels.KOBOLD);
        registerNpc(ModEntities.GOBLIN, SexModGeoModels.GOBLIN);

        registerFallback(ModEntities.JENNY);
        registerFallback(ModEntities.ELLIE);
        registerFallback(ModEntities.SLIME);
        registerFallback(ModEntities.BIA);
        registerFallback(ModEntities.BEE);
        registerFallback(ModEntities.LUNA);
        registerFallback(ModEntities.ALLIE);
        registerFallback(ModEntities.KOBOLD);
        registerFallback(ModEntities.KOBOLD_EGG);
        registerFallback(ModEntities.GOBLIN);
        registerFallback(ModEntities.CUSTOM_MODEL);

        registerFallback(ModEntities.PLAYER_JENNY);
        registerFallback(ModEntities.PLAYER_ELLIE);
        registerFallback(ModEntities.PLAYER_SLIME);
        registerFallback(ModEntities.PLAYER_BIA);
        registerFallback(ModEntities.PLAYER_BEE);
        registerFallback(ModEntities.PLAYER_ALLIE);
        registerFallback(ModEntities.PLAYER_LUNA);
        registerFallback(ModEntities.PLAYER_KOBOLD);
        registerFallback(ModEntities.PLAYER_GOBLIN);

        registerFallback(ModEntities.FRIENDLY_SLIME);
        registerFallback(ModEntities.LUNA_HOOK);
    }

    private static <T extends BaseNpcEntity> void registerNpc(
            EntityType<? extends T> type,
            com.geckolib.model.GeoModel<BaseNpcEntity> model
    ) {
        EntityRenderersInvoker.sexmod$register(type, context ->
                new NpcGeoEntityRenderer(context, model));
    }

    private static <T extends Entity> void registerFallback(EntityType<? extends T> type) {
        EntityRenderersInvoker.sexmod$register(type, context -> new NoopRenderer<>(context));
    }
}
