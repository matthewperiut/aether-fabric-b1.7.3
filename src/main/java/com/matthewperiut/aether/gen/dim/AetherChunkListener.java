package com.matthewperiut.aether.gen.dim;

import com.matthewperiut.aether.block.AetherBlocks;
import com.matthewperiut.aether.gen.feature.dungeons.AetherGenDungeonBronze;
import com.matthewperiut.aether.gen.feature.dungeons.AetherGenDungeonSilver;
import com.matthewperiut.aether.gen.feature.terrain.AetherGenClouds;
import com.matthewperiut.aether.gen.feature.terrain.AetherGenGumdrop;
import com.matthewperiut.aether.gen.feature.terrain.AetherGenMinable;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.world.gen.feature.PlantPatchFeature;
import net.modificationstation.stationapi.api.event.world.gen.WorldGenEvent;

public class AetherChunkListener {
    public static int gumCount;

    @EventListener
    public void populate(WorldGenEvent.ChunkDecoration event) {
        if (event.world.dimension instanceof AetherDimension) populateAether(event);
    }

    public void populateAether (WorldGenEvent.ChunkDecoration event) {
        // Dirt patches
        for (int i = 0; i < 20; ++i) {
            int x = event.x + event.random.nextInt(16);
            int y = event.random.nextInt(128);
            int z = event.z + event.random.nextInt(16);
            (new AetherGenMinable(AetherBlocks.Dirt.id, 32)).generate(event.world, event.random, x, y, z);
        }

        // White flowers
        for (int i = 0; i < 2; ++i) {
            int x = event.x + event.random.nextInt(16) + 8;
            int y = event.random.nextInt(128);
            int z = event.z + event.random.nextInt(16) + 8;
            (new PlantPatchFeature(AetherBlocks.WhiteFlower.id)).generate(event.world, event.random, x, y, z);
        }

        // Purple flowers
        for (int i = 0; i < 2; ++i) {
            if (event.random.nextInt(2) == 0) {
                int x = event.x + event.random.nextInt(16) + 8;
                int y = event.random.nextInt(128);
                int z = event.z + event.random.nextInt(16) + 8;
                (new PlantPatchFeature(AetherBlocks.PurpleFlower.id)).generate(event.world, event.random, x, y, z);
            }
        }

        // Icestone ore
        for (int i = 0; i < 10; ++i) {
            int x = event.x + event.random.nextInt(16);
            int y = event.random.nextInt(128);
            int z = event.z + event.random.nextInt(16);
            (new AetherGenMinable(AetherBlocks.Icestone.id, 32)).generate(event.world, event.random, x, y, z);
        }

        // Ambrosium ore
        for (int i = 0; i < 20; ++i) {
            int x = event.x + event.random.nextInt(16);
            int y = event.random.nextInt(128);
            int z = event.z + event.random.nextInt(16);
            (new AetherGenMinable(AetherBlocks.AmbrosiumOre.id, 16)).generate(event.world, event.random, x, y, z);
        }

        // Zanite ore
        for (int i = 0; i < 15; ++i) {
            int x = event.x + event.random.nextInt(16);
            int y = event.random.nextInt(64);
            int z = event.z + event.random.nextInt(16);
            (new AetherGenMinable(AetherBlocks.ZaniteOre.id, 8)).generate(event.world, event.random, x, y, z);
        }

        // Gravitite ore
        for (int i = 0; i < 8; ++i) {
            int x = event.x + event.random.nextInt(16);
            int y = event.random.nextInt(32);
            int z = event.z + event.random.nextInt(16);
            (new AetherGenMinable(AetherBlocks.GravititeOre.id, 7)).generate(event.world, event.random, x, y, z);
        }

        // Cold clouds (high altitude)
        if (event.random.nextInt(50) == 0) {
            int x = event.x + event.random.nextInt(16);
            int y = event.random.nextInt(32) + 96;
            int z = event.z + event.random.nextInt(16);
            (new AetherGenClouds(AetherBlocks.Aercloud.id, 2, 4, false)).generate(event.world, event.random, x, y, z);
        }

        // Blue clouds (mid altitude)
        if (event.random.nextInt(13) == 0) {
            int x = event.x + event.random.nextInt(16);
            int y = event.random.nextInt(64) + 32;
            int z = event.z + event.random.nextInt(16);
            (new AetherGenClouds(AetherBlocks.Aercloud.id, 1, 8, false)).generate(event.world, event.random, x, y, z);
        }

        // Regular clouds
        if (event.random.nextInt(7) == 0) {
            int x = event.x + event.random.nextInt(16);
            int y = event.random.nextInt(64) + 32;
            int z = event.z + event.random.nextInt(16);
            (new AetherGenClouds(AetherBlocks.Aercloud.id, 0, 16, false)).generate(event.world, event.random, x, y, z);
        }

        // Golden clouds (low altitude, dense)
        if (event.random.nextInt(50) == 0) {
            int x = event.x + event.random.nextInt(16);
            int y = event.random.nextInt(32);
            int z = event.z + event.random.nextInt(16);
            (new AetherGenClouds(AetherBlocks.Aercloud.id, 0, 64, true)).generate(event.world, event.random, x, y, z);
        }

        // Bronze dungeons
        for (int i = 0; i < 2; ++i) {
            int x = event.x + event.random.nextInt(16);
            int y = 32 + event.random.nextInt(64);
            int z = event.z + event.random.nextInt(16);
            (new AetherGenDungeonBronze(AetherBlocks.LockedDungeonStone.id, AetherBlocks.LockedLightDungeonStone.id, AetherBlocks.DungeonStone.id, AetherBlocks.LightDungeonStone.id, AetherBlocks.Holystone.id, 2, AetherBlocks.Holystone.id, 0, 16)).generate(event.world, event.random, x, y, z);
        }

        // Silver dungeon (rare)
        if (event.random.nextInt(500) == 0) {
            int x = event.x + event.random.nextInt(16);
            int y = event.random.nextInt(32) + 64;
            int z = event.z + event.random.nextInt(16);
            (new AetherGenDungeonSilver(AetherBlocks.LockedDungeonStone.id, AetherBlocks.LockedLightDungeonStone.id, AetherBlocks.DungeonStone.id, AetherBlocks.LightDungeonStone.id, AetherBlocks.Holystone.id, 2, AetherBlocks.Holystone.id, 0, AetherBlocks.Pillar.id)).generate(event.world, event.random, x, y, z);
        }

        // Gold dungeon (very rare, cooldown-gated)
        if (gumCount < 800) {
            gumCount++;
        } else if (event.random.nextInt(32) == 0) {
            int x = event.x + event.random.nextInt(16) + 8;
            int y = event.random.nextInt(64) + 32;
            int z = event.z + event.random.nextInt(16) + 8;
            boolean generated = (new AetherGenGumdrop()).generate(event.world, event.random, x, y, z);
            if (generated) {
                gumCount = 0;
            }
        }
    }
}