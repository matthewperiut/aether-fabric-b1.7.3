package com.matthewperiut.aether.gen.biome;

import com.matthewperiut.aether.entity.living.*;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.EntitySpawnGroup;
import net.minecraft.world.gen.feature.Feature;

import java.util.Random;

public class AetherBiomes extends Biome {
    public static int raritySwet = 8;
    public static int rarityAechorPlant = 8;
    public static int rarityCockatrice = 3;
    public static int rarityAerwhale = 8;
    public static int rarityZephyr = 5;
    public static int raritySheepuff = 10;
    public static int rarityPhyg = 12;
    public static int rarityMoa = 10;
    public static int rarityFlyingCow = 10;
    public static int rarityWhirly = 8;
    public static int rarityAerbunny = 11;

    @SuppressWarnings("unchecked")
    public AetherBiomes(){
        super();

        this.setName("Aether");
        this.setGrassColor(353825);
        this.setFoliageColor(353825);
        this.setPrecipitation(false);
        this.setSnow(false);

        this.spawnableMonsters.clear();
        this.spawnablePassive.clear();
        this.spawnableWaterCreatures.clear();

        this.spawnablePassive.add(new EntitySpawnGroup(EntitySwet.class, raritySwet));
        this.spawnablePassive.add(new EntitySpawnGroup(EntityAechorPlant.class, rarityAechorPlant));
        this.spawnableMonsters.add(new EntitySpawnGroup(EntityCockatrice.class, rarityCockatrice));
        this.spawnableMonsters.add(new EntitySpawnGroup(EntityAerwhale.class, rarityAerwhale));
        this.spawnableMonsters.add(new EntitySpawnGroup(EntityZephyr.class, rarityZephyr));
        this.spawnablePassive.add(new EntitySpawnGroup(EntitySheepuff.class, raritySheepuff));
        this.spawnablePassive.add(new EntitySpawnGroup(EntityPhyg.class, rarityPhyg));
        this.spawnablePassive.add(new EntitySpawnGroup(EntityMoa.class, rarityMoa));
        this.spawnablePassive.add(new EntitySpawnGroup(EntityFlyingCow.class, rarityFlyingCow));
        this.spawnablePassive.add(new EntitySpawnGroup(EntityWhirly.class, rarityWhirly));
        this.spawnablePassive.add(new EntitySpawnGroup(EntityAerbunny.class, rarityAerbunny));
    }

    @Override
    public Feature getRandomTreeFeature(Random random) {
        return null;
    }

    @Override
    public int getSkyColor(float temperature) {
        return 0xc0c0ff;
    }
}
