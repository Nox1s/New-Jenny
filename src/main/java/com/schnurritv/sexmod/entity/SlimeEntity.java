package com.schnurritv.sexmod.entity;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/**
 * Port of old {@code cZ} ({@code sexmod:slime}).
 * Keeps the slime-specific synced fields and NBT ({@code hornyLevel}, {@code ticksUntilBirth});
 * custom movement and animation logic belongs to the GeckoLib/behavior layer.
 */
public class SlimeEntity extends BaseNpcEntity {
    /** Old {@code cZ.N}: horny level (0 idle, higher values drive animation states). */
    private static final EntityDataAccessor<Integer> DATA_HORNY_LEVEL =
            SynchedEntityData.defineId(SlimeEntity.class, EntityDataSerializers.INT);
    /** Old {@code cZ.K}: generic progress float. */
    private static final EntityDataAccessor<Float> DATA_PROGRESS =
            SynchedEntityData.defineId(SlimeEntity.class, EntityDataSerializers.FLOAT);
    /** Old {@code cZ.S}: ticks until birth, {@code -1} when not pregnant. */
    private static final EntityDataAccessor<Integer> DATA_TICKS_UNTIL_BIRTH =
            SynchedEntityData.defineId(SlimeEntity.class, EntityDataSerializers.INT);

    public SlimeEntity(EntityType<? extends SlimeEntity> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void registerGoals() {
        // Old slime NPC replaced vanilla goals; its movement comes from the custom controller layer.
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_HORNY_LEVEL, 0);
        builder.define(DATA_PROGRESS, 0.0F);
        builder.define(DATA_TICKS_UNTIL_BIRTH, -1);
    }

    public int getHornyLevel() {
        return this.entityData.get(DATA_HORNY_LEVEL);
    }

    public void setHornyLevel(int hornyLevel) {
        this.entityData.set(DATA_HORNY_LEVEL, Math.max(0, hornyLevel));
    }

    public float getProgress() {
        return this.entityData.get(DATA_PROGRESS);
    }

    public void setProgress(float progress) {
        this.entityData.set(DATA_PROGRESS, progress);
    }

    public int getTicksUntilBirth() {
        return this.entityData.get(DATA_TICKS_UNTIL_BIRTH);
    }

    public void setTicksUntilBirth(int ticksUntilBirth) {
        this.entityData.set(DATA_TICKS_UNTIL_BIRTH, ticksUntilBirth);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putInt("hornyLevel", this.getHornyLevel());
        output.putInt("ticksUntilBirth", this.getTicksUntilBirth());
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.setHornyLevel(input.getIntOr("hornyLevel", 0));
        this.setTicksUntilBirth(input.getIntOr("ticksUntilBirth", -1));
        if (this.getHornyLevel() != 0) {
            // Old cZ readAdditionalSaveData resets model/outfit id to 0 when horny level is set.
            this.setModelCode("0");
        }
    }
}
