package com.isacofff.clientbase.modules.features;
import com.isacofff.clientbase.Category;
import com.isacofff.clientbase.modules.Module;
public class NoDynamicFOV extends Module {
 public static boolean enabled = false;
 public NoDynamicFOV() { super("NoDynamicFOV", "Prevents sprinting and hand movement from changing your field of view.", Category.PvP); }
 @Override public void onEnable() { enabled = true; }
 @Override public void onDisable() { enabled = false; }
}
