package com.diegodzms.hitboxvisualizer.client;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

@Mod.EventBusSubscriber(modid = "hitboxvisualizer", bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class ClientEvents {
    
    private static final Minecraft mc = Minecraft.getInstance();
    
    @SubscribeEvent
    public static void onRenderLevel(RenderLevelStageEvent event) {
        if (!com.diegodzms.hitboxvisualizer.HitboxVisualizerConfig.COMMON.enableHitboxVisualization.get()) {
            return;
        }
        
        if (mc.level == null || mc.player == null) return;
        
        if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_ENTITIES) {
            var poseStack = event.getPoseStack();
            
            for (Entity entity : mc.level.entitiesForRendering()) {
                if (entity != mc.player && entity instanceof LivingEntity) {
                    HitboxRenderer.renderHitbox(poseStack, entity, event.getPartialTick());
                }
            }
        }
    }
}
