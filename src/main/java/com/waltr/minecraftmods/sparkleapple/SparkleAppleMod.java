package com.waltr.minecraftmods.sparkleapple;

import com.waltr.minecraftmods.sparkleapple.entity.ModEntities;
import com.waltr.minecraftmods.sparkleapple.item.ModItems;
import com.waltr.minecraftmods.sparkleapple.steve.SteveCommandMenu;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Starts the mod and registers its small collection of game content. */
public class SparkleAppleMod implements ModInitializer {
	public static final String MOD_ID = "sparkleapple";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModEntities.initialize();
		ModItems.initialize();
		SteveCommandMenu.initialize();
		LOGGER.info("Sparkle Apple and Steve companion are ready!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
