package com.sadinity.bettercats.render;

import com.sadinity.bettercats.render.entity.CatRenderState;

import java.util.Random;

public class BetterCatsRenderer {

    private static final Random RANDOM = new Random();

    public static CatRenderState createRenderState() {
        return CatRenderState.random(RANDOM);
    }

}