package com.sadinity.bettercats.appearance.registry;

import com.sadinity.bettercats.appearance.asset.AppearanceAsset;
import com.sadinity.bettercats.appearance.asset.AssetType;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

public class AssetRegistry {

    private static final List<AppearanceAsset> ASSETS = new ArrayList<>();

    public static void register(AppearanceAsset asset) {
        ASSETS.add(asset);
    }

    public static List<AppearanceAsset> getAssets() {
        return ASSETS;
    }

    public static List<AppearanceAsset> getAssets(AssetType type) {

        List<AppearanceAsset> assets = new ArrayList<>();

        for (AppearanceAsset asset : ASSETS) {
            if (asset.getType() == type) {
                assets.add(asset);
            }
        }

        return assets;
    }
    public static AppearanceAsset getAsset(AssetType type, Identifier id) {

        for (AppearanceAsset asset : ASSETS) {
            if (asset.getType() == type && asset.getId().equals(id)) {
                return asset;
            }
        }

        return null;
    }
}