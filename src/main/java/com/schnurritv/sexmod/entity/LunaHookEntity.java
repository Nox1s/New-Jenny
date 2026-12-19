package com.schnurritv.sexmod.entity;

import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/**
 * Registration baseline for old {@code n} ({@code sexmod:luna_hook}).
 * Fishing-rod hook physics and pulling behavior are ported together with the Luna rod layer.
 */
public class LunaHookEntity extends Entity {
    private static final int MAX_LIFETIME = 1200;

    private String ownerUuid = "";
    private int lifeTime;

    public LunaHookEntity(EntityType<? extends LunaHookEntity> entityType, Level level) {
        super(entityType, level);
        this.noPhysics = true;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level() instanceof ServerLevel && ++this.lifeTime > MAX_LIFETIME) {
            this.discard();
        }
    }

    @Override
    public boolean hurtServer(ServerLevel serverLevel, DamageSource damageSource, float amount) {
        return false;
    }

    public String getOwnerUuid() {
        return this.ownerUuid;
    }

    public void setOwnerUuid(String ownerUuid) {
        this.ownerUuid = ownerUuid == null ? "" : ownerUuid;
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        output.putString("Owner", this.ownerUuid);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        this.ownerUuid = input.getStringOr("Owner", "");
    }
}
