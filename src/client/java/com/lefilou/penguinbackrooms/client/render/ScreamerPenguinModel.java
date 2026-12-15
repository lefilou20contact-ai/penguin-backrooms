package com.lefilou.penguinbackrooms.client.render;

import com.lefilou.penguinbackrooms.client.PenguinBackroomsClient;
import com.lefilou.penguinbackrooms.entity.ScreamerPenguinEntity;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class ScreamerPenguinModel extends EntityModel<LivingEntityRenderState> {
	public ScreamerPenguinModel(ModelPart root) {
		super(root);
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();

		root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.0F, -10.0F, -4.0F, 10, 12, 8),
				PartPose.offset(0.0F, 18.0F, 0.0F));

		root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-3.5F, -6.0F, -3.5F, 7, 7, 7),
				PartPose.offset(0.0F, 9.0F, -1.0F));

		root.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(28, 20).addBox(-1.5F, -1.0F, -4.0F, 3, 2, 4),
				PartPose.offset(0.0F, 6.0F, -3.5F));

		root.addOrReplaceChild("left_flipper", CubeListBuilder.create()
				.texOffs(36, 0).addBox(-1.0F, -1.0F, -2.0F, 2, 10, 4),
				PartPose.offsetAndRotation(-6.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.4F));

		root.addOrReplaceChild("right_flipper", CubeListBuilder.create()
				.texOffs(36, 0).addBox(-1.0F, -1.0F, -2.0F, 2, 10, 4),
				PartPose.offsetAndRotation(6.0F, 12.0F, 0.0F, 0.0F, 0.0F, -0.4F));

		root.addOrReplaceChild("left_foot", CubeListBuilder.create()
				.texOffs(0, 36).addBox(-2.0F, 0.0F, -4.0F, 4, 2, 8),
				PartPose.offset(-2.5F, 22.0F, 0.0F));

		root.addOrReplaceChild("right_foot", CubeListBuilder.create()
				.texOffs(0, 36).addBox(-2.0F, 0.0F, -4.0F, 4, 2, 8),
				PartPose.offset(2.5F, 22.0F, 0.0F));

		return LayerDefinition.create(mesh, 64, 48);
	}

	@Override
	public void setupAnim(LivingEntityRenderState state) {
	}
}
