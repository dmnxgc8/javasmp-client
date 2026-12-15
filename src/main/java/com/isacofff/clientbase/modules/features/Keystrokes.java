package com.isacofff.clientbase.modules.features;
import com.isacofff.clientbase.Category;
import com.isacofff.clientbase.modules.Module;
public class Keystrokes extends Module {
 public static boolean enabled = false;
 public Keystrokes() { super("Keystrokes", "Displays WASD and jump key states on the HUD.", Category.HUD); }
 @Override public void onEnable() { enabled = true; }
 @Override public void onDisable() { enabled = false; }
}
