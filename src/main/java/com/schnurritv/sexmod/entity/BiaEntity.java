package com.schnurritv.sexmod.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

/** Port of old {@code bH} ({@code sexmod:bia}). */
public class BiaEntity extends BaseNpcEntity {
    public BiaEntity(EntityType<? extends BiaEntity> entityType, Level level) {
        super(entityType, level);
    }
}
