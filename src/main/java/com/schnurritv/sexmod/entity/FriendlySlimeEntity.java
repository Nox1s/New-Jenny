package com.schnurritv.sexmod.entity;

import com.schnurritv.sexmod.registry.ModEntities;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.cubemob.AbstractCubeMob;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/**
 * Port of old {@code aV} ({@code sexmod:friendly_slime}).
 * Slime physics/size and squish behavior come from vanilla's {@link AbstractCubeMob};
 * the old timer ({@code g = 8400} ticks) turns it into the regular slime NPC ({@code cZ}).
 */
public class FriendlySlimeEntity extends AbstractCubeMob {
    /** Old {@code aV.g}: age in ticks until the friendly slime turns into a regular slime NPC. */
    public static final int TRANSFORM_AGE = 8400;

    private static final EntityDataAccessor<Integer> DATA_AGE_IN_TICKS =
            SynchedEntityData.defineId(FriendlySlimeEntity.class, EntityDataSerializers.INT);

    public FriendlySlimeEntity(EntityType<? extends FriendlySlimeEntity> entityType, Level level) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder createFriendlySlimeAttributes() {
        return new AttributeSupplier.Builder()
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.FOLLOW_RANGE, 16.0);
    }

    @Override
    protected void addBehaviourGoals() {
        // Friendly slime has no combat goals.
    }

    @Override
    protected void addTargetingGoals() {
        // Friendly slime never targets anything.
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_AGE_IN_TICKS, 0);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            int age = this.getAgeInTicks();
            if (age > TRANSFORM_AGE * 0.95F) {
                this.spawnAmbientParticle(ParticleTypes.CLOUD);
            } else if (age > TRANSFORM_AGE * 0.7F && this.tickCount % 10 == 0) {
                this.spawnAmbientParticle(ParticleTypes.HAPPY_VILLAGER);
            }
            return;
        }

        int age = this.getAgeInTicks() + 1;
        this.setAgeInTicks(age);
        if (age > TRANSFORM_AGE && this.level() instanceof ServerLevel serverLevel) {
            this.transformIntoSlime(serverLevel);
        }
    }

    private void spawnAmbientParticle(ParticleOptions particle) {
        double x = this.getX() + (this.random.nextFloat() * 2.0F - 1.0F) * this.getBbWidth();
        double y = this.getY() + 0.15 + this.random.nextFloat() * this.getBbHeight();
        double z = this.getZ() + (this.random.nextFloat() * 2.0F - 1.0F) * this.getBbWidth();
        this.level().addParticle(particle,
                x, y, z,
                this.random.nextGaussian() * 0.02,
                this.random.nextGaussian() * 0.02,
                this.random.nextGaussian() * 0.02);
    }

    private void transformIntoSlime(ServerLevel serverLevel) {
        SlimeEntity slime = ModEntities.SLIME.create(serverLevel, EntitySpawnReason.MOB_SUMMONED);
        if (slime != null) {
            slime.setPos(this.getX(), this.getY(), this.getZ());
            slime.setYRot(this.getYRot());
            slime.setXRot(this.getXRot());
            serverLevel.addFreshEntity(slime);
            slime.playSound(SoundEvents.SLIME_SQUISH, 1.0F, 1.0F);
        }
        this.discard();
    }

    @Override
    public void setSize(int size, boolean heal) {
        super.setSize(size, heal);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> accessor) {
        super.onSyncedDataUpdated(accessor);
        if (DATA_AGE_IN_TICKS.equals(accessor)) {
            // Nothing extra: only used for particles and transformation checks.
        }
    }

    public int getSlimeSize() {
        return this.getSize();
    }

    public void setSlimeSize(int size) {
        this.setSize(Math.max(1, size), false);
    }

    public int getAgeInTicks() {
        return this.entityData.get(DATA_AGE_IN_TICKS);
    }

    public void setAgeInTicks(int ageInTicks) {
        this.entityData.set(DATA_AGE_IN_TICKS, Math.max(0, ageInTicks));
    }

    /** Old {@code aV.a(int, boolean)}: size sets health to size^2 and speed to 0.2 + 0.1 * size. */
    public boolean isTinySlime() {
        return this.getSize() <= 1;
    }

    @Override
    protected ParticleOptions getParticleType() {
        return ParticleTypes.ITEM_SLIME;
    }

    @Override
    protected SoundEvent getJumpSound() {
        return this.isTinySlime() ? SoundEvents.SLIME_JUMP_SMALL : SoundEvents.SLIME_JUMP;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return this.isTinySlime() ? SoundEvents.SLIME_HURT_SMALL : SoundEvents.SLIME_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return this.isTinySlime() ? SoundEvents.SLIME_DEATH_SMALL : SoundEvents.SLIME_DEATH;
    }

    @Override
    protected SoundEvent getSquishSound() {
        return this.isTinySlime() ? SoundEvents.SLIME_SQUISH_SMALL : SoundEvents.SLIME_SQUISH;
    }

    @Override
    public float getSoundPitch() {
        return 0.4F * this.getSize();
    }

    @Override
    protected boolean canDealDamage() {
        return false;
    }

    @Override
    public AbstractCubeMob getBreedOffspring(ServerLevel serverLevel, AgeableMob otherParent) {
        return null;
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putInt("ageInTicks", this.getAgeInTicks());
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.setAgeInTicks(input.getIntOr("ageInTicks", 0));
    }
}
