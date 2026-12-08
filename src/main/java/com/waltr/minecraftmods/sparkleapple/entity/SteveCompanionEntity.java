package com.waltr.minecraftmods.sparkleapple.entity;

import com.waltr.minecraftmods.sparkleapple.steve.SteveActivity;
import com.waltr.minecraftmods.sparkleapple.steve.SteveOrders;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jspecify.annotations.Nullable;

/** A friendly Steve-shaped companion that follows its owner and protects them from hostile mobs. */
public class SteveCompanionEntity extends TamableAnimal {
	private static final SteveActivity[] ACTIVITIES = SteveActivity.values();
	private static final EntityDataAccessor<Integer> WORK_TOOL = SynchedEntityData.defineId(
		SteveCompanionEntity.class, EntityDataSerializers.INT
	);
	private long nextStationaryAttackTick;

	public SteveCompanionEntity(final EntityType<? extends SteveCompanionEntity> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return TamableAnimal.createMobAttributes()
			.add(Attributes.MAX_HEALTH, 20.0)
			.add(Attributes.MOVEMENT_SPEED, 0.30)
			.add(Attributes.ATTACK_DAMAGE, 7.0)
			.add(Attributes.FOLLOW_RANGE, 24.0);
	}

	@Override
	protected void registerGoals() {
		this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0, false) {
			@Override
			public boolean canUse() {
				return SteveCompanionEntity.this.canChase() && super.canUse();
			}

			@Override
			public boolean canContinueToUse() {
				return SteveCompanionEntity.this.canChase() && super.canContinueToUse();
			}
		});
		this.goalSelector.addGoal(3, new SteveWorkGoal(this));
		this.goalSelector.addGoal(4, new FollowOwnerGoal(this, 1.0, 8.0F, 3.0F) {
			@Override
			public boolean canUse() {
				return SteveCompanionEntity.this.activity() == SteveActivity.FOLLOW && super.canUse();
			}

			@Override
			public boolean canContinueToUse() {
				return SteveCompanionEntity.this.activity() == SteveActivity.FOLLOW && super.canContinueToUse();
			}
		});
		this.goalSelector.addGoal(6, new RandomStrollGoal(this, 0.8) {
			@Override
			public boolean canUse() {
				return SteveCompanionEntity.this.activity() == SteveActivity.FOLLOW && super.canUse();
			}

			@Override
			public boolean canContinueToUse() {
				return SteveCompanionEntity.this.activity() == SteveActivity.FOLLOW && super.canContinueToUse();
			}
		});
		this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8.0F));
		this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Monster.class, true));
	}

	SteveActivity activity() {
		return this.level() instanceof ServerLevel level ? SteveOrders.get(level).activity() : SteveActivity.FOLLOW;
	}

	private boolean aggressiveOrders() {
		return this.level() instanceof ServerLevel level && SteveOrders.get(level).aggressive();
	}

	private boolean canChase() {
		return this.aggressiveOrders() && this.activity() == SteveActivity.FOLLOW;
	}

	@Override
	public boolean canAttack(final LivingEntity target) {
		return target instanceof Monster && this.aggressiveOrders()
			&& (this.activity() == SteveActivity.FOLLOW || this.isWithinMeleeAttackRange(target))
			&& super.canAttack(target);
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		LivingEntity target = this.getTarget();
		if (!this.aggressiveOrders()) {
			this.setTarget(null);
		} else if (this.activity() != SteveActivity.FOLLOW && !this.visibleWorkActivity().isWork()
			&& target != null && this.canAttack(target)
			&& this.getSensing().hasLineOfSight(target) && level.getGameTime() >= this.nextStationaryAttackTick) {
			this.getLookControl().setLookAt(target);
			this.swingForAttack(InteractionHand.MAIN_HAND);
			this.doHurtTarget(level, target);
			this.nextStationaryAttackTick = level.getGameTime() + 20;
		}
	}

	@Override
	protected void defineSynchedData(final SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(WORK_TOOL, SteveActivity.FOLLOW.ordinal());
	}

	void setWorkTool(final SteveActivity activity) {
		this.entityData.set(WORK_TOOL, activity.ordinal());
	}

	public SteveActivity visibleWorkActivity() {
		return ACTIVITIES[this.entityData.get(WORK_TOOL)];
	}

	@Override
	public @Nullable SpawnGroupData finalizeSpawn(
		final ServerLevelAccessor level,
		final DifficultyInstance difficulty,
		final EntitySpawnReason spawnReason,
		final @Nullable SpawnGroupData groupData
	) {
		SpawnGroupData result = super.finalizeSpawn(level, difficulty, spawnReason, groupData);
		this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.DIAMOND_SWORD));
		this.setDropChance(EquipmentSlot.MAINHAND, 0.0F);
		this.setItemSlot(EquipmentSlot.OFFHAND, ItemStack.EMPTY);
		this.setItemSlot(EquipmentSlot.HEAD, ItemStack.EMPTY);
		this.setItemSlot(EquipmentSlot.CHEST, ItemStack.EMPTY);
		this.setItemSlot(EquipmentSlot.LEGS, ItemStack.EMPTY);
		this.setItemSlot(EquipmentSlot.FEET, ItemStack.EMPTY);
		return result;
	}

	@Override
	public boolean isFood(final ItemStack itemStack) {
		return false;
	}

	@Override
	public @Nullable AgeableMob getBreedOffspring(final ServerLevel level, final AgeableMob otherParent) {
		return null;
	}
}
