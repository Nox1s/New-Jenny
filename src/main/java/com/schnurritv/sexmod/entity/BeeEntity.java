package com.schnurritv.sexmod.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

/** Port of old {@code c4} ({@code sexmod:bee}): flying attributes from the old class. */
public class BeeEntity extends BaseNpcEntity {
    public BeeEntity(EntityType<? extends BeeEntity> entityType, Level level) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder createBeeAttributes() {
        return new AttributeSupplier.Builder()
                .add(Attributes.MAX_HEALTH, 12.0)
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.FLYING_SPEED, 0.4)
                .add(Attributes.FOLLOW_RANGE, 16.0);
    }
}
