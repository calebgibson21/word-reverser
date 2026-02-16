package com.caleb.wordreverse;

import com.caleb.wordreverse.modules.WordReverseModule;
import com.mojang.logging.LogUtils;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;
import org.slf4j.Logger;

public class WordReverseAddon extends MeteorAddon {
    public static final Logger LOG = LogUtils.getLogger();
    public static final Category CATEGORY = new Category("Word Reverser");

    @Override
    public void onInitialize() {
        LOG.info("Initializing Word Reverser addon");

        Modules.get().add(new WordReverseModule());
    }

    @Override
    public void onRegisterCategories() {
        Modules.registerCategory(CATEGORY);
    }

    @Override
    public String getPackage() {
        return "com.caleb.wordreverse";
    }
}
