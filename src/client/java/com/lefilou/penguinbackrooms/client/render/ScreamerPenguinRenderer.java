package com.lefilou.penguinbackrooms.client.render;

import com.lefilou.penguinbackrooms.PenguinBackrooms;
import com.lefilou.penguinbackrooms.client.PenguinBackroomsClient;
import com.lefilou.penguinbackrooms.entity.ScreamerPenguinEntity;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class ScreamerPenguinRenderer extends MobRenderer<ScreamerPenguinEntity, LivingEntityRenderState, ScreamerPenguinModel> {
	private static final Identifier TEXTURE = PenguinBackrooms.id("textures/entity/screamer_penguin.png");

	public ScreamerPenguinRenderer(EntityRendererProvider.Context context) {
		super(context, new ScreamerPenguinModel(context.bakeLayer(PenguinBackroomsClient.SCREAMER_PENGUIN_LAYER)), 0.5F);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return TEXTURE;
	}
}
