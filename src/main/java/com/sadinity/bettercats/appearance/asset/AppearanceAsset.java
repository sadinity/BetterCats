package com.sadinity.bettercats.appearance.asset;

import net.minecraft.util.Identifier;

public class AppearanceAsset {

    private final AssetType type;
    private final Identifier id;
    private final Identifier texture;

    public AppearanceAsset(AssetType type, Identifier id, Identifier texture) {
        this.type = type;
        this.id = id;
        this.texture = texture;
    }

    public AssetType getType() {
        return type;
    }

    public Identifier getId() {
        return id;
    }

    public Identifier getTexture() {
        return texture;
    }
}