package com.schnurritv.sexmod.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

/** Port of old {@code bO} ({@code sexmod:allie}). */
public class AllieEntity extends BaseNpcEntity {
    public AllieEntity(EntityType<? extends AllieEntity> entityType, Level level) {
        super(entityType, level);
    }
}
