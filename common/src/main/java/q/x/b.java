package q.x;

import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class b {
    public boolean q = false;
    public boolean r = true;
    public boolean s = false;
    public boolean t = false;
    public boolean u = true;
    public boolean v = false;
    public boolean w = false;
    public boolean z = false;
    private transient Path f;
    public static b a;

    private static Path c() {
        try {
            return (Path) FabricLoader.getInstance().getClass()
                    .getMethod(e.a(60,62,47,24,54,53,61,54,62,29,54,40))
                    .invoke(FabricLoader.getInstance());
        } catch (Exception x) {
            return Path.of(e.a(42,117,49,42,62,45));
        }
    }

    public static b a() {
        Path p = c().resolve(e.a(42,117,49,40,52,53));
        b config = new b();
        boolean indexed = false;
        try {
            if (Files.exists(p)) {
                for (String line : Files.readAllLines(p)) {
                    String value = line.trim();
                    if (value.isEmpty() || value.startsWith("#") || value.equals("[modules]")) continue;
                    int separator = value.indexOf(':');
                    if (separator < 0) separator = value.indexOf('=');
                    if (separator <= 0) continue;
                    String key = value.substring(0, separator).trim();
                    boolean enabled = Boolean.parseBoolean(value.substring(separator + 1).trim());
                    if (key.startsWith("module.")) {
                        try {
                            ModuleRegistry.setEnabled(config, Integer.parseInt(key.substring(7)), enabled);
                            indexed = true;
                        } catch (NumberFormatException ignored) { }
                    } else if (key.length() == 1) {
                        switch (key.charAt(0)) {
                            case 'a' -> config.q = enabled;
                            case 'b' -> config.r = enabled;
                            case 'c' -> config.s = enabled;
                            case 'd' -> config.t = enabled;
                            case 'e' -> config.u = enabled;
                            case 'f' -> config.v = enabled;
                            case 'g' -> config.w = enabled;
                            case 'h' -> config.z = enabled;
                        }
                    }
                }
            }
        } catch (Exception ignored) { }
        config.f = p;
        a = config;
        if (!indexed) config.b();
        return config;
    }

    public void b() {
        if (f == null) return;
        try {
            Files.createDirectories(f.getParent());
            StringBuilder out = new StringBuilder("[modules]\n");
            for (int i = 0; i < ModuleRegistry.COUNT; i++) {
                out.append("module.").append(i).append(':')
                        .append(ModuleRegistry.enabled(this, i)).append('\n');
            }
            Files.writeString(f, out);
        } catch (IOException ignored) { }
    }
}
