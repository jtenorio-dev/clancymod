package com.clancymod.mixin.client;

import java.util.OptionalDouble;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.clancymod.mods.XRayMod;
import com.clancymod.utils.ClancyModUtil;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat;

import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderPhase;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.state.OutlineRenderState;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

@Mixin(WorldRenderer.class)
public abstract class WorldRendererMixin {
	
    private final RenderPipeline RENDER_BOX_OUTLINE = RenderPipelines.register(
    		RenderPipeline.builder(RenderPipelines.POSITION_COLOR_SNIPPET)
    		.withLocation(Identifier.of(ClancyModUtil.INSTANCE.MOD_ID))
    		.withVertexFormat(VertexFormats.POSITION_COLOR, VertexFormat.DrawMode.DEBUG_LINES)
    		.withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
    		.build());
    
	private final RenderLayer.MultiPhase OUTLINE = RenderLayer.of(
			"lines",
			1536,
			RENDER_BOX_OUTLINE,
			RenderLayer.MultiPhaseParameters.builder()
				.lineWidth(new RenderPhase.LineWidth(OptionalDouble.empty()))
				.layering(RenderPhase.VIEW_OFFSET_Z_LAYERING)
				.target(RenderPhase.ITEM_ENTITY_TARGET)
				.build(false));

	@Shadow public abstract void drawBlockOutline(MatrixStack matrices, VertexConsumer vertexConsumer, double x, double y, double z, OutlineRenderState state, int i);
	
	@Inject(at = @At("HEAD"), method="renderTargetBlockOutline")
	private void renderTargetBlockOutline(VertexConsumerProvider.Immediate immediate, MatrixStack matrices, boolean renderBlockOutline, WorldRenderState renderStates, CallbackInfo ci) {
		XRayMod.render(matrices, immediate.getBuffer(OUTLINE));
	}
}
