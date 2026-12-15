package com.isacofff.clientbase.modules.features;
import com.isacofff.clientbase.Category;
import com.isacofff.clientbase.modules.Module;
public class CompassHUD extends Module {
 public static boolean enabled = false;
 public CompassHUD() { super("Compass", "Displays the direction you are facing.", Category.HUD); }
 @Override public void onEnable() { enabled = true; }
 @Override public void onDisable() { enabled = false; }
}
