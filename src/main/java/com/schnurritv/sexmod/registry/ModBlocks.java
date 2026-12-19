package com.schnurritv.sexmod.registry;

import com.schnurritv.sexmod.SexMod;
import com.schnurritv.sexmod.block.NonSpreadingFireBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class ModBlocks {
    public static final ResourceKey<Block> FIRE_KEY =
            ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(SexMod.MOD_ID, "fire"));

    public static final Block FIRE = Registry.register(
            BuiltInRegistries.BLOCK,
            FIRE_KEY,
            new NonSpreadingFireBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.FIRE).setId(FIRE_KEY))
    );

    private ModBlocks() {
    }

    public static void initialize() {
    }
}
