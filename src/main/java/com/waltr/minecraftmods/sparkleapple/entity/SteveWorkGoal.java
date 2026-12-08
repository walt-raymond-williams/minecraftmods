package com.waltr.minecraftmods.sparkleapple.entity;

import com.waltr.minecraftmods.sparkleapple.steve.SteveActivity;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/** Picks one reachable block at a time, independently of Steve's combat orders. */
final class SteveWorkGoal extends Goal {
	private static final int REACH = 3;
	private static final int WORK_TICKS = 18;

	private final SteveCompanionEntity steve;
	private SteveActivity activity = SteveActivity.FOLLOW;
	private @Nullable BlockPos target;
	private long nextAttemptTick;
	private int workTicks;

	SteveWorkGoal(final SteveCompanionEntity steve) {
		this.steve = steve;
		this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
	}

	@Override
	public boolean canUse() {
		if (!(this.steve.level() instanceof ServerLevel level)) {
			return false;
		}
		SteveActivity requested = this.steve.activity();
		long now = level.getGameTime();
		if (this.activity != requested) {
			this.activity = requested;
			this.nextAttemptTick = now;
		}
		if (!this.activity.isWork() || now < this.nextAttemptTick
			|| !level.getGameRules().get(GameRules.MOB_GRIEFING)) {
			return false;
		}

		this.nextAttemptTick = now + this.steve.getRandom().nextIntBetweenInclusive(60, 120);
		BlockPos feet = this.steve.blockPosition();
		List<BlockPos> candidates = new ArrayList<>();
		for (BlockPos pos : BlockPos.betweenClosed(feet.offset(-REACH, -1, -REACH), feet.offset(REACH, 2, REACH))) {
			if (this.canWorkAt(level, pos)) {
				candidates.add(pos.immutable());
			}
		}
		if (candidates.isEmpty()) {
			return false;
		}
		this.target = candidates.get(this.steve.getRandom().nextInt(candidates.size()));
		return true;
	}

	@Override
	public boolean canContinueToUse() {
		return this.target != null
			&& this.steve.level() instanceof ServerLevel level
			&& this.steve.activity() == this.activity
			&& level.getGameRules().get(GameRules.MOB_GRIEFING)
			&& this.canWorkAt(level, this.target);
	}

	@Override
	public void start() {
		this.steve.getNavigation().stop();
		this.workTicks = 0;
		this.steve.setWorkTool(this.activity);
	}

	@Override
	public void stop() {
		this.target = null;
		this.steve.setWorkTool(SteveActivity.FOLLOW);
	}

	@Override
	public boolean requiresUpdateEveryTick() {
		return true;
	}

	@Override
	public void tick() {
		BlockPos pos = this.target;
		if (pos == null || !this.canContinueToUse() || !(this.steve.level() instanceof ServerLevel level)) {
			return;
		}
		this.steve.getLookControl().setLookAt(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5);
		if (this.workTicks % 9 == 0) {
			this.steve.swing(InteractionHand.MAIN_HAND, SwingAnimation.DEFAULT);
		}
		if (++this.workTicks >= WORK_TICKS) {
			BlockState state = level.getBlockState(pos);
			if (level.destroyBlock(pos, false, this.steve)) {
				Block.dropResources(state, level, pos, null, this.steve, this.activity.makeTool());
			}
			this.stop();
		}
	}

	private boolean canWorkAt(final ServerLevel level, final BlockPos pos) {
		Vec3 center = Vec3.atCenterOf(pos);
		if (this.steve.getEyePosition().distanceToSqr(center) > REACH * REACH
			|| !level.getWorldBorder().isWithinBounds(pos)
			|| !level.isLoaded(pos)
			|| !this.activity.canBreak(level.getBlockState(pos))) {
			return false;
		}
		LivingEntity owner = this.steve.getOwner();
		if (owner != null && !level.mayInteract(owner, pos)) {
			return false;
		}
		if (!level.getEntitiesOfClass(LivingEntity.class, new AABB(pos.above()).inflate(0.05, 0, 0.05)).isEmpty()) {
			return false;
		}
		BlockHitResult hit = level.clip(new ClipContext(
			this.steve.getEyePosition(), center, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.steve
		));
		return hit.getType() == HitResult.Type.BLOCK && hit.getBlockPos().equals(pos);
	}
}
