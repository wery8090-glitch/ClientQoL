package q.x;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class c extends Screen {
    private final Screen parent;
    public c(Screen parent) { super(Text.literal("Q")); this.parent = parent; }

    @Override protected void init() {
        int x = width / 2 - 120, y = 42, w = 240;
        addToggle(x, y, "A", () -> a.CONFIG.q, v -> a.CONFIG.q = v);
        addToggle(x, y += 25, "C", () -> a.CONFIG.r, v -> a.CONFIG.r = v);
        addToggle(x, y += 25, "Уменьшить обычные частицы", () -> a.CONFIG.s, v -> a.CONFIG.s = v);
        addToggle(x, y += 25, "Динамический FPS в меню", () -> a.CONFIG.t, v -> a.CONFIG.t = v);
        addToggle(x, y += 25, "Скрывать дождь", () -> a.CONFIG.u, v -> a.CONFIG.u = v);
        addToggle(x, y += 25, "Уменьшить тени сущностей", () -> a.CONFIG.v, v -> a.CONFIG.v = v);
        addToggle(x, y += 25, "Компактный отладочный экран", () -> a.CONFIG.w, v -> a.CONFIG.w = v);
        addDrawableChild(ButtonWidget.builder(Text.literal("Сбросить к безопасным настройкам"), b -> { a.CONFIG = new b(); a.CONFIG.save(); rebuild(); }).dimensions(x, y += 32, w, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Закрыть"), b -> close()).dimensions(x, y += 26, w, 20).build());
    }

    private interface 取布尔 { boolean get(); }
    private interface 设布尔 { void set(boolean value); }
    private void addToggle(int x, int y, String label, 取布尔 get, 设布尔 set) {
        ButtonWidget b = ButtonWidget.builder(Text.empty(), button -> { set.set(!get.get()); a.CONFIG.save(); button.setMessage(Text.literal(label + ": " + (get.get() ? "ON" : "OFF"))); }).dimensions(x, y, 240, 20).build();
        b.setMessage(Text.literal(label + ": " + (get.get() ? "ON" : "OFF"))); addDrawableChild(b);
    }
    private void rebuild() { clearChildren(); init(); }
    @Override public void render(DrawContext ctx, int mouseX, int mouseY, float delta) { renderBackground(ctx, mouseX, mouseY, delta); ctx.drawCenteredTextWithShadow(textRenderer, title, width / 2, 18, 0xFFFFFF); ctx.drawCenteredTextWithShadow(textRenderer, Text.literal(" "), width / 2, height - 18, 0xAAAAAA); super.render(ctx, mouseX, mouseY, delta); }
    @Override public void close() { client.setScreen(parent); }
    @Override public boolean shouldPause() { return false; }
}
