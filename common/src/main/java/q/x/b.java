package q.x;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class b {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    public boolean q = false;
    public boolean showInvisiblePlayerOutline = true;
    public boolean r = false;
    public boolean s = false;
    public boolean t = true;
    public boolean u = false;
    public boolean v = false;
    public boolean w = false;
    private transient Path file;

    public static b current;


    public static b load() {
        Path p = FabricLoader.getInstance().getConfigDir().resolve("q.json");
        try {
            if (Files.exists(p)) {
                b c = GSON.fromJson(Files.readString(p), b.class);
                if (c != null) { c.file = p; current = c; return c; }
            }
        } catch (Exception ignored) { }
        b c = new b(); c.file = p; current = c; c.save(); return c;
    }
    public void save() {
        if (file == null) return;
        try { Files.createDirectories(file.getParent()); Files.writeString(file, GSON.toJson(this)); }
        catch (IOException ignored) { }
    }
}
