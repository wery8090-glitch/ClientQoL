package q.x;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
public final class c extends Screen {
    private final Screen parent;
    public c(Screen parent) { super(Text.literal(e.a(42))); this.parent = parent; }
    @Override protected void init() {
        int x = width / 2 - 120, y = 42, w = 240;
        addToggle(x, y, "A", () -> a.C.q, v -> a.C.q = v);
        addToggle(x, y += 25, "B", () -> a.C.r, v -> a.C.r = v);
        addToggle(x, y += 25, "C", () -> a.C.s, v -> a.C.s = v);
        addToggle(x, y += 25, "D", () -> a.C.t, v -> a.C.t = v);
        addToggle(x, y += 25, "E", () -> a.C.u, v -> a.C.u = v);
        addToggle(x, y += 25, "F", () -> a.C.v, v -> a.C.v = v);
        addToggle(x, y += 25, "G", () -> a.C.w, v -> a.C.w = v);
        addDrawableChild(ButtonWidget.builder(Text.literal(e.a(83,54,62,54)), z -> { a.C = b.load(); rebuild(); }).dimensions(x, y += 32, w, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal(e.a(24,54,46,53)), z -> close()).dimensions(x, y += 26, w, 20).build());
    }
    private interface 取布尔 { boolean get(); } private interface 设布尔 { void set(boolean value); }
    private void addToggle(int x, int y, String label, 取布尔 get, 设布尔 set) {
        ButtonWidget z = ButtonWidget.builder(Text.empty(), button -> { set.set(!get.get()); a.C.save(); button.setMessage(Text.literal(label + ":" + (get.get() ? "1" : "0"))); }).dimensions(x, y, 240, 20).build();
        z.setMessage(Text.literal(label + ":" + (get.get() ? "1" : "0"))); addDrawableChild(z);
    }
    private void rebuild() { clearChildren(); init(); }
    @Override public void render(DrawContext x, int y, int z, float d) { renderBackground(x, y, z, d); ctx(x); super.render(x, y, z, d); }
    private void ctx(DrawContext x) { x.drawCenteredTextWithShadow(textRenderer, title, width / 2, 18, 0xFFFFFF); }
    @Override public void close() { client.setScreen(parent); }
    @Override public boolean shouldPause() { return false; }
}
