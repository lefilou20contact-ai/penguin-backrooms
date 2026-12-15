package com.lefilou.penguinbackrooms.registry;

import com.lefilou.penguinbackrooms.PenguinBackrooms;
import com.lefilou.penguinbackrooms.world.BackroomsMazeFeature;
import com.lefilou.penguinbackrooms.world.MallFeature;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public final class ModFeatures {
	public static void init() {
		Registry.register(BuiltInRegistries.FEATURE_TYPE, PenguinBackrooms.id("mall"), MallFeature.CODEC);
		Registry.register(BuiltInRegistries.FEATURE_TYPE, PenguinBackrooms.id("maze"), BackroomsMazeFeature.CODEC);
	}

	private ModFeatures() {
	}
}
