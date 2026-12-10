package q.x;

/** Shared module registry used by the UI, config layer, and runtime hooks. */
public final class ModuleRegistry {
    public static final int COUNT = 8;

    private ModuleRegistry() {}

    public static boolean enabled(b config, int index) {
        return switch (index) {
            case 0 -> config.q;
            case 1 -> config.r;
            case 2 -> config.s;
            case 3 -> config.t;
            case 4 -> config.u;
            case 5 -> config.v;
            case 6 -> config.w;
            case 7 -> config.z;
            default -> false;
        };
    }

    public static void setEnabled(b config, int index, boolean value) {
        switch (index) {
            case 0 -> config.q = value;
            case 1 -> config.r = value;
            case 2 -> config.s = value;
            case 3 -> config.t = value;
            case 4 -> config.u = value;
            case 5 -> config.v = value;
            case 6 -> config.w = value;
            case 7 -> config.z = value;
            default -> { }
        }
    }

    public static boolean[] snapshot(b config) {
        boolean[] values = new boolean[COUNT];
        for (int i = 0; i < COUNT; i++) values[i] = enabled(config, i);
        return values;
    }
}
