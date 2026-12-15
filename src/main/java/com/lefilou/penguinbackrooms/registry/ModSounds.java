package com.lefilou.penguinbackrooms.registry;

import com.lefilou.penguinbackrooms.PenguinBackrooms;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;

public final class ModSounds {
	public static final SoundEvent SCREAM = register("scream");
	public static final SoundEvent AMBIENT_DRONE = register("ambient_drone");
	public static final SoundEvent TELEPORT = register("teleport");

	private static SoundEvent register(String name) {
		return Registry.register(BuiltInRegistries.SOUND_EVENT, PenguinBackrooms.id(name),
				SoundEvent.createVariableRangeEvent(PenguinBackrooms.id(name)));
	}

	public static void init() {
	}

	private ModSounds() {
	}
}
