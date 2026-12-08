package com.waltr.minecraftmods.sparkleapple.client;

import com.waltr.minecraftmods.sparkleapple.entity.SteveCompanionEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.resources.Identifier;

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
}
