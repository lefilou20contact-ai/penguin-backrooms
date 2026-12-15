package com.lefilou.penguinbackrooms.client;

import com.lefilou.penguinbackrooms.system.ExternalScareBridge;

import net.minecraft.client.Minecraft;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;

public final class ClientScreamerManager {
	private static final int COOLDOWN_TICKS = 20 * 12;
	private static int cooldown;

	public static void onEndClientTick(Minecraft client) {
		if (cooldown > 0) {
			cooldown--;
			return;
		}
		Player player = client.player;
		if (player == null) {
			return;
		}
		MobEffectInstance darkness = player.getEffect(MobEffects.DARKNESS);
		if (darkness != null && darkness.getAmplifier() >= 4) {
			cooldown = COOLDOWN_TICKS;
			ExternalScareBridge.log("SCARE_ECRAN joueur=" + player.getName().getString());
			if (ExternalScareBridge.scareWindowsEnabled()) {
				ExternalScareWindows.trigger();
			}
		}
	}

	private ClientScreamerManager() {
	}
}
