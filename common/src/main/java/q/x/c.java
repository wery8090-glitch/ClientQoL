package q.x;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class c extends Screen {
    private final Screen parent;

    public c(Screen parent) {
        super(Text.translatable("q.d"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int width = 260;
        int x = this.width / 2 - width / 2;
        int y = 48;

        addToggle(x, y, width, "q.option.remove_invisibility", () -> a.C.q, value -> a.C.q = value);
        addToggle(x, y += 28, width, "q.option.invisible_outline", () -> a.C.r, value -> a.C.r = value);

        addDrawableChild(ButtonWidget.builder(Text.translatable("q.action.reset"), button -> {
            a.C = b.a();
            rebuild();
        }).dimensions(x, y += 40, width, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.translatable("q.action.close"), button -> close())
                .dimensions(x, y += 26, width, 20).build());
    }

    private void addToggle(int x, int y, int width, String key, 取布尔 get, 设布尔 set) {
        ButtonWidget[] holder = new ButtonWidget[1];
        holder[0] = ButtonWidget.builder(Text.empty(), clicked -> {
            set.set(!get.get());
            a.C.b();
            update(holder[0], key, get.get());
        }).dimensions(x, y, width, 20).build();
        ButtonWidget button = holder[0];
        update(button, key, get.get());
        addDrawableChild(button);
    }

    private void update(ButtonWidget button, String key, boolean enabled) {
        button.setMessage(Text.translatable(key).append(": ")
                .append(Text.translatable(enabled ? "q.state.on" : "q.state.off")));
    }

    private void rebuild() {
        clearChildren();
        init();
    }

    private interface 取布尔 { boolean get(); }
    private interface 设布尔 { void set(boolean value); }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 20, 0xFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() {
        client.setScreen(parent);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
