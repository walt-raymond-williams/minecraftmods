package com.waltr.minecraftmods.sparkleapple.client;

import com.waltr.minecraftmods.sparkleapple.entity.ModEntities;
import com.waltr.minecraftmods.sparkleapple.steve.SteveCommandMenu;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.gui.screens.MenuScreens;

/** Registers the client-side renderer for the Steve companion. */
public class SteveCompanionClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		EntityRendererRegistry.register(ModEntities.STEVE_COMPANION, SteveCompanionRenderer::new);
		MenuScreens.register(SteveCommandMenu.TYPE, SteveCommandScreen::new);
	}
}
