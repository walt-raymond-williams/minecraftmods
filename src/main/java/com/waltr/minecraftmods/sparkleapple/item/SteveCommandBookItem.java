package com.waltr.minecraftmods.sparkleapple.item;

import com.waltr.minecraftmods.sparkleapple.steve.SteveCommandMenu;
import com.waltr.minecraftmods.sparkleapple.steve.SteveOrders;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public final class SteveCommandBookItem extends Item {
	public SteveCommandBookItem(final Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult use(final Level level, final Player player, final InteractionHand hand) {
		if (player instanceof ServerPlayer serverPlayer) {
			serverPlayer.openMenu(new SimpleMenuProvider(
				(id, inventory, viewer) -> new SteveCommandMenu(id, SteveOrders.get(serverPlayer.level())),
				this.getName(player.getItemInHand(hand))
			));
		}
		return InteractionResult.SUCCESS;
	}
}
