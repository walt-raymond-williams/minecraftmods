package com.waltr.minecraftmods.sparkleapple.client;

import com.waltr.minecraftmods.sparkleapple.steve.SteveActivity;
import com.waltr.minecraftmods.sparkleapple.steve.SteveCommandMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public final class SteveCommandScreen extends AbstractContainerScreen<SteveCommandMenu> {
	private static final int BUTTON_WIDTH = 84;
	private static final int BUTTON_HEIGHT = 20;
	private final Button[] buttons = new Button[6];

	public SteveCommandScreen(final SteveCommandMenu menu, final Inventory inventory, final Component title) {
		super(menu, inventory, title, 192, 150);
	}

	@Override
	protected void init() {
		super.init();
		int column = this.leftPos + 10;
		int row = this.topPos + 40;
		this.addOrderButton(SteveActivity.FOLLOW.ordinal(), "follow", column, row);
		this.addOrderButton(SteveActivity.STAY.ordinal(), "stay", column + 88, row);
		this.addOrderButton(SteveActivity.MINING.ordinal(), "mining", column, row + 24);
		this.addOrderButton(SteveActivity.DIGGING.ordinal(), "digging", column + 88, row + 24);
		this.addOrderButton(SteveCommandMenu.PASSIVE_BUTTON, "passive", column, row + 75);
		this.addOrderButton(SteveCommandMenu.AGGRESSIVE_BUTTON, "aggressive", column + 88, row + 75);
	}

	private void addOrderButton(final int id, final String key, final int x, final int y) {
		this.buttons[id] = this.addRenderableWidget(Button.builder(label(key), button ->
			this.minecraft.gameMode.handleInventoryButtonClick(this.menu.containerId, id)
		).bounds(x, y, BUTTON_WIDTH, BUTTON_HEIGHT).build());
	}

	@Override
	public void extractBackground(final GuiGraphicsExtractor graphics, final int mouseX, final int mouseY, final float delta) {
		super.extractBackground(graphics, mouseX, mouseY, delta);
		graphics.fill(this.leftPos, this.topPos, this.leftPos + this.imageWidth, this.topPos + this.imageHeight, 0xFF694A2F);
		graphics.fill(this.leftPos + 3, this.topPos + 3, this.leftPos + this.imageWidth - 3,
			this.topPos + this.imageHeight - 3, 0xFFF3E2B7);
	}

	@Override
	public void extractRenderState(final GuiGraphicsExtractor graphics, final int mouseX, final int mouseY, final float delta) {
		int activity = this.menu.activity().ordinal();
		int combat = this.menu.aggressive() ? SteveCommandMenu.AGGRESSIVE_BUTTON : SteveCommandMenu.PASSIVE_BUTTON;
		for (int id = 0; id < this.buttons.length; id++) {
			this.buttons[id].active = id != activity && id != combat;
		}
		super.extractRenderState(graphics, mouseX, mouseY, delta);
	}

	@Override
	protected void extractLabels(final GuiGraphicsExtractor graphics, final int mouseX, final int mouseY) {
		graphics.text(this.font, this.title, 10, 11, 0xFF332418, false);
		graphics.text(this.font, label("activity"), 10, 28, 0xFF332418, false);
		graphics.text(this.font, label("combat"), 10, 102, 0xFF332418, false);
	}

	private static Component label(final String key) {
		return Component.translatable("screen.sparkleapple.steve_command_book." + key);
	}
}
