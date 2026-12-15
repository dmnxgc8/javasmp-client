package com.isacofff.clientbase.modules;

import com.isacofff.clientbase.modules.features.ClickGui;
import com.isacofff.clientbase.modules.features.ExampleModule;
import com.isacofff.clientbase.modules.features.FullBright;
import com.isacofff.clientbase.modules.features.NoParticles;
import com.isacofff.clientbase.modules.features.NoRain;
import com.isacofff.clientbase.modules.features.NoHurtcam;
import com.isacofff.clientbase.modules.features.TNTCountdown;
import com.isacofff.clientbase.modules.features.FPSCounter;
import com.isacofff.clientbase.modules.features.Keystrokes;
import com.isacofff.clientbase.modules.features.SpeedDisplay;
import com.isacofff.clientbase.modules.features.CompassHUD;
import com.isacofff.clientbase.modules.features.Zoom;
import com.isacofff.clientbase.modules.features.NoDynamicFOV;
import com.isacofff.clientbase.modules.features.PerformanceMode;
import com.isacofff.clientbase.Category;

import java.util.ArrayList;

public class Manager {

    public final ArrayList<Module> modules = new ArrayList<>();
    //Add the modules here for them to appear in the ClickGui
    public void init() {
    modules.add(new ClickGui());
    modules.add(new FullBright());
    modules.add(new NoParticles());
    modules.add(new NoRain());
    modules.add(new NoHurtcam());
    modules.add(new TNTCountdown());
    modules.add(new ExampleModule());
    modules.add(new FPSCounter());
    modules.add(new Keystrokes());
    modules.add(new SpeedDisplay());
    modules.add(new CompassHUD());
    modules.add(new Zoom());
    modules.add(new NoDynamicFOV());
    modules.add(new PerformanceMode());
    }

    public void onTick() {
        for (Module m : modules) {
            if (m.isEnabled()) {
                m.onUpdate();
            }
        }
    }

    public ArrayList<Module> getModules() {
        return modules;
    }

    public <T extends Module> T getModule(Class<T> classs) {

        for (Module m : modules) {
            if (classs.isInstance(m)) return classs.cast(m);
        }
        return null;
    }

    public Module getModuleByName(String name) {
        for (Module m : modules) {
            if (m.getName().equalsIgnoreCase(name)) return m;
        }
        return null;
    }

    public ArrayList<Module> getModulesByCategory(Category c) {
        ArrayList<Module> list = new ArrayList<>();
        for (Module m : modules) {
            if (m.getCategory() == c) list.add(m);
        }
        return list;
    }
}
