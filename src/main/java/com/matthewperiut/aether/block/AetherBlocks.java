package com.matthewperiut.aether.block;

import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.modificationstation.stationapi.api.bonemeal.BonemealAPI;
import net.modificationstation.stationapi.api.event.registry.BlockRegistryEvent;
import net.modificationstation.stationapi.api.template.block.TemplateBlock;

import static com.matthewperiut.aether.Aether.NAMESPACE;

public class AetherBlocks {

    public static Block Portal;
    public static Block Dirt;
    public static Block Grass;
    public static Block Quicksoil;
    public static Block Holystone;
    public static Block Icestone;
    public static Block Aercloud;
    public static Block Aerogel;
    public static Block Log;
    public static Block Plank;
    public static Block SkyrootLeaves;
    public static Block GoldenOakLeaves;
    public static Block SkyrootSapling;
    public static Block GoldenOakSapling;
    public static Block AmbrosiumOre;
    public static Block AmbrosiumTorch;
    public static Block BurntTorch;
    public static Block ZaniteOre;
    public static Block GravititeOre;
    public static Block EnchantedGravitite;
    public static Block Enchanter;
    public static Block Incubator;
    public static Block Trap;
    public static Block ChestMimic;
    public static Block TreasureChest;
    public static Block DungeonStone;
    public static Block LightDungeonStone;
    public static Block LockedDungeonStone;
    public static Block LockedLightDungeonStone;
    public static Block Pillar;
    public static Block ZaniteBlock;
    public static Block QuicksoilGlass;
    public static Block Freezer;
    public static Block WhiteFlower;
    public static Block PurpleFlower;
    public static Block Bed;
    public static Block Chest;

    public static boolean isGood(int id, int meta) {
        return id == 0 || id == Aercloud.id;
    }

    public static boolean isEarth(int id, int meta) {
        return id == Dirt.id || id == Grass.id || id == Holystone.id && meta <= 1;
    }

    @EventListener
    public void registerBlocks(BlockRegistryEvent event) {
        Portal = (new AetherPortal(NAMESPACE.id("aether_portal"))).setHardness(-1.0F).setResistance(6000000.0F);
        Dirt = (new AetherDirt(NAMESPACE.id("aether_dirt"))).setHardness(0.2F).setSoundGroup(Block.GRAVEL_SOUND_GROUP);
        Grass = (new AetherGrass(NAMESPACE.id("aether_grass"))).setHardness(0.2F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        Quicksoil = (new Quicksoil(NAMESPACE.id("quicksoil"))).setHardness(0.5F).setSoundGroup(Block.SAND_SOUND_GROUP);
        QuicksoilGlass = (new QuicksoilGlass(NAMESPACE.id("quicksoil_glass"))).setLuminance(0.7375F).setHardness(0.2F).setOpacity(0).setSoundGroup(Block.GLASS_SOUND_GROUP);
        Holystone = (new Holystone(NAMESPACE.id("holystone"))).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP);
        Icestone = (new Icestone(NAMESPACE.id("icestone"))).setHardness(3.0F).setSoundGroup(Block.GLASS_SOUND_GROUP);
        WhiteFlower = (new AetherFlower(NAMESPACE.id("white_flower"))).setHardness(0.0F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        PurpleFlower = (new AetherFlower(NAMESPACE.id("purple_flower"))).setHardness(0.0F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        Aercloud = (new Aercloud(NAMESPACE.id("aercloud"))).setHardness(0.2F).setOpacity(3).setSoundGroup(Block.WOOL_SOUND_GROUP);
        Aerogel = (new Aerogel(NAMESPACE.id("aerogel"))).setHardness(1.0F).setResistance(2000.0F).setOpacity(3).setSoundGroup(Block.STONE_SOUND_GROUP);
        Log = (new AetherLog(NAMESPACE.id("skyroot_log"))).setHardness(2.0F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        Plank = (new TemplateBlock(NAMESPACE.id("skyroot_planks"), Material.WOOD)).setHardness(2.0F).setResistance(5.0F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        SkyrootLeaves = (new AetherLeaves(NAMESPACE.id("skyroot_leaves"), false)).setHardness(0.2F).setOpacity(1).setSoundGroup(Block.DIRT_SOUND_GROUP);
        GoldenOakLeaves = (new AetherLeaves(NAMESPACE.id("golden_leaves"), true)).setHardness(0.2F).setOpacity(1).setSoundGroup(Block.DIRT_SOUND_GROUP);
        SkyrootSapling = (new AetherSapling(NAMESPACE.id("skyroot_sapling"), false)).setHardness(0.0F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        GoldenOakSapling = (new AetherSapling(NAMESPACE.id("golden_oak_sapling"), true)).setHardness(0.0F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        AmbrosiumOre = (new AmbrosiumOre(NAMESPACE.id("ambrosium_ore"))).setHardness(3.0F).setResistance(5.0F).setSoundGroup(Block.STONE_SOUND_GROUP);
        AmbrosiumTorch = (new AmbrosiumTorch(NAMESPACE.id("ambrosium_torch"))).setLuminance(0.9375F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        BurntTorch = (new BurntTorch(NAMESPACE.id("burnt_torch"))).setSoundGroup(Block.WOOD_SOUND_GROUP);
        ZaniteOre = (new ZaniteOre(NAMESPACE.id("zanite_ore"))).setHardness(3.0F).setSoundGroup(Block.STONE_SOUND_GROUP);
        ZaniteBlock = (new TemplateBlock(NAMESPACE.id("zanite_block"), Material.STONE)).setHardness(3.0F).setSoundGroup(Block.STONE_SOUND_GROUP);
        GravititeOre = (new BlockFloating(NAMESPACE.id("gravitite_ore"), false)).setHardness(5.0F).setSoundGroup(Block.STONE_SOUND_GROUP);
        EnchantedGravitite = (new BlockFloating(NAMESPACE.id("enchanted_gravitite"), true)).setHardness(5.0F).setSoundGroup(Block.STONE_SOUND_GROUP);
        DungeonStone = (new DungeonBlock(NAMESPACE.id("dungeon_stone"))).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP);
        LightDungeonStone = (new DungeonBlock(NAMESPACE.id("light_dungeon_stone"))).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP).setLuminance(0.75F);
        LockedDungeonStone = (new DungeonBlock(NAMESPACE.id("locked_dungeon_stone"))).setHardness(-1.0F).setResistance(1000000.0F).setSoundGroup(Block.STONE_SOUND_GROUP);
        LockedLightDungeonStone = (new DungeonBlock(NAMESPACE.id("light_locked_dungeon_stone"))).setHardness(-1.0F).setResistance(1000000.0F).setSoundGroup(Block.STONE_SOUND_GROUP).setLuminance(0.5F);
        Trap = (new Trap(NAMESPACE.id("trap"))).setHardness(-1.0F).setResistance(1000000.0F).setSoundGroup(Block.STONE_SOUND_GROUP);
        Pillar = (new Pillar(NAMESPACE.id("pillar"))).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP);
        Freezer = (new Freezer(NAMESPACE.id("freezer"))).setHardness(2.5F).setSoundGroup(Block.STONE_SOUND_GROUP);
        Incubator = (new Incubator(NAMESPACE.id("incubator"))).setHardness(2.0F);
        Enchanter = (new Enchanter(NAMESPACE.id("enchanter"))).setHardness(2.0F);
        TreasureChest = (new TreasureChest(NAMESPACE.id("treasure_chest"))).setHardness(-1.0F).setSoundGroup(Block.STONE_SOUND_GROUP);
        Chest = (new AetherChest(NAMESPACE.id("aether_chest")).setHardness(2.5f).setSoundGroup(Block.WOOD_SOUND_GROUP).ignoreMetaUpdates());
        ChestMimic = (new MimicBlock(NAMESPACE.id("mimic"))).setHardness(2.0F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        Bed = (new AetherBed(NAMESPACE.id("aether_bed"))).setHardness(0.2F).disableTrackingStatistics().ignoreMetaUpdates();

        BonemealAPI.addPlant(Grass.getDefaultState(), WhiteFlower.getDefaultState(), 1);
        BonemealAPI.addPlant(Grass.getDefaultState(), PurpleFlower.getDefaultState(), 1);
    }
}

