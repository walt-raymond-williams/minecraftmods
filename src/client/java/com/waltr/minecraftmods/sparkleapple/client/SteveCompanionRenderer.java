package com.waltr.minecraftmods.sparkleapple.client;

import com.waltr.minecraftmods.sparkleapple.entity.SteveCompanionEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/** Renders the companion with Minecraft's familiar wide-arm Steve skin. */
public class SteveCompanionRenderer extends HumanoidMobRenderer<SteveCompanionEntity, HumanoidRenderState, HumanoidModel<HumanoidRenderState>> {
	public SteveCompanionRenderer(final EntityRendererProvider.Context context) {
		super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER)), 0.5F);
	}

	@Override
	public Identifier getTextureLocation(final HumanoidRenderState state) {
		return DefaultPlayerSkin.getDefaultTexture();
	}

	@Override
	public HumanoidRenderState createRenderState() {
		return new HumanoidRenderState();
	}

	@Override
	public void extractRenderState(final SteveCompanionEntity entity, final HumanoidRenderState state, final float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		ItemStack tool = entity.visibleWorkActivity().makeTool();
		if (tool.isEmpty()) {
			return;
		}
		// The sword stays in Steve's saved equipment. The rendered tool is only for the current job.
		if (state.mainArm == HumanoidArm.RIGHT) {
			state.rightHandItemStack = tool;
			this.itemModelResolver.updateForLiving(state.rightHandItemState, tool, ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, entity);
		} else {
			state.leftHandItemStack = tool;
			this.itemModelResolver.updateForLiving(state.leftHandItemState, tool, ItemDisplayContext.THIRD_PERSON_LEFT_HAND, entity);
		}
	}
}
