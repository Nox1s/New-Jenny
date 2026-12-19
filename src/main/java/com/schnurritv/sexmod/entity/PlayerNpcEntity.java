package com.schnurritv.sexmod.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

/**
 * Player-model NPC (old {@code bg} subclasses {@code cQ}, {@code cw}, {@code cT}, {@code cR}, {@code bm},
 * {@code br}, {@code c2}, {@code cn}, {@code cU}). Registered under nine {@code player_*} entity types.
 */
public class PlayerNpcEntity extends BaseNpcEntity {
    public PlayerNpcEntity(EntityType<? extends PlayerNpcEntity> entityType, Level level) {
        super(entityType, level);
    }
}
