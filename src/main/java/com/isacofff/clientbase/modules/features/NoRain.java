package com.isacofff.clientbase.modules.features;

import com.isacofff.clientbase.Category;
import com.isacofff.clientbase.modules.Module;

/** Hides rain and thunder weather visuals on the local client. */
public class NoRain extends Module {
    public static boolean enabled = false;

    public NoRain() {
        super("NoRain", Category.Render);
        this.description = "Hides rain and thunder weather visuals.";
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
