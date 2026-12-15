package com.lefilou.penguinbackrooms.client;

import com.lefilou.penguinbackrooms.PenguinBackrooms;
import com.lefilou.penguinbackrooms.client.render.ScreamerPenguinModel;
import com.lefilou.penguinbackrooms.client.render.ScreamerPenguinRenderer;
import com.lefilou.penguinbackrooms.registry.ModEntities;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;

public class PenguinBackroomsClient implements ClientModInitializer {
	public static final ModelLayerLocation SCREAMER_PENGUIN_LAYER =
			new ModelLayerLocation(PenguinBackrooms.id("screamer_penguin"), "main");

	@Override
	public void onInitializeClient() {
		ModelLayerRegistry.registerModelLayer(SCREAMER_PENGUIN_LAYER, ScreamerPenguinModel::createBodyLayer);
		EntityRendererRegistry.register(ModEntities.SCREAMER_PENGUIN, ScreamerPenguinRenderer::new);
		ClientTickEvents.END_CLIENT_TICK.register(ClientScreamerManager::onEndClientTick);
	}
}
