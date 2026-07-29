package com.sadinity.bettercats.render.entity;

import com.sadinity.bettercats.render.texture.data.TextureRegistry;
import net.minecraft.util.Identifier;

import java.util.Random;

public record CatRenderState(
        Identifier body
) {

    public static CatRenderState random(Random random) {
        return new CatRenderState(
                TextureRegistry.getRandom("body")
        );
    }

}