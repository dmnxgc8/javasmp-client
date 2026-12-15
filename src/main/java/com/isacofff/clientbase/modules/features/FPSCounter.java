package com.isacofff.clientbase.modules.features;
import com.isacofff.clientbase.Category;
import com.isacofff.clientbase.modules.Module;
public class FPSCounter extends Module {
 public static boolean enabled = false;
 public FPSCounter() { super("FPS Counter", "Shows the current client frame rate on the HUD.", Category.HUD); }
 @Override public void onEnable() { enabled = true; }
 @Override public void onDisable() { enabled = false; }
}
