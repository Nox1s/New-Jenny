package com.schnurritv.sexmod.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

/** Port of old {@code cA} ({@code sexmod:kobold}); health 69 comes from old {@code aC}. */
public class KoboldEntity extends BaseNpcEntity {
    public KoboldEntity(EntityType<? extends KoboldEntity> entityType, Level level) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder createKoboldAttributes() {
        return new AttributeSupplier.Builder()
                .add(Attributes.MAX_HEALTH, 69.0)
                .add(Attributes.MOVEMENT_SPEED, 0.5)
                .add(Attributes.FOLLOW_RANGE, 30.0);
    }
}
