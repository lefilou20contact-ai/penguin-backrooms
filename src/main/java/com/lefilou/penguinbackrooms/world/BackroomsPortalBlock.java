package com.lefilou.penguinbackrooms.world;

import com.lefilou.penguinbackrooms.BackroomsDimensions;
import com.lefilou.penguinbackrooms.system.ExternalScareBridge;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.Vec3;

public class BackroomsPortalBlock extends Block {
	public BackroomsPortalBlock(Properties properties) {
		super(properties);
	}

	@Override
	protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity, InsideBlockEffectApplier applier, boolean movedByPiston) {
		super.entityInside(state, level, pos, entity, applier, movedByPiston);
		if (!level.isClientSide() && entity instanceof ServerPlayer player && player.tickCount % 20 == 0) {
			teleport(player);
		}
	}

	private static void teleport(ServerPlayer player) {
		if (!(player.level() instanceof ServerLevel currentLevel)) {
			return;
		}
		if (currentLevel.dimension().equals(BackroomsDimensions.LEVEL_0)) {
			ServerLevel overworld = currentLevel.getServer().getLevel(Level.OVERWORLD);
			if (overworld == null) {
				return;
			}
			BlockPos spawnPos = overworld.getRespawnData().pos();
			Vec3 target = BackroomsTeleports.findSafeTarget(overworld, spawnPos);
			player.teleport(new TeleportTransition(overworld, target, Vec3.ZERO, 0.0F, 0.0F, TeleportTransition.PLAY_PORTAL_SOUND));
			player.sendOverlayMessage(Component.translatable("message.penguin_backrooms.exit"));
		} else {
			ServerLevel level0 = currentLevel.getServer().getLevel(BackroomsDimensions.LEVEL_0);
			if (level0 == null) {
				return;
			}
			Vec3 target = BackroomsTeleports.findSafeTarget(level0, new BlockPos(0, 2, 0));
			player.teleport(new TeleportTransition(level0, target, Vec3.ZERO, 0.0F, 0.0F, TeleportTransition.PLAY_PORTAL_SOUND));
			player.sendOverlayMessage(Component.translatable("message.penguin_backrooms.enter"));
			level0.playSound(null, target.x, target.y, target.z,
					com.lefilou.penguinbackrooms.registry.ModSounds.TELEPORT, SoundSource.AMBIENT, 1.0F, 1.0F);
			ExternalScareBridge.log("TELEPORT joueur=" + player.getName().getString() + " -> level_0");
		}
	}
}
