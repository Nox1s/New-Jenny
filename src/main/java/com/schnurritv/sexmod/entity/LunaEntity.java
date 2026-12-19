package com.schnurritv.sexmod.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

/** Port of old {@code c9} ({@code sexmod:luna}); old class raised movement speed to 1.0. */
public class LunaEntity extends BaseNpcEntity {
    public LunaEntity(EntityType<? extends LunaEntity> entityType, Level level) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder createLunaAttributes() {
        return new AttributeSupplier.Builder()
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 1.0)
                .add(Attributes.FOLLOW_RANGE, 30.0);
    }
}
