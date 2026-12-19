package com.schnurritv.sexmod.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.function.Consumer;

/**
 * Port of old {@code K} ({@code sexmod:allies_lamp}).
 * Uses custom data key {@code sexmodUses} exactly like the old NBT implementation.
 */
public class AlliesLampItem extends Item {
    public static final int MAX_USES = 3;
    public static final String USES_KEY = "sexmodUses";

    public AlliesLampItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag flag) {
        CustomData data = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY);
        int uses = data.copyTag().getIntOr(USES_KEY, 0);
        int remaining = MAX_USES - uses;
        if (remaining == 0) {
            tooltip.accept(Component.literal("no wishes left"));
        } else if (remaining == 1) {
            tooltip.accept(Component.literal("1 wish left"));
        } else if (remaining == 2) {
            tooltip.accept(Component.literal("2 wishes left"));
        }
    }
}
