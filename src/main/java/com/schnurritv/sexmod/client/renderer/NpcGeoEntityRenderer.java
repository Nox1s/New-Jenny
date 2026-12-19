package com.schnurritv.sexmod.client.renderer;

import com.geckolib.model.GeoModel;
import com.geckolib.renderer.GeoEntityRenderer;
import com.schnurritv.sexmod.entity.BaseNpcEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;

public class NpcGeoEntityRenderer extends GeoEntityRenderer<BaseNpcEntity, EntityRenderState> {
    public NpcGeoEntityRenderer(EntityRendererProvider.Context context, GeoModel<BaseNpcEntity> model) {
        super(context, model);
    }
}
