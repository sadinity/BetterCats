package com.sadinity.bettercats;

import com.sadinity.bettercats.render.texture.TextureLoader;
import net.fabricmc.api.ModInitializer;
import com.sadinity.bettercats.appearance.Appearances;
import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BetterCats implements ModInitializer {
	public static final String MOD_ID = "bettercats";


	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		Appearances.initialize();
		LOGGER.info("Better Cats initialized!");
	}

	public static Identifier id(String path) {
		return new Identifier(MOD_ID, path);
	}
}
