package com.clancymod.mods;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import com.clancymod.gui.ClancyModMenu;
import com.clancymod.utils.ClancyModUtil;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexRendering;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class XRayMod
{
//    private static List<Block> TARGET_BLOCKS = Arrays.asList(
//            Blocks.DIAMOND_ORE, Blocks.DEEPSLATE_DIAMOND_ORE,
//            Blocks.GOLD_ORE, Blocks.DEEPSLATE_GOLD_ORE,
//            Blocks.IRON_ORE, Blocks.DEEPSLATE_IRON_ORE,
//            Blocks.COAL_ORE, Blocks.DEEPSLATE_COAL_ORE,
//            Blocks.EMERALD_ORE, Blocks.DEEPSLATE_EMERALD_ORE,
//            Blocks.REDSTONE_ORE, Blocks.DEEPSLATE_REDSTONE_ORE,
//            Blocks.LAPIS_ORE, Blocks.DEEPSLATE_LAPIS_ORE
//        );
    
    private static Map<Block, Boolean> TARGET_BLOCKS;
    
    public static Set<BlockPos> targetPos = new HashSet<>();
    
    public static void init() {
    	
    }
    
    public static void render(MatrixStack matrices, VertexConsumer consumer) {
        MinecraftClient client = ClancyModUtil.INSTANCE.MC;
        if (client.world == null || client.player == null || !ClancyModMenu.xray) return;
        
        TARGET_BLOCKS = Map.ofEntries(
        		Map.entry(Blocks.DIAMOND_ORE, ClancyModMenu.diamond_ore),
        		Map.entry(Blocks.DEEPSLATE_DIAMOND_ORE, ClancyModMenu.deepslate_diamond_ore),
        		Map.entry(Blocks.GOLD_ORE, ClancyModMenu.gold_ore),
        		Map.entry(Blocks.DEEPSLATE_GOLD_ORE, ClancyModMenu.deepslate_gold_ore),
        		Map.entry(Blocks.NETHER_GOLD_ORE, ClancyModMenu.nether_gold_ore),
        		Map.entry(Blocks.IRON_ORE, ClancyModMenu.iron_ore),
        		Map.entry(Blocks.DEEPSLATE_IRON_ORE, ClancyModMenu.deepslate_iron_ore),
        		Map.entry(Blocks.REDSTONE_ORE, ClancyModMenu.redstone_ore),
        		Map.entry(Blocks.DEEPSLATE_REDSTONE_ORE, ClancyModMenu.deepslate_redstone_ore),
        		Map.entry(Blocks.COAL_ORE, ClancyModMenu.coal_ore),
        		Map.entry(Blocks.DEEPSLATE_COAL_ORE, ClancyModMenu.deepslate_coal_ore),
        		Map.entry(Blocks.LAPIS_ORE, ClancyModMenu.lapis_ore),
        		Map.entry(Blocks.DEEPSLATE_LAPIS_ORE, ClancyModMenu.deepslate_lapis_ore),
        		Map.entry(Blocks.EMERALD_ORE, ClancyModMenu.emerald_ore),
        		Map.entry(Blocks.DEEPSLATE_EMERALD_ORE, ClancyModMenu.deepslate_emerald_ore),
        		Map.entry(Blocks.CHEST, ClancyModMenu.chest)
        );
        
        BlockPos playerPos = client.player.getBlockPos();
        Camera camera = client.gameRenderer.getCamera();
        
        targetPos.clear();
        
        int renderDist = ClancyModMenu.scan_radius;
        for (int x = -renderDist; x <= renderDist; x++) {
            for (int y = -renderDist; y <= renderDist; y++) {
                for (int z = -renderDist; z <= renderDist; z++) {
                    BlockPos pos = playerPos.add(x, y, z);
                    Block block = client.world.getBlockState(pos).getBlock();
                    if (TARGET_BLOCKS.containsKey(block) && TARGET_BLOCKS.get(block)) {
                        targetPos.add(pos.toImmutable());
                    }
                }
            }
        }

        RenderSystem.lineWidth(3.0f);
        
        Vec3d camPos = camera.getPos();
        float alpha = 0.7f;
        for(BlockPos blockPos: targetPos) {
        	Box box = new Box(blockPos).expand(0.01);
        	float[] color = getBlockColor(client.world.getBlockState(blockPos).getBlock());
        	VertexRendering.drawBox(matrices.peek(), consumer, box.offset(-camPos.x, -camPos.y, -camPos.z), color[0], color[1], color[2], alpha);
        }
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
