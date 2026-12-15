package com.lefilou.penguinbackrooms.world;

import com.lefilou.penguinbackrooms.registry.ModBlocks;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;

import com.mojang.serialization.MapCodec;

public class MallFeature implements Feature {
	public static final MapCodec<MallFeature> CODEC = MapCodec.unit(new MallFeature());

	private static final int WIDTH = 11;
	private static final int DEPTH = 13;
	private static final int HEIGHT = 5;

	@Override
	public MapCodec<? extends Feature> codec() {
		return CODEC;
	}

	@Override
	public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
		BlockState concrete = ModBlocks.BETON_MAGASIN.defaultBlockState();
		BlockState light = ModBlocks.LUMINAIRE.defaultBlockState();
		BlockState portal = ModBlocks.PORTAIL_BACKROOMS.defaultBlockState();
		BlockState darkWall = ModBlocks.PAPIER_PEINT_SOMBRE.defaultBlockState();

		int baseY = origin.getY() - 1;
		int minX = origin.getX() - WIDTH / 2;
		int minZ = origin.getZ() - DEPTH / 2;

		for (int x = 0; x < WIDTH; x++) {
			for (int z = 0; z < DEPTH; z++) {
				setBlock(level, new BlockPos(minX + x, baseY, minZ + z), concrete);
				for (int y = 1; y <= HEIGHT; y++) {
					boolean edgeX = x == 0 || x == WIDTH - 1;
					boolean edgeZ = z == 0 || z == DEPTH - 1;
					if (!edgeX && !edgeZ) {
						continue;
					}
					boolean door = z == 0 && x == WIDTH / 2 && y <= 2;
					if (door) {
						continue;
					}
					BlockState state = concrete;
					if (y == HEIGHT && (x + z) % 4 == 0) {
						state = light;
					}
					setBlock(level, new BlockPos(minX + x, baseY + y, minZ + z), state);
				}
				setBlock(level, new BlockPos(minX + x, baseY + HEIGHT + 1, minZ + z), concrete);
			}
		}

		int portalX = minX + WIDTH / 2;
		int portalZ = minZ + DEPTH - 3;
		for (int dy = 1; dy <= 3; dy++) {
			for (int dx = -1; dx <= 0; dx++) {
				setBlock(level, new BlockPos(portalX + dx, baseY + dy, portalZ), portal);
			}
		}
		for (int dx = -2; dx <= 1; dx++) {
			for (int dy = 1; dy <= 4; dy++) {
				boolean frame = dy == 4 || dx == -2 || dx == 1 || dy == 1 && (dx == -2 || dx == 1);
				if (frame) {
					setBlock(level, new BlockPos(portalX + dx, baseY + dy, portalZ), darkWall);
				}
			}
		}

		setBlock(level, new BlockPos(minX + 2, baseY + 1, minZ + 2), ModBlocks.PAPIER_PEINT.defaultBlockState());
		setBlock(level, new BlockPos(minX + WIDTH - 3, baseY + 1, minZ + DEPTH - 3), ModBlocks.MOQUETTE_HUMIDE.defaultBlockState());
		return true;
	}

	private static void setBlock(WorldGenLevel level, BlockPos pos, BlockState state) {
		if (level.isInsideBuildHeight(pos)) {
			level.setBlock(pos, state, 2);
		}
	}
}
