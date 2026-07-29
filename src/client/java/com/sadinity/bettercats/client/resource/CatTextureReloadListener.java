package com.sadinity.bettercats.client.resource;

import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import com.sadinity.bettercats.BetterCats;
import com.sadinity.bettercats.render.texture.data.TextureRegistry;

public class CatTextureReloadListener implements SimpleSynchronousResourceReloadListener {

    @Override
    public Identifier getFabricId() {
        return new Identifier("bettercats", "cat_textures");
    }

    @Override
    public void reload(ResourceManager manager) {

        TextureRegistry.clear("body");

        manager.findResources(
                "textures/entity/cat/body",
                id -> id.getPath().endsWith(".png")
        ).forEach((id, resource) -> {
            TextureRegistry.register("body", id);
        });

        BetterCats.LOGGER.info(
                "Registered {} body texture(s).",
                TextureRegistry.get("body").size()
        );
    }
}