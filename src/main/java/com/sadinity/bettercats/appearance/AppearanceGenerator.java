package com.sadinity.bettercats.appearance;

import com.sadinity.bettercats.appearance.asset.AppearanceAsset;
import com.sadinity.bettercats.appearance.asset.AssetType;
import com.sadinity.bettercats.appearance.registry.AssetRegistry;
import net.minecraft.util.math.random.Random;

import java.util.List;

public class AppearanceGenerator {

    public static CatAppearanceData generate(Random random) {

        CatAppearanceData appearance = new CatAppearanceData();

        List<AppearanceAsset> coats = AssetRegistry.getAssets(AssetType.COAT);

        if (!coats.isEmpty()) {
            AppearanceAsset coat = coats.get(random.nextInt(coats.size()));
            appearance.setCoat(coat.getId());

        }

        List<AppearanceAsset> eyeColors = AssetRegistry.getAssets(AssetType.EYE_COLOR);

        if (!eyeColors.isEmpty()) {
            AppearanceAsset eyeColor = eyeColors.get(random.nextInt(eyeColors.size()));
            appearance.setEyeColor(eyeColor.getId());
        }


        List<AppearanceAsset> eyeShapes = AssetRegistry.getAssets(AssetType.EYE_SHAPE);

        if (!eyeShapes.isEmpty()) {
            AppearanceAsset eyeShape = eyeShapes.get(random.nextInt(eyeShapes.size()));
            appearance.setEyeShape(eyeShape.getId());
        }


        List<AppearanceAsset> tails = AssetRegistry.getAssets(AssetType.TAIL);

        if (!tails.isEmpty()) {
            AppearanceAsset tail = tails.get(random.nextInt(tails.size()));
            appearance.setTail(tail.getId());
        }


        List<AppearanceAsset> ears = AssetRegistry.getAssets(AssetType.EARS);

        if (!ears.isEmpty()) {
            AppearanceAsset earsAsset = ears.get(random.nextInt(ears.size()));
            appearance.setEars(earsAsset.getId());
        }


        List<AppearanceAsset> snouts = AssetRegistry.getAssets(AssetType.SNOUT);

        if (!snouts.isEmpty()) {
            AppearanceAsset snout = snouts.get(random.nextInt(snouts.size()));
            appearance.setSnout(snout.getId());
        }


        List<AppearanceAsset> furs = AssetRegistry.getAssets(AssetType.FUR);

        if (!furs.isEmpty()) {
            AppearanceAsset fur = furs.get(random.nextInt(furs.size()));
            appearance.setFur(fur.getId());
        }

        return appearance;
    }
}