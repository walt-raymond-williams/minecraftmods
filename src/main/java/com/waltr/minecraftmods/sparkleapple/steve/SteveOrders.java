package com.waltr.minecraftmods.sparkleapple.steve;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.waltr.minecraftmods.sparkleapple.SparkleAppleMod;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.StringRepresentable;
import net.minecraft.util.datafix.DataFixTypes;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

/** One set of orders for the whole save, including other dimensions and unloaded Steves. */
public final class SteveOrders extends SavedData {
	private static final Codec<SteveOrders> CODEC = RecordCodecBuilder.create(instance -> instance.group(
		StringRepresentable.fromEnum(SteveActivity::values).optionalFieldOf("activity", SteveActivity.FOLLOW)
			.forGetter(orders -> orders.activity),
		Codec.BOOL.optionalFieldOf("aggressive", true).forGetter(orders -> orders.aggressive)
	).apply(instance, SteveOrders::new));

	private static final SavedDataType<SteveOrders> TYPE = new SavedDataType<>(
		SparkleAppleMod.id("steve_orders"),
		() -> new SteveOrders(SteveActivity.FOLLOW, true),
		CODEC,
		DataFixTypes.SAVED_DATA_COMMAND_STORAGE
	);

	private SteveActivity activity;
	private boolean aggressive;

	private SteveOrders(final SteveActivity activity, final boolean aggressive) {
		this.activity = activity;
		this.aggressive = aggressive;
	}

	public static SteveOrders get(final ServerLevel level) {
		return level.getServer().getDataStorage().computeIfAbsent(TYPE);
	}

	public SteveActivity activity() {
		return this.activity;
	}

	public boolean aggressive() {
		return this.aggressive;
	}

	public void setActivity(final SteveActivity activity) {
		this.activity = activity;
		this.setDirty();
	}

	public void setAggressive(final boolean aggressive) {
		this.aggressive = aggressive;
		this.setDirty();
	}
}
