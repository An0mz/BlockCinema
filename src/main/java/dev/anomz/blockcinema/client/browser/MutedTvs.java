package dev.anomz.blockcinema.client.browser;

import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;

import org.jetbrains.annotations.Nullable;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import dev.anomz.blockcinema.client.JsonFile;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.LevelResource;

/**
 * The TVs this player muted, so they stay muted when they play again: after walking away, rejoining or
 * restarting the game. Kept on this computer in {@code config/blockcinema/muted.json}, keyed by the
 * server (or singleplayer world), the dimension and the screen's origin.
 */
final class MutedTvs {
    static final int MAX_ENTRIES = 500;

    private final Path file;
    private final Set<String> muted = new LinkedHashSet<>();
    private boolean loaded;

    MutedTvs(Path file) {
        this.file = file;
    }

    boolean contains(Level level, BlockPos origin) {
        String key = key(level, origin);
        if (key == null) {
            return false;
        }
        load();
        return muted.contains(key);
    }

    void set(Level level, BlockPos origin, boolean mute) {
        String key = key(level, origin);
        if (key == null) {
            return;
        }
        load();
        boolean changed = mute ? muted.add(key) : muted.remove(key);
        if (!changed) {
            return;
        }
        while (muted.size() > MAX_ENTRIES) {
            muted.remove(muted.iterator().next());
        }
        save();
    }

    /** Where {@code origin} is, across worlds; null when the world can't be told apart. */
    @Nullable
    private static String key(Level level, BlockPos origin) {
        String world = world();
        return world == null ? null
                : world + "|" + level.dimension().location() + "|" + origin.getX() + "," + origin.getY() + "," + origin.getZ();
    }

    @Nullable
    private static String world() {
        Minecraft minecraft = Minecraft.getInstance();
        MinecraftServer local = minecraft.getSingleplayerServer();
        if (local != null) {
            Path folder = local.getWorldPath(LevelResource.ROOT).toAbsolutePath().normalize().getFileName();
            return folder == null ? null : "world:" + folder;
        }
        ServerData server = minecraft.getCurrentServer();
        return server == null ? null : "server:" + server.ip.toLowerCase(Locale.ROOT);
    }

    private void load() {
        if (loaded) {
            return;
        }
        loaded = true;
        JsonFile.read(file, "Couldn't read the muted TVs", json -> {
            Set<String> saved = new LinkedHashSet<>();
            json.getAsJsonArray("muted").forEach(entry -> saved.add(entry.getAsString()));
            return saved;
        }).ifPresent(muted::addAll);
    }

    private void save() {
        JsonArray list = new JsonArray();
        muted.forEach(list::add);
        JsonObject json = new JsonObject();
        json.add("muted", list);
        JsonFile.write(file, json, "Couldn't save the muted TVs");
    }
}
