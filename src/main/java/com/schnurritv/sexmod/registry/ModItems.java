package com.schnurritv.sexmod.registry;

import com.schnurritv.sexmod.SexMod;
import com.schnurritv.sexmod.item.AlliesLampItem;
import com.schnurritv.sexmod.item.DragonStaffItem;
import com.schnurritv.sexmod.item.KoboldEggItem;
import com.schnurritv.sexmod.item.LunaRodItem;
import com.schnurritv.sexmod.item.NpcEditorWandItem;
import com.schnurritv.sexmod.item.SecretMapItem;
import com.schnurritv.sexmod.item.TribeEggItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import java.util.function.Function;
import java.util.function.UnaryOperator;

public final class ModItems {
    public static final Item NPC_EDITOR_WAND = register("npc_editor_wand", NpcEditorWandItem::new, props -> props.stacksTo(1));
    public static final Item TRIBE_EGG = register("tribe_egg", TribeEggItem::new, props -> props.stacksTo(1));
    public static final Item KOBOLD_EGG_ITEM = register("kobold_egg_item", KoboldEggItem::new, props -> props.stacksTo(1));
    public static final Item DRAGON_STAFF = register("dragon_staff", DragonStaffItem::new, props -> props.stacksTo(1));
    public static final Item ALLIES_LAMP = register("allies_lamp", AlliesLampItem::new, props -> props.stacksTo(1));
    public static final Item LUNA_ROD = register("luna_rod", LunaRodItem::new, props -> props.durability(64).stacksTo(1));
    public static final Item ITEM_MAP_SECRET = register("item_map_secret", SecretMapItem::new, props -> props.stacksTo(1));

    private ModItems() {
    }

    public static void initialize() {
    }

    private static Item register(String name, Function<Item.Properties, Item> factory, UnaryOperator<Item.Properties> customizer) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(SexMod.MOD_ID, name));
        Item.Properties properties = customizer.apply(new Item.Properties().setId(key));
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties));
    }
}
