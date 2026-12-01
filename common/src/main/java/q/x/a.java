package q.x;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.text.Text;
public final class a implements ClientModInitializer {
    public static b C;
    private static KeyBinding aa; private static KeyBinding ac;
    @Override public void onInitializeClient() { C = b.load(); aa = d.ad(); ac = d.af(); ClientTickEvents.END_CLIENT_TICK.register(a::tick); }
    private static void tick(MinecraftClient client) {
        while (aa.wasPressed()) client.setScreen(new c(client.currentScreen));
        while (ac.wasPressed()) { C.q = !C.q; C.save(); if (client.player != null) client.player.sendMessage(Text.literal(e.a(20,21,12,0,20,21,12,1)), true); }
        if (C.q && client.player != null) { e.c(client.player, e.a(61,50,62,55,63,4,99,98,98,110)); e.c(client.player, e.a(61,50,62,55,63,4,110,98,107,99)); }
    }
}
