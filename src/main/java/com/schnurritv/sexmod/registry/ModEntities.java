package com.schnurritv.sexmod.registry;

import com.schnurritv.sexmod.SexMod;
import com.schnurritv.sexmod.entity.AllieEntity;
import com.schnurritv.sexmod.entity.BaseNpcEntity;
import com.schnurritv.sexmod.entity.BeeEntity;
import com.schnurritv.sexmod.entity.BiaEntity;
import com.schnurritv.sexmod.entity.CustomModelEntity;
import com.schnurritv.sexmod.entity.EllieEntity;
import com.schnurritv.sexmod.entity.FriendlySlimeEntity;
import com.schnurritv.sexmod.entity.GoblinEntity;
import com.schnurritv.sexmod.entity.JennyEntity;
import com.schnurritv.sexmod.entity.KoboldEggEntity;
import com.schnurritv.sexmod.entity.KoboldEntity;
import com.schnurritv.sexmod.entity.LunaEntity;
import com.schnurritv.sexmod.entity.LunaHookEntity;
import com.schnurritv.sexmod.entity.PlayerNpcEntity;
import com.schnurritv.sexmod.entity.SlimeEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

/**
 * Entity registry mirroring old {@code r.java}:
 * {@code jenny, ellie, slime, bia, bee, luna, allie, kobold, kobold_egg, goblin, custom_model},
 * the nine {@code player_*} variants, {@code friendly_slime} and {@code luna_hook}.
 */
public final class ModEntities {
    public static final EntityType<JennyEntity> JENNY = register(
            "jenny", JennyEntity::new, MobCategory.CREATURE, 0.49F, 1.95F, 1.64F, 10, 1);
    public static final EntityType<EllieEntity> ELLIE = register(
            "ellie", EllieEntity::new, MobCategory.CREATURE, 0.6F, 1.8F, 1.9F, 10, 1);
    public static final EntityType<SlimeEntity> SLIME = register(
            "slime", SlimeEntity::new, MobCategory.CREATURE, 0.6F, 1.8F, 1.53F, 10, 1);
    public static final EntityType<BiaEntity> BIA = register(
            "bia", BiaEntity::new, MobCategory.CREATURE, 0.49F, 1.65F, 1.4025F, 10, 1);
    public static final EntityType<BeeEntity> BEE = register(
            "bee", BeeEntity::new, MobCategory.CREATURE, 0.3F, 1.5F, 1.275F, 10, 1);
    public static final EntityType<LunaEntity> LUNA = register(
            "luna", LunaEntity::new, MobCategory.CREATURE, 0.6F, 1.8F, 1.34F, 10, 1);
    public static final EntityType<AllieEntity> ALLIE = register(
            "allie", AllieEntity::new, MobCategory.CREATURE, 0.5F, 1.0F, 0.85F, 10, 1);
    public static final EntityType<KoboldEntity> KOBOLD = register(
            "kobold", KoboldEntity::new, MobCategory.CREATURE, 0.5F, 0.99F, 0.94F, 10, 1);
    public static final EntityType<KoboldEggEntity> KOBOLD_EGG = register(
            "kobold_egg", KoboldEggEntity::new, MobCategory.MISC, 0.5F, 0.5F, 0.425F, 10, 1);
    public static final EntityType<GoblinEntity> GOBLIN = register(
            "goblin", GoblinEntity::new, MobCategory.CREATURE, 0.5F, 0.99F, 0.75F, 10, 1);
    public static final EntityType<CustomModelEntity> CUSTOM_MODEL = register(
            "custom_model", CustomModelEntity::new, MobCategory.MISC, 0.1F, 0.1F, 0.085F, 10, 1);

    public static final EntityType<PlayerNpcEntity> PLAYER_JENNY = register(
            "player_jenny", PlayerNpcEntity::new, MobCategory.CREATURE, 0.1F, 0.1F, 1.64F, 10, 1, false);
    public static final EntityType<PlayerNpcEntity> PLAYER_ELLIE = register(
            "player_ellie", PlayerNpcEntity::new, MobCategory.CREATURE, 0.1F, 0.1F, 1.9F, 10, 1, false);
    public static final EntityType<PlayerNpcEntity> PLAYER_SLIME = register(
            "player_slime", PlayerNpcEntity::new, MobCategory.CREATURE, 0.1F, 0.1F, 1.64F, 10, 1, false);
    public static final EntityType<PlayerNpcEntity> PLAYER_BIA = register(
            "player_bia", PlayerNpcEntity::new, MobCategory.CREATURE, 0.1F, 0.1F, 1.5F, 10, 1, false);
    public static final EntityType<PlayerNpcEntity> PLAYER_BEE = register(
            "player_bee", PlayerNpcEntity::new, MobCategory.CREATURE, 0.1F, 0.1F, 1.3F, 10, 1, false);
    public static final EntityType<PlayerNpcEntity> PLAYER_ALLIE = register(
            "player_allie", PlayerNpcEntity::new, MobCategory.CREATURE, 0.1F, 0.1F, 1.63F, 10, 1, false);
    public static final EntityType<PlayerNpcEntity> PLAYER_LUNA = register(
            "player_luna", PlayerNpcEntity::new, MobCategory.CREATURE, 0.1F, 0.1F, 1.34F, 10, 1, false);
    public static final EntityType<PlayerNpcEntity> PLAYER_KOBOLD = register(
            "player_kobold", PlayerNpcEntity::new, MobCategory.CREATURE, 0.1F, 0.1F, 0.94F, 10, 1, false);
    public static final EntityType<PlayerNpcEntity> PLAYER_GOBLIN = register(
            "player_goblin", PlayerNpcEntity::new, MobCategory.CREATURE, 0.1F, 0.1F, 0.75F, 10, 1, false);

    public static final EntityType<FriendlySlimeEntity> FRIENDLY_SLIME = register(
            "friendly_slime", FriendlySlimeEntity::new, MobCategory.CREATURE, 0.51F, 0.51F, 0.319F, 10, 1);
    public static final EntityType<LunaHookEntity> LUNA_HOOK = register(
            "luna_hook", LunaHookEntity::new, MobCategory.MISC, 0.25F, 0.25F, 0.0F, 10, 1);

    private ModEntities() {
    }

    public static void initialize() {
        FabricDefaultAttributeRegistry.register(JENNY, BaseNpcEntity.createNpcAttributes());
        FabricDefaultAttributeRegistry.register(ELLIE, BaseNpcEntity.createNpcAttributes());
        FabricDefaultAttributeRegistry.register(SLIME, BaseNpcEntity.createNpcAttributes());
        FabricDefaultAttributeRegistry.register(BIA, BaseNpcEntity.createNpcAttributes());
        FabricDefaultAttributeRegistry.register(BEE, BeeEntity.createBeeAttributes());
        FabricDefaultAttributeRegistry.register(LUNA, LunaEntity.createLunaAttributes());
        FabricDefaultAttributeRegistry.register(ALLIE, BaseNpcEntity.createNpcAttributes());
        FabricDefaultAttributeRegistry.register(KOBOLD, KoboldEntity.createKoboldAttributes());
        FabricDefaultAttributeRegistry.register(KOBOLD_EGG, KoboldEggEntity.createEggAttributes());
        FabricDefaultAttributeRegistry.register(GOBLIN, BaseNpcEntity.createNpcAttributes());
        FabricDefaultAttributeRegistry.register(CUSTOM_MODEL, BaseNpcEntity.createNpcAttributes());

        FabricDefaultAttributeRegistry.register(PLAYER_JENNY, BaseNpcEntity.createNpcAttributes());
        FabricDefaultAttributeRegistry.register(PLAYER_ELLIE, BaseNpcEntity.createNpcAttributes());
        FabricDefaultAttributeRegistry.register(PLAYER_SLIME, BaseNpcEntity.createNpcAttributes());
        FabricDefaultAttributeRegistry.register(PLAYER_BIA, BaseNpcEntity.createNpcAttributes());
        FabricDefaultAttributeRegistry.register(PLAYER_BEE, BaseNpcEntity.createNpcAttributes());
        FabricDefaultAttributeRegistry.register(PLAYER_ALLIE, BaseNpcEntity.createNpcAttributes());
        FabricDefaultAttributeRegistry.register(PLAYER_LUNA, BaseNpcEntity.createNpcAttributes());
        FabricDefaultAttributeRegistry.register(PLAYER_KOBOLD, BaseNpcEntity.createNpcAttributes());
        FabricDefaultAttributeRegistry.register(PLAYER_GOBLIN, BaseNpcEntity.createNpcAttributes());

        FabricDefaultAttributeRegistry.register(FRIENDLY_SLIME, FriendlySlimeEntity.createFriendlySlimeAttributes());
    }

    private static <T extends Entity> EntityType<T> register(
            String name,
            EntityType.EntityFactory<T> factory,
            MobCategory category,
            float width,
            float height,
            float eyeHeight,
            int trackingRange,
            int updateInterval
    ) {
        return register(name, factory, category, width, height, eyeHeight, trackingRange, updateInterval, true);
    }

    private static <T extends Entity> EntityType<T> register(
            String name,
            EntityType.EntityFactory<T> factory,
            MobCategory category,
            float width,
            float height,
            float eyeHeight,
            int trackingRange,
            int updateInterval,
            boolean trackDeltas
    ) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(
                Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(SexMod.MOD_ID, name));
        EntityType.Builder<T> builder = EntityType.Builder.of(factory, category)
                .sized(width, height)
                .clientTrackingRange(trackingRange)
                .updateInterval(updateInterval);
        if (eyeHeight > 0.0F) {
            builder.eyeHeight(eyeHeight);
        }
        if (!trackDeltas) {
            builder.dontTrackDeltas();
        }
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }
}
