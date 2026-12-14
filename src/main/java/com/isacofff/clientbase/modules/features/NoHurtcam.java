package com.isacofff.clientbase.modules.features;

import com.isacofff.clientbase.Category;
import com.isacofff.clientbase.modules.Module;

/** Disables the local camera tilt when the player takes damage. */
public class NoHurtcam extends Module {
    public static boolean enabled = false;

    public NoHurtcam() {
        super("NoHurtcam", Category.Render);
        this.description = "Removes the camera hurt tilt effect.";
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
