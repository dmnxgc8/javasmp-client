package net.minecraft.client.gui;

import java.io.IOException;
import java.util.ArrayList;

import com.isacofff.clientbase.Category;
import com.isacofff.clientbase.Client;
import com.isacofff.clientbase.modules.Module;
import com.isacofff.clientbase.settings.Setting;
import com.isacofff.clientbase.settings.Setting.BooleanSetting;
import com.isacofff.clientbase.settings.Setting.ModeSetting;
import com.isacofff.clientbase.settings.Setting.NumberSetting;

public class ClickGuiScreen extends GuiScreen {

    private static final int BLACK = 0xF20B0D10;
    private static final int PANEL = 0xF21B1E24;
    private static final int PANEL_ALT = 0xFF252A31;
    private static final int WHITE = 0xFFF4F5F7;
    private static final int MUTED = 0xFF9AA1AC;
    private static final int ACCENT = 0xFFB8C2D1;
    private static final int ON = 0xFF879B79;
    private static final int OFF = 0xFF555B64;

    private Category selectedCategory = Category.HUD;
    private int panelX, panelY, panelWidth, panelHeight;
    private int sidebarWidth = 112;
    private int scrollOffset = 0;
    private String searchText = "";
    private boolean searchFocused = false;

    @Override
    public void initGui() {
        panelWidth = Math.min(520, this.width - 24);
        panelHeight = Math.min(310, this.height - 24);
        panelX = (this.width - panelWidth) / 2;
        panelY = (this.height - panelHeight) / 2;
        scrollOffset = 0;
        searchText = "";
        searchFocused = false;
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawRect(0, 0, width, height, 0x99000000);

        drawRect(panelX + 3, panelY + 3, panelX + panelWidth + 3, panelY + panelHeight + 3, 0x66000000);
        drawRect(panelX, panelY, panelX + panelWidth, panelY + panelHeight, BLACK);
        drawRect(panelX, panelY, panelX + panelWidth, panelY + 34, PANEL_ALT);
        drawRect(panelX, panelY + 33, panelX + panelWidth, panelY + 35, ACCENT);

        fontRendererObj.drawString("JAVA SMP CLIENT", panelX + 13, panelY + 12, WHITE);
        fontRendererObj.drawString("MODULES  /  RIGHT SHIFT", panelX + panelWidth - 150, panelY + 12, MUTED);

        int sideX = panelX + 1;
        int sideY = panelY + 36;
        drawRect(sideX, sideY, panelX + sidebarWidth, panelY + panelHeight - 1, PANEL);

        Category[] categories = Category.values();
        for (int i = 0; i < categories.length; ++i) {
            Category category = categories[i];
            int cy = sideY + 10 + i * 25;
            boolean selected = category == selectedCategory;
            if (selected) {
                drawRect(sideX + 6, cy - 4, panelX + sidebarWidth - 7, cy + 17, PANEL_ALT);
                drawRect(sideX + 6, cy - 4, sideX + 8, cy + 17, ACCENT);
            }
            String label = category.name().toUpperCase();
            fontRendererObj.drawString(label, sideX + 15, cy + 2, selected ? WHITE : MUTED);
            int count = Client.manager == null ? 0 : Client.manager.getModulesByCategory(category).size();
            String countText = Integer.toString(count);
            fontRendererObj.drawString(countText, panelX + sidebarWidth - 20 - fontRendererObj.getStringWidth(countText), cy + 2, MUTED);
        }

        int contentX = panelX + sidebarWidth + 15;
        int contentY = panelY + 49;
        int contentWidth = panelWidth - sidebarWidth - 28;
        fontRendererObj.drawString(selectedCategory.name().toUpperCase() + " MODULES", contentX, contentY, WHITE);
        fontRendererObj.drawString("Left click: toggle     Right click: settings", contentX, contentY + 14, MUTED);
        drawRect(contentX + contentWidth - 122, contentY - 5, contentX + contentWidth, contentY + 12, searchFocused ? 0xFF343A43 : PANEL_ALT);
        String searchLabel = searchText.length() == 0 ? "Search modules..." : searchText;
        fontRendererObj.drawString(searchLabel, contentX + contentWidth - 116, contentY, searchText.length() == 0 ? MUTED : WHITE);

        ArrayList<Module> modules = Client.manager == null ? new ArrayList<Module>() : Client.manager.getModulesByCategory(selectedCategory);
        int rowY = contentY + 34 - scrollOffset;
        int visibleBottom = panelY + panelHeight - 27;

        for (Module module : modules) {
            if (!matchesSearch(module)) continue;
            int rowBottom = rowY + 24;
            if (rowBottom >= contentY + 29 && rowY <= visibleBottom) {
                drawRect(contentX, rowY, contentX + contentWidth, rowBottom, module.isEnabled() ? 0xFF303A36 : PANEL);
                drawRect(contentX, rowY, contentX + 3, rowBottom, module.isEnabled() ? ON : OFF);
                fontRendererObj.drawString(module.getName(), contentX + 10, rowY + 4, WHITE);
                String state = module.isEnabled() ? "ON" : "OFF";
                int stateWidth = fontRendererObj.getStringWidth(state);
                fontRendererObj.drawString(state, contentX + contentWidth - stateWidth - 35, rowY + 4, module.isEnabled() ? ON : MUTED);
                drawRect(contentX + contentWidth - 25, rowY + 3, contentX + contentWidth - 7, rowY + 21, PANEL_ALT);
                fontRendererObj.drawString(module.open ? "-" : "+", contentX + contentWidth - 19, rowY + 8, ACCENT);

                if (module.open && module.getSettings() != null) {
                    int settingY = rowBottom;
                    for (Setting<?> setting : module.getSettings()) {
                        if (settingY + 19 >= contentY + 29 && settingY <= visibleBottom) {
                            drawRect(contentX + 5, settingY, contentX + contentWidth - 5, settingY + 18, 0xFF202329);
                            String value = String.valueOf(setting.getValue());
                            fontRendererObj.drawString(setting.getName(), contentX + 12, settingY + 5, MUTED);
                            fontRendererObj.drawString(value, contentX + contentWidth - fontRendererObj.getStringWidth(value) - 13, settingY + 5, WHITE);
                        }
                        settingY += 19;
                    }
                    rowY = settingY;
                } else {
                    rowY = rowBottom + 3;
                }
            } else {
                rowY = rowBottom + 3;
                if (module.open && module.getSettings() != null) rowY += module.getSettings().size() * 19;
            }
        }

        drawRect(panelX + 1, panelY + panelHeight - 23, panelX + panelWidth - 1, panelY + panelHeight - 1, PANEL_ALT);
        fontRendererObj.drawString("Original monochrome UI  •  1.12.2", panelX + 12, panelY + panelHeight - 15, MUTED);
        fontRendererObj.drawString("ESC  CLOSE", panelX + panelWidth - 67, panelY + panelHeight - 15, WHITE);

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        int searchX = panelX + sidebarWidth + 15 + (panelWidth - sidebarWidth - 28) - 122;
        int searchY = panelY + 49 - 5;
        if (mouseButton == 0 && mouseX >= searchX && mouseX <= searchX + 122 && mouseY >= searchY && mouseY <= searchY + 17) {
            searchFocused = true;
            return;
        }
        searchFocused = false;
        if (mouseButton == 0 && mouseX >= panelX + 1 && mouseX <= panelX + sidebarWidth && mouseY >= panelY + 46) {
            int index = (mouseY - (panelY + 46)) / 25;
            if (index >= 0 && index < Category.values().length) {
                selectedCategory = Category.values()[index];
                scrollOffset = 0;
            }
            return;
        }

        int contentX = panelX + sidebarWidth + 15;
        int contentY = panelY + 49;
        int contentWidth = panelWidth - sidebarWidth - 28;
        ArrayList<Module> modules = Client.manager == null ? new ArrayList<Module>() : Client.manager.getModulesByCategory(selectedCategory);
        int rowY = contentY + 34 - scrollOffset;

        for (Module module : modules) {
            if (!matchesSearch(module)) continue;
            int rowBottom = rowY + 24;
            if (mouseX >= contentX && mouseX <= contentX + contentWidth && mouseY >= rowY && mouseY <= rowBottom) {
                if (mouseButton == 1 || mouseX >= contentX + contentWidth - 28) {
                    module.open = !module.open;
                } else {
                    module.toggle();
                }
                return;
            }
            rowY = rowBottom + 3;
            if (module.open && module.getSettings() != null) {
                for (Setting<?> setting : module.getSettings()) {
                    if (mouseX >= contentX && mouseX <= contentX + contentWidth && mouseY >= rowY && mouseY <= rowY + 18 && mouseButton == 0) {
                        if (setting instanceof BooleanSetting) {
                            ((BooleanSetting) setting).toggle();
                        } else if (setting instanceof ModeSetting) {
                            ((ModeSetting) setting).cycle();
                        } else if (setting instanceof NumberSetting) {
                            NumberSetting number = (NumberSetting) setting;
                            double next = number.getValue() + number.getIncrement();
                            if (next > number.getMax()) next = number.getMin();
                            number.setValue(next);
                        }
                        return;
                    }
                    rowY += 19;
                }
            }
        }
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        if (keyCode == 1) {
            mc.displayGuiScreen(null);
            return;
        }
        if (searchFocused) {
            if (keyCode == 14 && searchText.length() > 0) {
                searchText = searchText.substring(0, searchText.length() - 1);
                return;
            }
            if (typedChar >= 32 && typedChar < 127 && searchText.length() < 28) {
                searchText += typedChar;
                return;
            }
        }
        super.keyTyped(typedChar, keyCode);
    }

    private boolean matchesSearch(Module module) {
        if (searchText.length() == 0) return true;
        String query = searchText.toLowerCase();
        return module.getName().toLowerCase().contains(query) || module.getDescription().toLowerCase().contains(query);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
