package com.schnurritv.sexmod.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

/**
 * First concrete NPC (old {@code cK}, registry name {@code sexmod:jenny}).
 * Model, animations and interactions are ported in the next layers.
 */
public class JennyEntity extends BaseNpcEntity {
    public JennyEntity(EntityType<? extends JennyEntity> entityType, Level level) {
        super(entityType, level);
    }
}
