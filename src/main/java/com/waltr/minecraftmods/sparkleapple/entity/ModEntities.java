package com.waltr.minecraftmods.sparkleapple.entity;

import com.waltr.minecraftmods.sparkleapple.SparkleAppleMod;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

/** Registers the one companion entity used by the Steve Spawn Egg. */
public final class ModEntities {
	private static final ResourceKey<EntityType<?>> STEVE_COMPANION_KEY = ResourceKey.create(
		Registries.ENTITY_TYPE,
		SparkleAppleMod.id("steve_companion")
	);

	public static final EntityType<SteveCompanionEntity> STEVE_COMPANION = Registry.register(
		BuiltInRegistries.ENTITY_TYPE,
		STEVE_COMPANION_KEY,
		EntityType.Builder.of(SteveCompanionEntity::new, MobCategory.CREATURE)
			.sized(0.6F, 1.8F)
			.clientTrackingRange(8)
			.build(STEVE_COMPANION_KEY)
	);

	private ModEntities() {
	}

	public static void initialize() {
		FabricDefaultAttributeRegistry.register(STEVE_COMPANION, SteveCompanionEntity.createAttributes());
	}
}
