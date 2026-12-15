package com.isacofff.clientbase.modules.features;

import com.isacofff.clientbase.Category;
import com.isacofff.clientbase.modules.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings;

/**
 * Applies a reversible low-effects preset to reduce rendering load.
 * Original options are restored when the module is disabled.
 */
public class PerformanceMode extends Module {
    private int oldRenderDistance;
    private int oldParticleSetting;
    private boolean oldFancyGraphics;
    private boolean oldEntityShadows;
    private boolean captured;

    public PerformanceMode() {
        super("Performance Mode", Category.FPS);
        this.description = "Uses shorter render distance and simpler effects to improve FPS.";
    }

    @Override
    public void onEnable() {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc == null || mc.gameSettings == null) return;
        GameSettings settings = mc.gameSettings;

        oldRenderDistance = settings.renderDistanceChunks;
        oldParticleSetting = settings.particleSetting;
        oldFancyGraphics = settings.fancyGraphics;
        oldEntityShadows = settings.entityShadows;
        captured = true;

        // Use the normal option setter for render distance so the renderer and
        // multiplayer client settings receive the same update as a user change.
        settings.setOptionFloatValue(GameSettings.Options.RENDER_DISTANCE,
                6.0F - settings.renderDistanceChunks);
        settings.particleSetting = 2;
        settings.fancyGraphics = false;
        settings.entityShadows = false;
        settings.saveOptions();
        super.onEnable();
    }

    @Override
    public void onDisable() {
        Minecraft mc = Minecraft.getMinecraft();
        if (captured && mc != null && mc.gameSettings != null) {
            GameSettings settings = mc.gameSettings;
            settings.setOptionFloatValue(GameSettings.Options.RENDER_DISTANCE,
                    (float) oldRenderDistance - settings.renderDistanceChunks);
            settings.particleSetting = oldParticleSetting;
            settings.fancyGraphics = oldFancyGraphics;
            settings.entityShadows = oldEntityShadows;
            settings.saveOptions();
        }
        captured = false;
        super.onDisable();
    }
}
