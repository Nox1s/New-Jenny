package com.schnurritv.sexmod.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Port of the old Forge {@code S} block ({@code sexmod:fire}):
 * a fire block that never spreads or burns out.
 */
public class NonSpreadingFireBlock extends FireBlock {
    public NonSpreadingFireBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        // Intentionally empty: old block disabled fire ticking/spreading.
    }
}
