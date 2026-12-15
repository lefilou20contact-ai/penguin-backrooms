package com.lefilou.penguinbackrooms.item;

import com.lefilou.penguinbackrooms.registry.ModEntities;
import com.lefilou.penguinbackrooms.registry.ModSounds;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class PenguinEggItem extends Item {
	public PenguinEggItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		if (!(level instanceof ServerLevel serverLevel) || !(player instanceof ServerPlayer serverPlayer)) {
			return InteractionResult.PASS;
		}
		var penguin = ModEntities.SCREAMER_PENGUIN.create(serverLevel, EntitySpawnReason.MOB_SUMMONED);
		if (penguin == null) {
			return InteractionResult.FAIL;
		}
		penguin.absSnapTo(serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(),
				serverPlayer.getYRot(), 0.0F);
		serverLevel.addFreshEntity(penguin);
		serverLevel.playSound(null, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(),
				ModSounds.SCREAM, SoundSource.HOSTILE, 1.0F, 1.2F);
		if (!serverPlayer.getAbilities().instabuild) {
			serverPlayer.getItemInHand(hand).shrink(1);
		}
		return InteractionResult.SUCCESS;
	}
}
