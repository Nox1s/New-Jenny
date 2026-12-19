package com.schnurritv.sexmod.client.renderer;

import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import com.schnurritv.sexmod.entity.BaseNpcEntity;
import net.minecraft.resources.Identifier;

public final class SexModGeoModels {
    private SexModGeoModels() {}

    public static final GeoModel<BaseNpcEntity> JENNY = npcModel(
            "jenny/jennynude.geo.json", "jenny/jennydressed.geo.json",
            "jenny/jenny.png", "jenny/jenny.animation.json");
    public static final GeoModel<BaseNpcEntity> ELLIE = npcModel(
            "ellie/nude.geo.json", "ellie/dressed.geo.json",
            "ellie/ellie.png", "ellie/ellie.animation.json");
    public static final GeoModel<BaseNpcEntity> SLIME = npcModel(
            "slime/nude.geo.json", "slime/dressed.geo.json",
            "slime/slime.png", "slime/slime.animation.json");
    public static final GeoModel<BaseNpcEntity> BIA = npcModel(
            "bia/bianude.geo.json", "bia/biadressed.geo.json",
            "bia/bia.png", "bia/bia.animation.json");
    public static final GeoModel<BaseNpcEntity> BEE = npcModel(
            "bee/bee.geo.json", "bee/armored.geo.json",
            "bee/bee.png", "bee/bee.animation.json");
    public static final GeoModel<BaseNpcEntity> ALLIE = npcModel(
            "allie/allie.geo.json", "allie/armored.geo.json",
            "allie/allie.png", "allie/allie.animation.json");
    public static final GeoModel<BaseNpcEntity> KOBOLD = npcModel(
            "kobold/kobold.geo.json", "kobold/armored.geo.json",
            "kobold/kobold.png", "kobold/kobold.animation.json");
    public static final GeoModel<BaseNpcEntity> GOBLIN = npcModel(
            "goblin/goblin.geo.json", "goblin/armored.geo.json",
            "goblin/goblin.png", "goblin/goblin.animation.json");

    private static GeoModel<BaseNpcEntity> npcModel(String nudeOrBase, String alternate,
                                                     String texture, String animation) {
        Identifier baseModel = id("geo", nudeOrBase);
        Identifier altModel = id("geo", alternate);
        Identifier textureId = id("textures/entity", texture);
        Identifier animationId = id("animations", animation);
        return new GeoModel<>() {
            @Override
            public Identifier getModelResource(GeoRenderState renderState) {
                Object animatable = renderState.getDataMap().values().stream()
                        .filter(value -> value instanceof BaseNpcEntity)
                        .findFirst().orElse(null);
                if (animatable instanceof BaseNpcEntity npc
                        && ("1".equals(npc.getModelCode()) || "armor".equalsIgnoreCase(npc.getModelCode()))) {
                    return altModel;
                }
                return baseModel;
            }

            @Override
            public Identifier getTextureResource(GeoRenderState renderState) {
                return textureId;
            }

            @Override
            public Identifier getAnimationResource(BaseNpcEntity animatable) {
                return animationId;
            }
        };
    }

    private static Identifier id(String kind, String path) {
        return Identifier.fromNamespaceAndPath("sexmod", kind + "/" + path);
    }
}
