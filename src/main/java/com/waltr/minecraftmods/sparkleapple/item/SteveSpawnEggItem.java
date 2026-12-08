package com.waltr.minecraftmods.sparkleapple.item;

import com.waltr.minecraftmods.sparkleapple.entity.ModEntities;
import com.waltr.minecraftmods.sparkleapple.entity.SteveCompanionEntity;
import java.util.Objects;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;

/** A spawn egg that makes the player who used it Steve's owner straight away. */
public class SteveSpawnEggItem extends SpawnEggItem {
	public SteveSpawnEggItem(final Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult useOn(final UseOnContext context) {
		Level level = context.getLevel();
		if (!(level instanceof ServerLevel serverLevel)) {
			return InteractionResult.SUCCESS;
		}

		BlockPos clickedPos = context.getClickedPos();
		Direction clickedFace = context.getClickedFace();
		BlockState clickedState = level.getBlockState(clickedPos);
		BlockPos spawnPos = clickedState.getCollisionShape(level, clickedPos).isEmpty()
			? clickedPos
			: clickedPos.relative(clickedFace);
		SteveCompanionEntity companion = ModEntities.STEVE_COMPANION.spawn(
			serverLevel,
			context.getItemInHand(),
			context.getPlayer(),
			spawnPos,
			EntitySpawnReason.SPAWN_ITEM_USE,
			true,
			!Objects.equals(clickedPos, spawnPos) && clickedFace == Direction.UP
		);
		if (companion == null) {
			return InteractionResult.FAIL;
		}

		Player player = context.getPlayer();
		if (player != null) {
			companion.tame(player);
		}
		context.getItemInHand().consume(1, player);
		level.gameEvent(player, GameEvent.ENTITY_PLACE, spawnPos);
		return InteractionResult.SUCCESS;
	}
}
