package com.schnurritv.sexmod.registry;

import com.schnurritv.sexmod.SexMod;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public final class ModCreativeTabs {
    public static final ResourceKey<CreativeModeTab> MAIN_KEY =
            ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(SexMod.MOD_ID, "main"));

    public static final CreativeModeTab MAIN = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            MAIN_KEY,
            FabricCreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.sexmod.main"))
                    .icon(() -> new ItemStack(ModItems.NPC_EDITOR_WAND))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.NPC_EDITOR_WAND);
                        output.accept(ModItems.TRIBE_EGG);
                        output.accept(ModItems.KOBOLD_EGG_ITEM);
                        output.accept(ModItems.DRAGON_STAFF);
                        output.accept(ModItems.ALLIES_LAMP);
                        output.accept(ModItems.LUNA_ROD);
                        output.accept(ModItems.ITEM_MAP_SECRET);
                    })
                    .build()
    );

    private ModCreativeTabs() {
    }

    public static void initialize() {
    }
}
