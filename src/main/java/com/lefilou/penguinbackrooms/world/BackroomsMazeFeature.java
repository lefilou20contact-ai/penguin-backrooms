package com.lefilou.penguinbackrooms.world;

import com.lefilou.penguinbackrooms.registry.ModBlocks;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;

import com.mojang.serialization.MapCodec;

public class BackroomsMazeFeature implements Feature {
	public static final MapCodec<BackroomsMazeFeature> CODEC = MapCodec.unit(new BackroomsMazeFeature());

	private static final int CELL_SIZE = 4;
	private static final int WALL_TOP = 4;

	@Override
	public MapCodec<? extends Feature> codec() {
		return CODEC;
	}

	@Override
	public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
		int baseY = origin.getY() - 1;
		if (baseY < 0) {
			return false;
		}

		int minX = (origin.getX() >> 4) << 4;
		int minZ = (origin.getZ() >> 4) << 4;

		BlockState wallpaper = ModBlocks.PAPIER_PEINT.defaultBlockState();
		BlockState darkWallpaper = ModBlocks.PAPIER_PEINT_SOMBRE.defaultBlockState();
		BlockState ceiling = ModBlocks.DALLE_PLAFOND.defaultBlockState();
		BlockState light = ModBlocks.LUMINAIRE.defaultBlockState();

		for (int dx = 0; dx < 16; dx++) {
			for (int dz = 0; dz < 16; dz++) {
				int x = minX + dx;
				int z = minZ + dz;
				int cellX = Math.floorDiv(x, CELL_SIZE);
				int cellZ = Math.floorDiv(z, CELL_SIZE);
				boolean wall = isWall(cellX, cellZ);

				if (wall) {
					BlockState state = isDark(cellX, cellZ) ? darkWallpaper : wallpaper;
					for (int y = 1; y <= WALL_TOP; y++) {
						setBlock(level, new BlockPos(x, baseY + y, z), state);
					}
				}

				if (!wall && isLight(cellX, cellZ)) {
					setBlock(level, new BlockPos(x, baseY + WALL_TOP + 1, z), light);
				} else {
					setBlock(level, new BlockPos(x, baseY + WALL_TOP + 1, z), ceiling);
				}
			}
		}
		return true;
	}

	static boolean isWall(int cellX, int cellZ) {
		long hash = cellX * 341873128712L + cellZ * 132897987541L;
		hash = hash * 6364136223846793005L + 1442695040888963407L;
		int value = (int) ((hash >>> 33) & 0xFFFF);
		return value % 100 < 42;
	}

	private static boolean isDark(int cellX, int cellZ) {
		return cellValue(cellX * 7 + 3, cellZ * 13 + 1) % 100 < 12;
	}

	private static boolean isLight(int cellX, int cellZ) {
		return cellValue(cellX, cellZ) % 4 == 0;
	}

	private static int cellValue(int cellX, int cellZ) {
		long hash = cellX * 506832829L + cellZ * 917620579L;
		hash = hash * 6364136223846793005L + 1442695040888963407L;
		return (int) ((hash >>> 33) & 0xFFFF);
	}

	private static void setBlock(WorldGenLevel level, BlockPos pos, BlockState state) {
		if (level.isInsideBuildHeight(pos)) {
			level.setBlock(pos, state, 2);
		}
	}
}
