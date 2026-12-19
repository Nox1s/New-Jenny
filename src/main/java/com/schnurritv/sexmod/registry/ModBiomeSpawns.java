package com.schnurritv.sexmod.registry;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biomes;

/**
 * Port of the two biome spawn entries at the end of old {@code r.java}:
 * slime NPCs in swamp biomes (weight 10, 1 per group) and bee NPCs in forest biomes
 * (weight 5, 1 per group). Removed 1.12.2 hill variants are mapped to their closest
 * modern biome counterparts.
 */
public final class ModBiomeSpawns {
    private ModBiomeSpawns() {
    }

    public static void initialize() {
        BiomeModifications.addSpawn(
                BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.MANGROVE_SWAMP),
                MobCategory.CREATURE,
                ModEntities.SLIME,
                10, 1, 1);

        BiomeModifications.addSpawn(
                BiomeSelectors.includeByKey(Biomes.FOREST, Biomes.WINDSWEPT_FOREST),
                MobCategory.CREATURE,
                ModEntities.BEE,
                5, 1, 1);
    }
}
