package com.isacofff.clientbase.modules.features;
import com.isacofff.clientbase.Category;
import com.isacofff.clientbase.modules.Module;
public class SpeedDisplay extends Module {
 public static boolean enabled = false;
 public SpeedDisplay() { super("Speed Display", "Shows horizontal movement speed in blocks per second.", Category.HUD); }
 @Override public void onEnable() { enabled = true; }
 @Override public void onDisable() { enabled = false; }
}
