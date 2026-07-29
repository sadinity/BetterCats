package com.sadinity.bettercats.appearance;

import com.sadinity.bettercats.BetterCats;
import com.sadinity.bettercats.appearance.asset.AppearanceAsset;
import com.sadinity.bettercats.appearance.asset.AssetType;
import com.sadinity.bettercats.appearance.registry.AssetRegistry;

public class Appearances {

    public static void initialize() {

        AssetRegistry.register(
                new AppearanceAsset(
                        AssetType.COAT,
                        BetterCats.id("coat/all_black"),
                        BetterCats.id("textures/entity/cat/body/all_black.png")
                )
        );

        AssetRegistry.register(
                new AppearanceAsset(
                        AssetType.COAT,
                        BetterCats.id("coat/calico"),
                        BetterCats.id("textures/entity/cat/body/calico.png")
                )
        );

        AssetRegistry.register(
                new AppearanceAsset(
                        AssetType.EYE_COLOR,
                        BetterCats.id("eyes/default"),
                        BetterCats.id("textures/entity/cat/eyes/cat_eyes2.png")
                )
        );
        AssetRegistry.register(
                new AppearanceAsset(
                        AssetType.EYE_COLOR,
                        BetterCats.id("eyes/1"),
                        BetterCats.id("textures/entity/cat/eyes/cat_eyes2.png")
                )
        );

        AssetRegistry.register(
                new AppearanceAsset(
                        AssetType.EYE_COLOR,
                        BetterCats.id("eyes/2"),
                        BetterCats.id("textures/entity/cat/eyes/cat_eyes3.png")
                )
        );

        AssetRegistry.register(
                new AppearanceAsset(
                        AssetType.EYE_COLOR,
                        BetterCats.id("eyes/3"),
                        BetterCats.id("textures/entity/cat/eyes/cat_eyes4.png")
                )
        );
        BetterCats.LOGGER.info(
                "Registered " + AssetRegistry.getAssets().size() + " asset(s)."
        );
    }
}