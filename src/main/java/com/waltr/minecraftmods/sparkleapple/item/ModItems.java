package com.waltr.minecraftmods.sparkleapple.item;

import com.waltr.minecraftmods.sparkleapple.SparkleAppleMod;
import com.waltr.minecraftmods.sparkleapple.entity.ModEntities;
import java.util.function.Function;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

/** Registers the items added by the mod. */
public final class ModItems {
	private static final ResourceKey<Item> SPARKLE_APPLE_KEY = ResourceKey.create(
		Registries.ITEM,
		SparkleAppleMod.id("sparkle_apple")
	);

	private static final FoodProperties SPARKLE_APPLE_FOOD = new FoodProperties.Builder()
		.nutrition(4)
		.saturationModifier(0.6F)
		.alwaysEdible()
		.build();

	private static final Consumable SPARKLE_APPLE_CONSUMABLE = Consumables.defaultFood()
		.onConsume(new ApplyStatusEffectsConsumeEffect(
			new MobEffectInstance(MobEffects.REGENERATION, 5 * 20, 0),
			1.0F
		))
		.build();

	public static final Item SPARKLE_APPLE = register(
		SPARKLE_APPLE_KEY,
		Item::new,
		new Item.Properties().food(SPARKLE_APPLE_FOOD, SPARKLE_APPLE_CONSUMABLE)
	);

	public static final Item STEVE_SPAWN_EGG = register(
		ResourceKey.create(Registries.ITEM, SparkleAppleMod.id("steve_spawn_egg")),
		SteveSpawnEggItem::new,
		new Item.Properties().spawnEgg(ModEntities.STEVE_COMPANION)
	);

	public static final Item STEVE_COMMAND_BOOK = register(
		ResourceKey.create(Registries.ITEM, SparkleAppleMod.id("steve_command_book")),
		SteveCommandBookItem::new,
		new Item.Properties().stacksTo(1)
	);

	private ModItems() {
	}

	private static Item register(
		ResourceKey<Item> itemKey,
		Function<Item.Properties, Item> itemFactory,
		Item.Properties properties
	) {
		Item item = itemFactory.apply(properties.setId(itemKey));
		return Registry.register(BuiltInRegistries.ITEM, itemKey, item);
	}

	/** Forces the item fields to load, then places each item in its friendly creative tab. */
	public static void initialize() {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
			.register(entries -> entries.accept(SPARKLE_APPLE));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS)
			.register(entries -> entries.accept(STEVE_SPAWN_EGG));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
			.register(entries -> entries.accept(STEVE_COMMAND_BOOK));
	}
}
