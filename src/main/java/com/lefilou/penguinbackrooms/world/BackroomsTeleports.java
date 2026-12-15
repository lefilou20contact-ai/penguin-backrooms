package com.lefilou.penguinbackrooms.world;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;

public final class BackroomsTeleports {
	private static final int SEARCH_RANGE = 32;

	public static Vec3 findSafeTarget(ServerLevel level, BlockPos start) {
		int top = Math.min(start.getY() + SEARCH_RANGE, level.getMaxY() - 2);
		int bottom = Math.max(start.getY() - SEARCH_RANGE, level.getMinY() + 1);

		for (int y = start.getY(); y <= top; y++) {
			BlockPos pos = new BlockPos(start.getX(), y, start.getZ());
			if (isSafe(level, pos)) {
				return centerAbove(pos);
			}
		}
		for (int y = start.getY() - 1; y >= bottom; y--) {
			BlockPos pos = new BlockPos(start.getX(), y, start.getZ());
			if (isSafe(level, pos)) {
				return centerAbove(pos);
			}
		}
		return new Vec3(start.getX() + 0.5, Math.clamp(start.getY(), level.getMinY() + 1, level.getMaxY() - 1) + 0.1, start.getZ() + 0.5);
	}

	private static boolean isSafe(ServerLevel level, BlockPos pos) {
		return level.getBlockState(pos).getCollisionShape(level, pos).isEmpty()
				&& level.getBlockState(pos.above()).getCollisionShape(level, pos.above()).isEmpty()
				&& !level.getBlockState(pos.below()).getCollisionShape(level, pos.below()).isEmpty();
	}

	private static Vec3 centerAbove(BlockPos pos) {
		return new Vec3(pos.getX() + 0.5, pos.getY() + 0.1, pos.getZ() + 0.5);
	}

	private BackroomsTeleports() {
	}
}
