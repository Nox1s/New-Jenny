package com.schnurritv.sexmod.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Port of old {@code ai} ({@code sexmod:tribe_egg}).
 * Raycasts up to 5 blocks like the old item and consumes one egg unless in creative.
 * Actual tribe generation (old {@code bK}) is not ported yet; a message tells the player so.
 */
public class TribeEggItem extends Item {
    private static final double REACH = 5.0;

    public TribeEggItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        Vec3 from = player.getEyePosition(0.0F);
        Vec3 to = from.add(player.getViewVector(0.0F).scale(REACH));
        BlockHitResult hit = level.clip(new ClipContext(
                from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
        if (hit.getType() == HitResult.Type.MISS) {
            return InteractionResult.FAIL;
        }

        if (!level.isClientSide()) {
            if (!player.isCreative()) {
                stack.shrink(1);
            }
            player.sendOverlayMessage(Component.translatable("message.sexmod.tribe_egg.pending"));
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        if (player == null) {
            return InteractionResult.PASS;
        }
        return this.use(context.getLevel(), player, context.getHand());
    }
}
