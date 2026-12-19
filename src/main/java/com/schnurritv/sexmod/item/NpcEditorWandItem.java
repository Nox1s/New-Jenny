package com.schnurritv.sexmod.item;

import com.schnurritv.sexmod.entity.BaseNpcEntity;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/**
 * Port of old {@code ag} ({@code sexmod:npc_editor_wand}).
 * Full model-code copy/cycle behavior will be restored together with the NPC data layer.
 */
public class NpcEditorWandItem extends Item {
    public NpcEditorWandItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
        if (!(target instanceof BaseNpcEntity npc)) {
            return InteractionResult.PASS;
        }
        if (!player.level().isClientSide()) {
            npc.cycleAction();
            String modelCode = npc.getModelCode().isEmpty() ? "-" : npc.getModelCode();
            player.sendSystemMessage(
                    Component.translatable(
                            "message.sexmod.npc_editor_wand.selected",
                            target.getType().getDescription(),
                            modelCode,
                            npc.getAction()
                    )
            );
        }
        return InteractionResult.SUCCESS;
    }
}
