package com.schnurritv.sexmod.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

/** Port of old {@code ct} ({@code sexmod:goblin}). */
public class GoblinEntity extends BaseNpcEntity {
    public GoblinEntity(EntityType<? extends GoblinEntity> entityType, Level level) {
        super(entityType, level);
    }
}
