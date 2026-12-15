package com.lefilou.penguinbackrooms.item;

import com.lefilou.penguinbackrooms.BackroomsDimensions;
import com.lefilou.penguinbackrooms.system.ExternalScareBridge;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.Vec3;

public class BackroomsTicketItem extends Item {
	public BackroomsTicketItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		if (!(player instanceof ServerPlayer serverPlayer) || !(level instanceof ServerLevel serverLevel)) {
			return InteractionResult.PASS;
		}
		if (serverLevel.dimension().equals(BackroomsDimensions.LEVEL_0)) {
			ServerLevel overworld = serverLevel.getServer().getLevel(Level.OVERWORLD);
			if (overworld == null) {
				return InteractionResult.FAIL;
			}
			BlockPos spawnPos = overworld.getRespawnData().pos();
			Vec3 target = com.lefilou.penguinbackrooms.world.BackroomsTeleports.findSafeTarget(overworld, spawnPos);
			serverPlayer.teleport(new TeleportTransition(overworld, target, Vec3.ZERO, 0.0F, 0.0F, TeleportTransition.PLAY_PORTAL_SOUND));
			serverPlayer.sendOverlayMessage(Component.translatable("message.penguin_backrooms.exit"));
		} else {
			ServerLevel level0 = serverLevel.getServer().getLevel(BackroomsDimensions.LEVEL_0);
			if (level0 == null) {
				return InteractionResult.FAIL;
			}
			Vec3 target = com.lefilou.penguinbackrooms.world.BackroomsTeleports.findSafeTarget(level0, new BlockPos(0, 2, 0));
			serverPlayer.teleport(new TeleportTransition(level0, target, Vec3.ZERO, 0.0F, 0.0F, TeleportTransition.PLAY_PORTAL_SOUND));
			serverPlayer.sendOverlayMessage(Component.translatable("message.penguin_backrooms.enter"));
			level0.playSound(null, target.x, target.y, target.z,
					com.lefilou.penguinbackrooms.registry.ModSounds.TELEPORT, SoundSource.AMBIENT, 1.0F, 1.0F);
			ExternalScareBridge.log("TELEPORT joueur=" + serverPlayer.getName().getString() + " -> level_0");
		}
		return InteractionResult.SUCCESS;
	}
}
