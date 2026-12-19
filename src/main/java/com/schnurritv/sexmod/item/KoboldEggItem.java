package com.schnurritv.sexmod.item;

import com.schnurritv.sexmod.entity.EyeAndKoboldColor;
import com.schnurritv.sexmod.entity.KoboldEggEntity;
import com.schnurritv.sexmod.registry.ModEntities;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Port of old {@code g} ({@code sexmod:kobold_egg_item}):
 * places a {@link KoboldEggEntity} at the clicked position, copying {@code tribeID}/{@code egg_color}
 * custom data and shrinking the stack by one.
 */
public class KoboldEggItem extends Item {
    public static final String TRIBE_ID_KEY = "tribeID";
    public static final String EGG_COLOR_KEY = "egg_color";

    public KoboldEggItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        if (!(level instanceof ServerLevel serverLevel)) {
            return InteractionResult.SUCCESS;
        }

        ItemStack stack = context.getItemInHand();
        Player player = context.getPlayer();
        Vec3 hit = context.getClickLocation();

        KoboldEggEntity egg = ModEntities.KOBOLD_EGG.create(serverLevel, EntitySpawnReason.SPAWN_ITEM_USE);
        if (egg == null) {
            return InteractionResult.FAIL;
        }

        CustomData customData = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY);
        egg.setTribeId(customData.copyTag().getStringOr(TRIBE_ID_KEY, ""));
        egg.setEggColor(customData.copyTag().getStringOr(EGG_COLOR_KEY, EyeAndKoboldColor.DEFAULT.name()));
        egg.setPos(hit.x, hit.y, hit.z);
        egg.setYRot(player != null ? player.getYRot() : 0.0F);
        serverLevel.addFreshEntity(egg);
        stack.shrink(1);
        return InteractionResult.SUCCESS;
    }
}
