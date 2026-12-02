package q.x;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import java.lang.reflect.Proxy;
public final class e {
    private static final int K = 91;
    private e() {}
    static String a(int... v) { char[] r = new char[v.length]; for (int i=0;i<v.length;i++) r[i]=(char)(v[i]^K); return new String(r); }
    public static void e() {
        try {
            Class<?> c = Class.forName(a(53,62,47,117,61,58,57,41,50,56,54,56,117,61,58,57,41,50,56,117,58,43,50,117,56,55,50,62,53,47,117,62,45,62,53,47,117,55,50,61,62,56,34,56,55,62,117,45,106,117,24,55,50,62,53,47,15,50,56,48,30,45,62,53,47,40));
            Object event = c.getField(a(30,21,31,4,24,23,18,30,21,15,4,15,18,24,16)).get(null);
            for (var m : event.getClass().getMethods()) if (m.getName().equals(a(41,62,60,50,40,47,62,41)) && m.getParameterCount()==1) {
                Class<?> type = m.getParameterTypes()[0];
                Object callback = Proxy.newProxyInstance(type.getClassLoader(), new Class[]{type}, (p, x, v) -> { if (v != null && v.length > 0) a.b((MinecraftClient) v[0]); return null; });
                m.invoke(event, callback); return;
            }
        } catch (Throwable ignored) {}
    }
    public static boolean d(Object self) {
        if (!(self instanceof PlayerEntity player)) return false;
        MinecraftClient client = MinecraftClient.getInstance();
        return player != client.player && b.a != null && b.a.r && b(player);
    }
    public static void c(Object player, String field) {
        try {
            Class<?> c = Class.forName(a(53,62,47,117,54,50,53,62,56,41,58,61,47,117,56,55,58,40,40,4,109,99,99,107));
            Object x = c.getField(field).get(null);
            for (var m : player.getClass().getMethods()) if (m.getName().equals(a(41,62,54,52,45,62,8,47,58,47,46,40,30,61,61,62,56,47)) && m.getParameterCount()==1) { m.invoke(player,x); return; }
        } catch (Throwable ignored) {}
    }
    public static boolean b(Object player) {
        try {
            Class<?> c = Class.forName(a(53,62,47,117,54,50,53,62,56,41,58,61,47,117,56,55,58,40,40,4,109,99,99,107));
            Object x = c.getField(a(61,50,62,55,63,4,99,98,98,108)).get(null);
            for (var m : player.getClass().getMethods()) if (m.getName().equals(a(54,62,47,51,52,63,4,109,107,110,98)) && m.getParameterCount()==1) return (Boolean)m.invoke(player,x);
        } catch (Throwable ignored) {}
        return false;
    }
}
