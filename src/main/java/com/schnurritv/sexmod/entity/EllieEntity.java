package com.schnurritv.sexmod.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

/** Port of old {@code ca} ({@code sexmod:ellie}). */
public class EllieEntity extends BaseNpcEntity {
    public EllieEntity(EntityType<? extends EllieEntity> entityType, Level level) {
        super(entityType, level);
    }
}
