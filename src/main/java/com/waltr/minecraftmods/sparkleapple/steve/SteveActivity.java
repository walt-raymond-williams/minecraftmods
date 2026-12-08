package com.waltr.minecraftmods.sparkleapple.steve;

import com.waltr.minecraftmods.sparkleapple.SparkleAppleMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public enum SteveActivity implements StringRepresentable {
	FOLLOW("follow"),
	STAY("stay"),
	MINING("mining"),
	DIGGING("digging");

	private static final TagKey<Block> DIGGABLE = TagKey.create(Registries.BLOCK, SparkleAppleMod.id("steve_diggable"));

	private final String name;

	SteveActivity(final String name) {
		this.name = name;
	}

	@Override
	public String getSerializedName() {
		return this.name;
	}

	public boolean isWork() {
		return this == MINING || this == DIGGING;
	}

	public boolean canBreak(final BlockState state) {
		return switch (this) {
			case MINING -> state.is(BlockTags.ORES) || state.is(Blocks.ANCIENT_DEBRIS)
				|| state.is(Blocks.STONE) || state.is(Blocks.GRANITE)
				|| state.is(Blocks.DIORITE) || state.is(Blocks.ANDESITE);
			case DIGGING -> state.is(DIGGABLE);
			default -> false;
		};
	}

	public ItemStack makeTool() {
		return switch (this) {
			case MINING -> new ItemStack(Items.DIAMOND_PICKAXE);
			case DIGGING -> new ItemStack(Items.DIAMOND_SHOVEL);
			default -> ItemStack.EMPTY;
		};
	}
}
