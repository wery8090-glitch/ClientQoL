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
        int y = 40;
        for (int index = 0; index < ModuleRegistry.COUNT; index++) {
            addToggle(x, y, width, index);
            y += 23;
        }

        addDrawableChild(ButtonWidget.builder(Text.translatable("q.action.reset"), button -> {
            a.C = b.a();
            rebuild();
        }).dimensions(x, y + 10, width, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.translatable("q.action.close"), button -> close())
                .dimensions(x, y + 36, width, 20).build());
    }

    private void addToggle(int x, int y, int width, int index) {
        String key = "q.module." + index + ".title";
        ButtonWidget[] holder = new ButtonWidget[1];
        holder[0] = ButtonWidget.builder(Text.empty(), clicked -> {
            boolean next = !ModuleRegistry.enabled(a.C, index);
            ModuleRegistry.setEnabled(a.C, index, next);
            a.C.b();
            update(holder[0], key, next);
        }).dimensions(x, y, width, 20).build();
        update(holder[0], key, ModuleRegistry.enabled(a.C, index));
        addDrawableChild(holder[0]);
    }

    private void update(ButtonWidget button, String key, boolean enabled) {
        button.setMessage(Text.translatable(key).append(": ")
                .append(Text.translatable(enabled ? "q.state.on" : "q.state.off")));
    }

    private void rebuild() {
        clearChildren();
        init();
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 16, 0xFFFFFF);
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
