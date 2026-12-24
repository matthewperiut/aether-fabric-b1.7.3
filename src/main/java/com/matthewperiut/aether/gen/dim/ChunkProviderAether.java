package com.matthewperiut.aether.gen.dim;

import com.matthewperiut.aether.block.AetherBlocks;
import com.matthewperiut.aether.gen.feature.terrain.AetherGenGoldenOak;
import com.matthewperiut.aether.gen.feature.terrain.AetherGenLiquids;
import com.matthewperiut.aether.gen.feature.terrain.AetherGenQuicksoil;
import com.matthewperiut.aether.gen.feature.terrain.AetherGenSkyroot;
import net.minecraft.block.Block;
import net.minecraft.block.SandBlock;
import net.minecraft.client.gui.screen.LoadingDisplay;
import net.minecraft.util.math.noise.OctavePerlinNoiseSampler;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSource;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.LakeFeature;
import net.modificationstation.stationapi.api.block.BlockState;
import net.modificationstation.stationapi.impl.world.chunk.ChunkSection;
import net.modificationstation.stationapi.impl.world.chunk.FlattenedChunk;

import java.util.Random;

public class ChunkProviderAether implements ChunkSource {
    private final Random random;
    private final OctavePerlinNoiseSampler minLimitPerlinNoise;
    private final OctavePerlinNoiseSampler maxLimitPerlinNoise;
    private final OctavePerlinNoiseSampler perlinNoise1;
    private final OctavePerlinNoiseSampler perlinNoise2;
    private final World world;
    public OctavePerlinNoiseSampler forestNoise;

    // Noise buffers
    double[] minLimitPerlinNoiseBuffer;
    double[] maxLimitPerlinNoiseBuffer;
    double[] depthNoiseBuffer;

    private double[] heightMap;
    private double[] depthBuffer = new double[256];


    BlockState airBlock = Block.BLOCKS[0].getDefaultState();
    BlockState fillerBlock = AetherBlocks.Dirt.getDefaultState();
    BlockState stoneBlock = AetherBlocks.Holystone.getDefaultState();
    BlockState grassBlock = AetherBlocks.Grass.getDefaultState();
    BlockState dirtBlock = AetherBlocks.Dirt.getDefaultState();

    public ChunkProviderAether(World world, long seed) {
        this.world = world;
        this.random = new Random(seed);
        this.minLimitPerlinNoise = new OctavePerlinNoiseSampler(random, 16);
        this.maxLimitPerlinNoise = new OctavePerlinNoiseSampler(random, 16);
        this.perlinNoise1 = new OctavePerlinNoiseSampler(random, 8);
        this.perlinNoise2 = new OctavePerlinNoiseSampler(random, 4);
        this.forestNoise = new OctavePerlinNoiseSampler(random, 8);
    }

    public void buildTerrain(int chunkX, int chunkZ, FlattenedChunk chunk) {
        heightMap = generateHeightMap(heightMap, chunkX << 1, chunkZ << 1);

        for (int xSection = 0; xSection < 2; ++xSection) {
            for (int zSection = 0; zSection < 2; ++zSection) {
                for (int yChunk = 0; yChunk < 32; ++yChunk) {
                    int baseIdx00 = (xSection * 3 + zSection) * 33 + yChunk;
                    int baseIdx01 = (xSection * 3 + (zSection + 1)) * 33 + yChunk;
                    int baseIdx10 = ((xSection + 1) * 3 + zSection) * 33 + yChunk;
                    int baseIdx11 = ((xSection + 1) * 3 + (zSection + 1)) * 33 + yChunk;
                    double d00 = heightMap[baseIdx00];
                    double d01 = heightMap[baseIdx01];
                    double d10 = heightMap[baseIdx10];
                    double d11 = heightMap[baseIdx11];
                    double yDelta00 = (heightMap[baseIdx00 + 1] - d00) * 0.25;
                    double yDelta01 = (heightMap[baseIdx01 + 1] - d01) * 0.25;
                    double yDelta10 = (heightMap[baseIdx10 + 1] - d10) * 0.25;
                    double yDelta11 = (heightMap[baseIdx11 + 1] - d11) * 0.25;

                    for (int ySubChunk = 0; ySubChunk < 4; ++ySubChunk) {
                        double density0 = d00;
                        double density1 = d01;

                        int y = (yChunk << 2) + ySubChunk;
                        var section = chunk.getOrCreateSection(y, false);

                        for (int xSubChunk = 0; xSubChunk < 8; ++xSubChunk) {
                            double density = density0;
                            int x = xSubChunk + (xSection << 3);

                            for (int zSubChunk = 0; zSubChunk < 8; ++zSubChunk) {
                                if (density > 0.0) {
                                    int z = zSubChunk + (zSection << 3);

                                    if (section != null) {
                                        section.setBlockState(x, y & 15, z, stoneBlock);
                                    }
                                }

                                density += (density1 - density0) * 0.125;
                            }

                            density0 += (d10 - d00) * 0.125;
                            density1 += (d11 - d01) * 0.125;
                        }

                        d00 += yDelta00;
                        d01 += yDelta01;
                        d10 += yDelta10;
                        d11 += yDelta11;
                    }
                }
            }
        }
    }

    // Build the surface layers (grass, dirt, etc.)
    public void buildSurfaces(int chunkX, int chunkZ, FlattenedChunk chunk) {
        depthBuffer = perlinNoise2.create(depthBuffer, chunkX << 4, chunkZ << 4, 0.0, 16, 16, 1, 0.0625, 0.0625, 0.0625);

        var sections = new Object[8];
        for (int yCoord = 0; yCoord < 128; yCoord += 16) {
            sections[yCoord >> 4] = chunk.getOrCreateSection(yCoord, false);
        }

        for (int x = 0; x < 16; ++x) {
            for (int z = 0; z < 16; ++z) {
                int surfaceDepth = (int) (depthBuffer[x + z * 16] / 3.0 + 3.0 + random.nextDouble() * 0.25);
                int runDepth = -1;

                for (int y = 127; y >= 0; --y) {
                    var section = (ChunkSection) sections[y >> 4];
                    if (section == null) continue;

                    int ChunkHeight = y & 15;
                    BlockState currentBlock = section.getBlockState(z, ChunkHeight, x);

                    if (currentBlock == airBlock) {
                        runDepth = -1;
                    } else if (currentBlock == stoneBlock) {
                        if (runDepth == -1) {
                            runDepth = surfaceDepth;

                            BlockState topBlock = (surfaceDepth <= 0) ? null : grassBlock;
                            fillerBlock = (surfaceDepth <= 0) ? stoneBlock : dirtBlock;

                            if (topBlock != null && topBlock != currentBlock) {
                                section.setBlockState(z, ChunkHeight, x, topBlock);
                            }
                        } else if (runDepth > 0) {
                            --runDepth;
                            if (fillerBlock != currentBlock) {
                                section.setBlockState(z, ChunkHeight, x, fillerBlock);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public boolean isChunkLoaded(int x, int z) {
        return false;
    }

    public Chunk loadChunk(int chunkX, int chunkZ) {
        return getChunk(chunkX, chunkZ);
    }

    public Chunk getChunk(int chunkX, int chunkZ) {
        random.setSeed((chunkX * 341873128712L) ^ (chunkZ * 132897987541L));

        // Create FlattenedChunk directly instead of using byte array
        FlattenedChunk chunk = new FlattenedChunk(world, chunkX, chunkZ);

        // Generate terrain directly into FlattenedChunk
        buildTerrain(chunkX, chunkZ, chunk);
        buildSurfaces(chunkX, chunkZ, chunk);
        chunk.populateHeightMap();
        return chunk;
    }

    public void decorate(ChunkSource chunkSource, int chunkX, int chunkZ) {
        SandBlock.fallInstantly = true;
        int worldX = chunkX << 4;
        int worldZ = chunkZ << 4;
        random.setSeed(world.getSeed());
        long seedModifier1 = random.nextLong() | 1L;
        long seedModifier2 = random.nextLong() | 1L;
        random.setSeed((long) chunkX * seedModifier1 + (long) chunkZ * seedModifier2 ^ world.getSeed());
        double treeNoiseScale = 0.5;

        // Water lakes
        if (random.nextInt(4) == 0) {
            int x = worldX + random.nextInt(16) + 8;
            int y = random.nextInt(128);
            int z = worldZ + random.nextInt(16) + 8;
            (new LakeFeature(Block.WATER.id)).generate(world, random, x, y, z);
        }

        // Quicksoil patches
        if (random.nextInt(5) == 0) {
            for (int x = worldX; x < worldX + 16; ++x) {
                for (int z = worldZ; z < worldZ + 16; ++z) {
                    for (int y = 0; y < 48; ++y) {
                        if (world.getBlockId(x, y, z) == 0 && world.getBlockId(x, y + 1, z) == AetherBlocks.Grass.id && world.getBlockId(x, y + 2, z) == 0) {
                            (new AetherGenQuicksoil(AetherBlocks.Quicksoil.id)).generate(world, random, x, y, z);
                            y = 128;
                        }
                    }
                }
            }
        }

        // Tree generation
        int treeCount = (int) ((forestNoise.sample((double) worldX * treeNoiseScale, (double) worldZ * treeNoiseScale) / 8.0 + random.nextDouble() * 4.0 + 4.0) / 3.0);
        int extraTrees = 0;
        if (random.nextInt(10) == 0) {
            ++extraTrees;
        }

        extraTrees += treeCount;

        for (int i = 0; i < extraTrees; ++i) {
            int x = worldX + random.nextInt(16) + 8;
            int z = worldZ + random.nextInt(16) + 8;
            Feature treeGenerator = random.nextInt(100) == 0 ? new AetherGenGoldenOak() : new AetherGenSkyroot();
            treeGenerator.prepare(1.0, 1.0, 1.0);
            treeGenerator.generate(world, random, x, world.getTopY(x, z), z);
        }

        // Water springs
        for (int i = 0; i < 50; ++i) {
            int x = worldX + random.nextInt(16) + 8;
            int y = random.nextInt(random.nextInt(120) + 8);
            int z = worldZ + random.nextInt(16) + 8;
            (new AetherGenLiquids(Block.FLOWING_WATER.id)).generate(world, random, x, y, z);
        }

        SandBlock.fallInstantly = false;
    }

    // Generate the heightmap using Perlin noise
    private double[] generateHeightMap(double[] buffer, int xStart, int zStart) {
        if (buffer == null || buffer.length < 297) {
            buffer = new double[297];
        }

        if (depthNoiseBuffer == null) {
            depthNoiseBuffer = new double[297];
            minLimitPerlinNoiseBuffer = new double[297];
            maxLimitPerlinNoiseBuffer = new double[297];
        }

        depthNoiseBuffer = perlinNoise1.create(depthNoiseBuffer, xStart, 0, zStart, 3, 33, 3, 8.55515, 4.277575, 8.55515);
        minLimitPerlinNoiseBuffer = minLimitPerlinNoise.create(minLimitPerlinNoiseBuffer, xStart, 0, zStart, 3, 33, 3, 684.412, 684.412, 684.412);
        maxLimitPerlinNoiseBuffer = maxLimitPerlinNoise.create(maxLimitPerlinNoiseBuffer, xStart, 0, zStart, 3, 33, 3, 684.412, 684.412, 684.412);
        int index = 0;

        for (int x = 0; x < 3; ++x) {
            for (int z = 0; z < 3; ++z) {
                for (int y = 0; y < 33; ++y) {
                    double minLimit = minLimitPerlinNoiseBuffer[index] / 512.0;
                    double maxLimit = maxLimitPerlinNoiseBuffer[index] / 512.0;

                    double depthNoise = Math.max(0.0, Math.min(1.0, (depthNoiseBuffer[index] / 10.0 + 1.0) / 2.0));
                    double density = minLimit + (maxLimit - minLimit) * depthNoise - 8.0;

                    if (y > 1) {
                        double topFade = (y - 1) / 31.0;
                        density -= topFade * (density + 30.0);
                    }

                    if (y < 8) {
                        double bottomFade = (8 - y) / 7.0;
                        density -= bottomFade * (density + 30.0);
                    }

                    buffer[index++] = density;
                }
            }
        }

        return buffer;
    }

    public boolean save(boolean saveEntities, LoadingDisplay display) {
        return true;
    }

    public String getDebugInfo() {
        return "RandomLevelSource";
    }

    public boolean tick() {
        return false;
    }

    public boolean canSave() {
        return true;
    }
}