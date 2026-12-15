package com.lefilou.penguinbackrooms;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.Level;

public final class BackroomsDimensions {
	public static final ResourceKey<Level> LEVEL_0 = ResourceKey.create(Registries.DIMENSION, PenguinBackrooms.id("level_0"));

	private BackroomsDimensions() {
	}
}
