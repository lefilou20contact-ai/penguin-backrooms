package com.lefilou.penguinbackrooms;

import java.util.List;

import com.lefilou.penguinbackrooms.entity.ScreamerPenguinEntity;
import com.lefilou.penguinbackrooms.registry.ModBlocks;
import com.lefilou.penguinbackrooms.registry.ModCreativeTabs;
import com.lefilou.penguinbackrooms.registry.ModEntities;
import com.lefilou.penguinbackrooms.registry.ModFeatures;
import com.lefilou.penguinbackrooms.registry.ModItems;
import com.lefilou.penguinbackrooms.registry.ModSounds;
import com.lefilou.penguinbackrooms.system.ExternalScareBridge;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PenguinBackrooms implements ModInitializer {
	public static final String MOD_ID = "penguin_backrooms";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static final Identifier MALL_PLACED = id("mall");
	private static final String[] WHISPERS = {
			"whisper.penguin_backrooms.1",
			"whisper.penguin_backrooms.2",
			"whisper.penguin_backrooms.3",
			"whisper.penguin_backrooms.4"
	};

	@Override
	public void onInitialize() {
		ModSounds.init();
		ModBlocks.init();
		ModItems.init();
		ModEntities.init();
		ModFeatures.init();
		ModCreativeTabs.init();
		FabricDefaultAttributeRegistry.register(ModEntities.SCREAMER_PENGUIN, ScreamerPenguinEntity.createAttributes());
		ExternalScareBridge.ensureFiles();

		BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.SURFACE_STRUCTURES,
				ResourceKey.create(Registries.PLACED_FEATURE, MALL_PLACED));

		ServerTickEvents.END_SERVER_TICK.register(PenguinBackrooms::onServerTick);

		LOGGER.info("Penguin Backrooms : le niveau 0 t'attend.");
	}

	private static final net.minecraft.util.RandomSource RANDOM = net.minecraft.util.RandomSource.create();

	private static void onServerTick(net.minecraft.server.MinecraftServer server) {
		if (server.getTickCount() % 100 != 0) {
			return;
		}
		List<ServerPlayer> players = server.getPlayerList().getPlayers();
		for (ServerPlayer player : players) {
			if (!player.level().dimension().equals(BackroomsDimensions.LEVEL_0)) {
				continue;
			}
			if (RANDOM.nextFloat() < 0.25F) {
				player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 120, 0, false, false, true));
			}
			if (RANDOM.nextFloat() < 0.15F) {
				String key = WHISPERS[RANDOM.nextInt(WHISPERS.length)];
				player.sendOverlayMessage(Component.translatable(key));
			}
			if (RANDOM.nextFloat() < 0.1F) {
				player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
						ModSounds.AMBIENT_DRONE, SoundSource.AMBIENT, 0.6F, 1.0F);
			}
		}
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
