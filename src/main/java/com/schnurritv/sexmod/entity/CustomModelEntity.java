package com.schnurritv.sexmod.entity;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/**
 * Port of old {@code a8} ({@code sexmod:custom_model}): tiny invisible anchor entity storing a model code
 * and owner UUID. Geometry rendering is part of the later GeckoLib-compatible renderer layer.
 */
public class CustomModelEntity extends PathfinderMob {
    private static final EntityDataAccessor<String> DATA_MODEL_CODE =
            SynchedEntityData.defineId(CustomModelEntity.class, EntityDataSerializers.STRING);
    private static final EntityDataAccessor<String> DATA_OWNER =
            SynchedEntityData.defineId(CustomModelEntity.class, EntityDataSerializers.STRING);

    public CustomModelEntity(EntityType<? extends CustomModelEntity> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void registerGoals() {
        // Display-only entity in the old mod.
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_MODEL_CODE, "");
        builder.define(DATA_OWNER, "");
    }

    public String getModelCode() {
        return this.entityData.get(DATA_MODEL_CODE);
    }

    public void setModelCode(String modelCode) {
        this.entityData.set(DATA_MODEL_CODE, modelCode);
    }

    public String getOwnerUuid() {
        return this.entityData.get(DATA_OWNER);
    }

    public void setOwnerUuid(String ownerUuid) {
        this.entityData.set(DATA_OWNER, ownerUuid);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putString("ModelCode", this.getModelCode());
        output.putString("Owner", this.getOwnerUuid());
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.setModelCode(input.getStringOr("ModelCode", ""));
        this.setOwnerUuid(input.getStringOr("Owner", ""));
    }
}
