package com.stalemated.telescope.config;

import com.stalemated.lib.compat.yacl.builder.YaclCategoryBuilder;
import com.stalemated.lib.compat.yacl.builder.YaclScreenBuilder;
import com.stalemated.lib.config.ConfigManager;
import com.stalemated.telescope.Telescope;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class TelescopeConfigScreen {
    private TelescopeConfigScreen() {
    }

    public static Screen create(Screen parent) {
        return builder(parent, TelescopeConfigRegistry.CONFIG).generateScreen();
    }

    static YaclScreenBuilder builder(Screen parent, ConfigManager<TelescopeConfig> config) {
        return YaclScreenBuilder.create(parent, Component.translatable("telescope.config.title"), Telescope.MOD_ID)
                .category(config, "general", YaclCategoryBuilder::autoGenerate);
    }
}
