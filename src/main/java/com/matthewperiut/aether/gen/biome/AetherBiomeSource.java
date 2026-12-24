package com.matthewperiut.aether.gen.biome;

import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.BiomeSource;

public class AetherBiomeSource extends BiomeSource {

    private final Biome AETHER = new AetherBiomes();

    public AetherBiomeSource(World world) {
        super(world);
    }

    @Override
    public Biome[] getBiomesInArea(Biome[] biomes, int x, int z, int width, int depth) {
        int totalSize = width * depth;
        biomes = new Biome[totalSize];
        this.temperatureMap = new double[totalSize];
        this.downfallMap = new double[totalSize];

        for (int i = 0; i < biomes.length; i++) {
            biomes[i] = AETHER;
            temperatureMap[i] = 0.0;
            downfallMap[i] = 0.0;
        }

        return biomes;
    }
}
