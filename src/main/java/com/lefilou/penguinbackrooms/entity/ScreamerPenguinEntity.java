package com.lefilou.penguinbackrooms.entity;

import com.lefilou.penguinbackrooms.registry.ModSounds;
import com.lefilou.penguinbackrooms.system.ExternalScareBridge;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class ScreamerPenguinEntity extends Monster {
	private static final double SCARE_RADIUS = 6.0;
	private static final int SCREAM_COOLDOWN_TICKS = 20 * 25;

	private int screamCooldown = 20 * 5;

	public ScreamerPenguinEntity(EntityType<? extends ScreamerPenguinEntity> type, Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Monster.createMonsterAttributes()
				.add(Attributes.MAX_HEALTH, 40.0)
				.add(Attributes.MOVEMENT_SPEED, 0.32)
				.add(Attributes.FOLLOW_RANGE, 48.0)
				.add(Attributes.ATTACK_DAMAGE, 4.0);
	}

	@Override
	protected void registerGoals() {
		this.goalSelector.addGoal(0, new FloatGoal(this));
		this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0, false));
		this.goalSelector.addGoal(4, new RandomStrollGoal(this, 0.8));
		this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 18.0F));
		this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
	}

	@Override
	public void aiStep() {
		super.aiStep();
		if (this.level().isClientSide()) {
			return;
		}
		if (this.screamCooldown > 0) {
			this.screamCooldown--;
			return;
		}
		Player nearest = this.level().getNearestPlayer(this, SCARE_RADIUS);
		if (nearest instanceof ServerPlayer player) {
			scream(player);
		}
	}

	private void scream(ServerPlayer player) {
		this.screamCooldown = SCREAM_COOLDOWN_TICKS;
		this.level().playSound(null, this.getX(), this.getY(), this.getZ(),
				ModSounds.SCREAM, SoundSource.HOSTILE, 4.0F, 1.0F);
		player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 70, 4, false, false, false));
		player.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 40, 1, false, false, false));
		ExternalScareBridge.onScream(player.getName().getString());
	}

	@Override
	protected SoundEvent getAmbientSound() {
		return ModSounds.AMBIENT_DRONE;
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource damageSource) {
		return ModSounds.SCREAM;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return ModSounds.SCREAM;
	}
}
