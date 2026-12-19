package com.schnurritv.sexmod.entity;

import com.schnurritv.sexmod.registry.ModEntities;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.UUID;

/**
 * Port of old {@code c7} ({@code sexmod:kobold_egg}): hatches into a kobold after 12000 ticks
 * and keeps its tribe UUID and color in NBT.
 */
public class KoboldEggEntity extends PathfinderMob {
    public static final int HATCH_TIME = 12000;

    private static final EntityDataAccessor<String> DATA_EGG_COLOR =
            SynchedEntityData.defineId(KoboldEggEntity.class, EntityDataSerializers.STRING);
    private static final EntityDataAccessor<Integer> DATA_EGG_AGE =
            SynchedEntityData.defineId(KoboldEggEntity.class, EntityDataSerializers.INT);

    private String tribeId = "";

    public KoboldEggEntity(EntityType<? extends KoboldEggEntity> entityType, Level level) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder createEggAttributes() {
        return new AttributeSupplier.Builder()
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.0)
                .add(Attributes.FOLLOW_RANGE, 0.0);
    }

    @Override
    protected void registerGoals() {
        // Eggs do not wander or look around.
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_EGG_COLOR, EyeAndKoboldColor.DEFAULT.name());
        builder.define(DATA_EGG_AGE, 0);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level() instanceof ServerLevel serverLevel) {
            int age = this.getEggAge() + 1;
            this.setEggAge(age);
            if (age >= HATCH_TIME) {
                this.hatch(serverLevel);
            }
        }
    }

    private void hatch(ServerLevel serverLevel) {
        for (int i = 0; i < 30; i++) {
            double offsetX = (this.random.nextBoolean() ? 1.0 : -1.0) * this.random.nextFloat();
            double offsetY = (this.random.nextBoolean() ? 1.0 : -1.0) * this.random.nextFloat();
            double offsetZ = (this.random.nextBoolean() ? 1.0 : -1.0) * this.random.nextFloat();
            serverLevel.sendParticles(ParticleTypes.EXPLOSION,
                    this.getX() + 0.5, this.getY() + 0.5, this.getZ() + 0.5,
                    0, offsetX, offsetY, offsetZ, 0.0);
        }

        if (this.tribeId.isEmpty()) {
            this.tribeId = UUID.randomUUID().toString();
        }

        KoboldEntity kobold = ModEntities.KOBOLD.create(serverLevel, EntitySpawnReason.MOB_SUMMONED);
        if (kobold != null) {
            kobold.setTribeId(this.tribeId);
            kobold.setPos(this.getX() + 0.5, this.getY(), this.getZ() + 0.5);
            serverLevel.addFreshEntity(kobold);
        }

        serverLevel.playSound(null, this.blockPosition(), SoundEvents.CHICKEN_EGG, SoundSource.BLOCKS, 0.5F, 1.0F);
        this.discard();
    }

    @Override
    public boolean hurtServer(ServerLevel serverLevel, DamageSource damageSource, float amount) {
        boolean hurt = super.hurtServer(serverLevel, damageSource, amount);
        if (hurt) {
            this.discard();
        }
        return hurt;
    }

    public String getEggColor() {
        return this.entityData.get(DATA_EGG_COLOR);
    }

    public void setEggColor(String color) {
        this.entityData.set(DATA_EGG_COLOR, EyeAndKoboldColor.safeValueOf(color).name());
    }

    public EyeAndKoboldColor getEggColorValue() {
        return EyeAndKoboldColor.safeValueOf(this.getEggColor());
    }

    public int getEggAge() {
        return this.entityData.get(DATA_EGG_AGE);
    }

    public void setEggAge(int eggAge) {
        this.entityData.set(DATA_EGG_AGE, eggAge);
    }

    public String getTribeId() {
        return this.tribeId;
    }

    public void setTribeId(String tribeId) {
        this.tribeId = tribeId == null ? "" : tribeId;
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putString("tribeID", this.tribeId);
        output.putString("egg_color", this.getEggColor());
        output.putInt("eggAge", this.getEggAge());
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.setTribeId(input.getStringOr("tribeID", ""));
        this.setEggColor(input.getStringOr("egg_color", EyeAndKoboldColor.DEFAULT.name()));
        this.setEggAge(input.getIntOr("eggAge", 0));
    }
}
