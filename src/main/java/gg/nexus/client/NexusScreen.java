package gg.nexus.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class NexusScreen extends Screen {
    private static final int RED = 0xFFE53935;
    private static final int DARK = 0xF20D0D10;
    private static final int PANEL = 0xFF17171C;
    private static final int MUTED = 0xFF9A9AA3;

    private final List<Button> controls = new ArrayList<>();
    private String selectedCategory = "WORLD & LIGHT";
    private int page = 0;
    private static final int PAGE_SIZE = 12;

    public NexusScreen() {
        super(Component.literal("NEXUS"));
    }

    @Override
    protected void init() {
        controls.clear();
        int panelWidth = Math.min(620, this.width - 24);
        int panelHeight = Math.min(430, this.height - 24);
        int left = (this.width - panelWidth) / 2;
        int top = (this.height - panelHeight) / 2;

        int catIndex = 0;
        for (String category : NexusConfig.CATEGORIES.keySet()) {
            final String target = category;
            int col = catIndex % 3;
            int row = catIndex / 3;
            Button button = Button.builder(Component.literal(category), pressed -> {
                selectedCategory = target;
                page = 0;
                rebuildWidgets();
            }).bounds(left + 18 + col * 194, top + 58 + row * 30, 184, 24).build();
            controls.add(addRenderableWidget(button));
            catIndex++;
        }

        List<String> names = new ArrayList<>(NexusConfig.CATEGORIES.get(selectedCategory).keySet());
        int start = page * PAGE_SIZE;
        int end = Math.min(names.size(), start + PAGE_SIZE);
        int contentTop = top + 130;
        for (int i = start; i < end; i++) {
            String module = names.get(i);
            int local = i - start;
            int col = local / 6;
            int row = local % 6;
            Button button = Button.builder(moduleLabel(module), pressed -> {
                boolean next = !NexusConfig.MODULES.getOrDefault(module, false);
                NexusConfig.MODULES.put(module, next);
                NexusConfig.CATEGORIES.get(selectedCategory).put(module, next);
                pressed.setMessage(moduleLabel(module));
                NexusConfig.save();
            }).bounds(left + 22 + col * 290, contentTop + row * 34, 270, 27).build();
            controls.add(addRenderableWidget(button));
        }

        int maxPage = Math.max(0, (names.size() - 1) / PAGE_SIZE);
        addRenderableWidget(Button.builder(Component.literal("PREVIOUS"), b -> {
            page = Math.max(0, page - 1);
            rebuildWidgets();
        }).bounds(left + 22, top + panelHeight - 48, 120, 26).build()).active = page > 0;

        addRenderableWidget(Button.builder(Component.literal("NEXT"), b -> {
            page = Math.min(maxPage, page + 1);
            rebuildWidgets();
        }).bounds(left + 150, top + panelHeight - 48, 120, 26).build()).active = page < maxPage;

        addRenderableWidget(Button.builder(Component.literal("CLOSE"), button -> onClose())
                .bounds(left + panelWidth - 142, top + panelHeight - 48, 120, 26).build());
    }

    private static Component moduleLabel(String module) {
        boolean enabled = NexusConfig.MODULES.getOrDefault(module, false);
        return Component.literal((enabled ? "●  " : "○  ") + module);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        int panelWidth = Math.min(620, this.width - 24);
        int panelHeight = Math.min(430, this.height - 24);
        int left = (this.width - panelWidth) / 2;
        int top = (this.height - panelHeight) / 2;

        graphics.fill(0, 0, this.width, this.height, 0x99000000);
        graphics.fill(left, top, left + panelWidth, top + panelHeight, DARK);
        graphics.fill(left, top, left + panelWidth, top + 3, RED);
        graphics.fill(left + 12, top + 10, left + panelWidth - 12, top + 43, PANEL);
        graphics.text(this.font, Component.literal("NEXUS"), left + 24, top + 18, 0xFFFFFFFF);
        graphics.text(this.font, Component.literal("VISUAL CLIENT  /  26.2"), left + 115, top + 18, RED);
        graphics.text(this.font, Component.literal(selectedCategory), left + 22, top + 116, 0xFFFFFFFF);
        graphics.text(this.font, Component.literal("Right Shift  •  Open / close"), left + 22,
                top + panelHeight - 16, MUTED);
        super.extractRenderState(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
