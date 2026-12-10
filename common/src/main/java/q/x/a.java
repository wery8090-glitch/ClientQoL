package q.x;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.text.Text;

public final class a implements ClientModInitializer {
    public static b C;
    private static KeyBinding aa;
    private static KeyBinding ac;

    @Override
    public void onInitializeClient() {
        C = b.a();
        aa = d.ad();
        ac = d.af();
        e.e();
    }

    public static void b(MinecraftClient client) {
        int s = (int) (System.nanoTime() ^ 91) & 3;
        switch (s) {
            case 0, 1, 2, 3 -> {
                while (aa.wasPressed()) client.setScreen(new c(client.currentScreen));
                while (ac.wasPressed()) {
                    ModuleRegistry.setEnabled(C, 0, !ModuleRegistry.enabled(C, 0));
                    C.b();
                    if (client.player != null) client.player.sendMessage(Text.literal(e.a(20,21,12,0,20,21,12,1)), true);
                }
                if (ModuleRegistry.enabled(C, 0) && client.player != null) {
                    e.c(client.player, e.a(61,50,62,55,63,4,99,98,98,110));
                    e.c(client.player, e.a(61,50,62,55,63,4,110,98,107,99));
                }
            }
            default -> { }
        }
    }
}
