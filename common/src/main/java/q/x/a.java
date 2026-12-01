package q.x;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.text.Text;
public final class a implements ClientModInitializer {
    public static b CONFIG;
    private static KeyBinding aa;
    private static KeyBinding ac;
    @Override public void onInitializeClient() {
        CONFIG = b.load();
        aa = d.ad();
        ac = d.af();
        ClientTickEvents.END_CLIENT_TICK.register(a::tick);
    }
    private static void tick(MinecraftClient client) {
        while (aa.wasPressed()) client.setScreen(new c(client.currentScreen));
        while (ac.wasPressed()) {
            CONFIG.q = !CONFIG.q;
            CONFIG.save();
            if (client.player != null) client.player.sendMessage(Text.translatable("q.f", CONFIG.q ? "ON" : "OFF"), true);
        }
        if (CONFIG.q && client.player != null) {
            client.player.removeStatusEffect(net.minecraft.entity.effect.StatusEffects.LUCK);
            client.player.removeStatusEffect(net.minecraft.entity.effect.StatusEffects.UNLUCK);
        }
    }
}
