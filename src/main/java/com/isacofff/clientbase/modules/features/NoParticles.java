package com.isacofff.clientbase.modules.features;

import com.isacofff.clientbase.Category;
import com.isacofff.clientbase.modules.Module;

/** Suppresses client-side particle effects while enabled. */
public class NoParticles extends Module {
    public static boolean enabled = false;

    public NoParticles() {
        super("NoParticles", Category.Render);
        this.description = "Hides client-side particles, including explosion particles.";
    }

    @Override
    public void onEnable() {
        enabled = true;
        super.onEnable();
    }

    @Override
    public void onDisable() {
        enabled = false;
        super.onDisable();
    }
}
