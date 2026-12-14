package com.isacofff.clientbase.modules.features;

import com.isacofff.clientbase.Category;
import com.isacofff.clientbase.modules.Module;

/** Shows the nearest primed TNT fuse in the in-game HUD. */
public class TNTCountdown extends Module {
    public static boolean enabled = false;

    public TNTCountdown() {
        super("TNT Countdown", Category.Render);
        this.description = "Displays the nearest primed TNT fuse.";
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
