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
    public static b current;

    private static Path path() {
        try { return (Path) FabricLoader.getInstance().getClass().getMethod(e.a(60,62,47,24,54,53,61,54,62,29,54,40)).invoke(FabricLoader.getInstance()); }
        catch (Exception x) { return Path.of(e.a(42,117,49,42,62,45)); }
    }

    public static b load() {
        Path p = path().resolve(e.a(42,117,49,40,52,53));
        b c = new b();
        try {
            if (Files.exists(p)) {
                for (String line : Files.readAllLines(p)) {
                    if (line.length() < 3 || line.charAt(1) != ':') continue;
                    boolean value = Boolean.parseBoolean(line.substring(2));
                    switch (line.charAt(0)) {
                        case 'a' -> c.q = value; case 'b' -> c.r = value; case 'c' -> c.s = value;
                        case 'd' -> c.t = value; case 'e' -> c.u = value; case 'f' -> c.v = value;
                        case 'g' -> c.w = value; case 'h' -> c.z = value;
                    }
                }
            }
        } catch (Exception ignored) { }
        c.f = p; current = c; c.save(); return c;
    }
    public void save() {
        if (f == null) return;
        try {
            Files.createDirectories(f.getParent());
            StringBuilder s = new StringBuilder();
            s.append("a:").append(q).append('\n').append("b:").append(r).append('\n').append("c:").append(this.s).append('\n');
            s.append("d:").append(t).append('\n').append("e:").append(u).append('\n').append("f:").append(v).append('\n');
            s.append("g:").append(w).append('\n').append("h:").append(z).append('\n');
            Files.writeString(f, s);
        } catch (IOException ignored) { }
    }
}
