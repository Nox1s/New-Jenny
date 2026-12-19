package com.schnurritv.sexmod.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

/**
 * Port of old {@code m} ({@code sexmod:dragon_staff}).
 * The old item intentionally fails its own right-click use; interaction overrides are added later.
 */
public class DragonStaffItem extends Item {
    public DragonStaffItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        return InteractionResult.FAIL;
    }
}
