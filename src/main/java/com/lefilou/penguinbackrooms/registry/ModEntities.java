package com.lefilou.penguinbackrooms.registry;

import com.lefilou.penguinbackrooms.PenguinBackrooms;
import com.lefilou.penguinbackrooms.entity.ScreamerPenguinEntity;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public final class ModEntities {
	public static final EntityType<ScreamerPenguinEntity> SCREAMER_PENGUIN = Registry.register(
			BuiltInRegistries.ENTITY_TYPE,
			PenguinBackrooms.id("screamer_penguin"),
			EntityType.Builder.of(ScreamerPenguinEntity::new, MobCategory.MONSTER)
					.sized(0.7F, 1.3F)
					.eyeHeight(1.15F)
					.clientTrackingRange(10)
					.build(ResourceKey.create(Registries.ENTITY_TYPE, PenguinBackrooms.id("screamer_penguin"))));

	public static void init() {
	}

	private ModEntities() {
	}
}
