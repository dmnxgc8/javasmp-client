package com.isacofff.clientbase.modules.features;
import com.isacofff.clientbase.Category;
import com.isacofff.clientbase.modules.Module;
public class Zoom extends Module {
 public static boolean enabled = false;
 public Zoom() { super("Zoom", "Reduces the field of view while enabled.", Category.Utility); }
 @Override public void onEnable() { enabled = true; }
 @Override public void onDisable() { enabled = false; }
}
