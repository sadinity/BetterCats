package com.sadinity.bettercats.render.texture.data;

import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TextureRegistry {

    private static final Map<String, List<Identifier>> TEXTURES =
            new HashMap<>();

    public static void register(String category, Identifier texture) {
        TEXTURES.computeIfAbsent(category, key -> new ArrayList<>()).add(texture);
    }

    public static List<Identifier> get(String category) {
        return TEXTURES.computeIfAbsent(category, key -> new ArrayList<>());
    }

    public static void clear(String category) {
        get(category).clear();
    }

    public static void clearAll() {
        TEXTURES.clear();
    }

    public static Identifier getRandom(String category) {
        List<Identifier> textures = get(category);

        if (textures.isEmpty()) {
            return null;
        }

        return textures.get((int) (Math.random() * textures.size()));
    }
    public static Identifier get(String category, int index) {
        List<Identifier> textures = get(category);

        if (textures.isEmpty()) {
            return null;
        }

        index = Math.max(0, Math.min(index, textures.size() - 1));

        return textures.get(index);
    }
}