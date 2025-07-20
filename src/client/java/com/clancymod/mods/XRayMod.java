package com.clancymod.mods;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.ArrayList;

import org.joml.Matrix4f;
import com.clancymod.gui.ClancyModMenu;
import com.clancymod.utils.ClancyModUtil;
import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;

public class XRayMod
{
    private static List<Block> TARGET_BLOCKS = Arrays.asList(
            Blocks.DIAMOND_ORE, Blocks.DEEPSLATE_DIAMOND_ORE,
            Blocks.GOLD_ORE, Blocks.DEEPSLATE_GOLD_ORE,
            Blocks.IRON_ORE, Blocks.DEEPSLATE_IRON_ORE,
            Blocks.COAL_ORE, Blocks.DEEPSLATE_COAL_ORE,
            Blocks.EMERALD_ORE, Blocks.DEEPSLATE_EMERALD_ORE,
            Blocks.REDSTONE_ORE, Blocks.DEEPSLATE_REDSTONE_ORE,
            Blocks.LAPIS_ORE, Blocks.DEEPSLATE_LAPIS_ORE
        );
    
    public static Set<BlockPos> targetPos = new HashSet<>();
    
    public static void render(WorldRenderContext context) {
    	
        MinecraftClient client = ClancyModUtil.INSTANCE.MC;
        if (client.world == null || client.player == null || !ClancyModMenu.xray) {
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
        	return;
        }
        
        Camera camera = context.camera();
        MatrixStack matrixStack = context.matrixStack();
        
//        VertexConsumerProvider.Immediate buffers = (Immediate) context.consumers();
        
        targetPos.clear();
        
        BlockPos playerPos = client.player.getBlockPos();
        
        int renderDist = ClancyModMenu.scan_radius;
        for (int x = -renderDist; x <= renderDist; x++) {
            for (int y = -renderDist; y <= renderDist; y++) {
                for (int z = -renderDist; z <= renderDist; z++) {
                    BlockPos pos = playerPos.add(x, y, z);
                    Block block = client.world.getBlockState(pos).getBlock();
                    if (TARGET_BLOCKS.contains(block)) {
                        targetPos.add(pos.toImmutable());
                    }
                }
            }
        }
        
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.getBuffer();
        RenderSystem.disableDepthTest();
        RenderSystem.disableCull();
        RenderSystem.setShader(GameRenderer::getPositionColorProgram);
        RenderSystem.lineWidth(3.0f);
        
        Vec3d camPos = camera.getPos();
        float alpha = 0.7f;
        for(BlockPos blockPos: targetPos) {
        	Box box = new Box(blockPos).expand(0.01);
        	float[] color = getBlockColor(client.world.getBlockState(blockPos).getBlock());
        	 buffer.begin(VertexFormat.DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);
        	WorldRenderer.drawBox(matrixStack, buffer, box.offset(-camPos.x, -camPos.y, -camPos.z), color[0], color[1], color[2], alpha);
        	tessellator.draw();
        }
        
        RenderSystem.enableCull();
        RenderSystem.enableDepthTest();
    }
        
    private static float[] getBlockColor(Block block) {
        if (block == Blocks.DIAMOND_ORE || block == Blocks.DEEPSLATE_DIAMOND_ORE) {
            return new float[]{0, 1, 1};
        } else if (block == Blocks.GOLD_ORE || block == Blocks.DEEPSLATE_GOLD_ORE) {
            return new float[]{1, 1, 0};
        } else if (block == Blocks.IRON_ORE || block == Blocks.DEEPSLATE_IRON_ORE) {
            return new float[]{0.8f, 0.8f, 0.8f};
        } else if (block == Blocks.COAL_ORE || block == Blocks.DEEPSLATE_COAL_ORE) {
            return new float[]{0.2f, 0.2f, 0.2f};
        } else if (block == Blocks.EMERALD_ORE || block == Blocks.DEEPSLATE_EMERALD_ORE) {
            return new float[]{0, 1, 0};
        } else if (block == Blocks.REDSTONE_ORE || block == Blocks.DEEPSLATE_REDSTONE_ORE) {
            return new float[]{1, 0, 0};
        } else if (block == Blocks.LAPIS_ORE || block == Blocks.DEEPSLATE_LAPIS_ORE) {
            return new float[]{0, 0, 1};
        } else if (block == Blocks.ANCIENT_DEBRIS) {
            return new float[]{1, 0.5f, 0};
        } else {
            return new float[]{1, 1, 1};
        }
    }

}
