package com.waltr.minecraftmods.sparkleapple.steve;

import com.waltr.minecraftmods.sparkleapple.SparkleAppleMod;
import com.waltr.minecraftmods.sparkleapple.item.ModItems;
import java.util.function.ToIntFunction;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

/** The vanilla container protocol handles the buttons and synchronizes the current orders. */
public final class SteveCommandMenu extends AbstractContainerMenu {
	public static final int PASSIVE_BUTTON = 4;
	public static final int AGGRESSIVE_BUTTON = 5;
	private static final SteveActivity[] ACTIVITIES = SteveActivity.values();

	public static final MenuType<SteveCommandMenu> TYPE = Registry.register(
		BuiltInRegistries.MENU,
		SparkleAppleMod.id("steve_command_book"),
		new MenuType<>((id, inventory) -> new SteveCommandMenu(id, null), FeatureFlags.VANILLA_SET)
	);

	private final DataSlot activity;
	private final DataSlot aggressive;

	public SteveCommandMenu(final int id, final @Nullable SteveOrders orders) {
		super(TYPE, id);
		this.activity = this.addDataSlot(orderSlot(orders, value -> value.activity().ordinal()));
		this.aggressive = this.addDataSlot(orderSlot(orders, value -> value.aggressive() ? 1 : 0));
	}

	// Register the menu during mod initialization, before the registries freeze.
	public static void initialize() {
	}

	@Override
	public boolean clickMenuButton(final Player player, final int buttonId) {
		if (!(player instanceof ServerPlayer serverPlayer) || !this.stillValid(player)) {
			return false;
		}

		SteveOrders orders = SteveOrders.get(serverPlayer.level());
		if (buttonId >= 0 && buttonId < ACTIVITIES.length) {
			orders.setActivity(ACTIVITIES[buttonId]);
		} else if (buttonId == PASSIVE_BUTTON || buttonId == AGGRESSIVE_BUTTON) {
			orders.setAggressive(buttonId == AGGRESSIVE_BUTTON);
		} else {
			return false;
		}
		return true;
	}

	public SteveActivity activity() {
		return ACTIVITIES[this.activity.get()];
	}

	public boolean aggressive() {
		return this.aggressive.get() == 1;
	}

	@Override
	public boolean stillValid(final Player player) {
		return player.getMainHandItem().is(ModItems.STEVE_COMMAND_BOOK)
			|| player.getOffhandItem().is(ModItems.STEVE_COMMAND_BOOK);
	}

	@Override
	public ItemStack quickMoveStack(final Player player, final int slotIndex) {
		return ItemStack.EMPTY;
	}

	private static DataSlot orderSlot(final @Nullable SteveOrders orders, final ToIntFunction<SteveOrders> read) {
		if (orders == null) {
			return DataSlot.standalone();
		}
		return new DataSlot() {
			@Override
			public int get() {
				return read.applyAsInt(orders);
			}

			@Override
			public void set(final int value) {
				// The server reads from the saved orders. Only the client receives sync values.
			}
		};
	}
}
