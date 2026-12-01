package q.x;

public final class e {
    private static final int K = 91;
    private e() {}
    static String a(int... v) {
        char[] r = new char[v.length];
        for (int i = 0; i < v.length; i++) r[i] = (char) (v[i] ^ K);
        return new String(r);
    }
    public static void c(Object player, String field) {
        try {
            Class<?> c = Class.forName(a(53,62,47,117,54,50,53,62,56,41,58,61,47,117,56,55,58,40,40,4,109,99,99,107));
            Object effect = c.getField(field).get(null);
            for (var m : player.getClass().getMethods()) if (m.getName().equals(a(41,62,54,54,41,62,8,47,58,47,46,40)) && m.getParameterCount() == 1) { m.invoke(player, effect); return; }
        } catch (Throwable ignored) { }
    }
    public static boolean b(Object player) {
        try {
            Class<?> c = Class.forName(a(53,62,47,117,54,50,53,62,56,41,58,61,47,117,56,55,58,40,40,4,109,99,99,107));
            Object effect = c.getField(a(61,50,62,55,63,4,99,98,98,108)).get(null);
            for (var m : player.getClass().getMethods()) {
                if (m.getName().equals(a(54,62,47,51,52,63,4,109,107,110,98)) && m.getParameterCount() == 1) {
                    return (Boolean) m.invoke(player, effect);
                }
            }
        } catch (Throwable ignored) { }
        return false;
    }
}
