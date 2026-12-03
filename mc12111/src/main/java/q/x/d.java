package q.x;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.KeyBinding.Category;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

final class d {
    private d() {}

    static KeyBinding ad() {
        return KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "q.a", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_G, Category.MISC));
    }

    static KeyBinding af() {
        return KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "q.c", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_H, Category.MISC));
    }
}
