package com.stalemated.telescope.config;

import com.stalemated.lib.config.LocalConfigManager;
import com.stalemated.lib.config.SLibConfig;
import com.stalemated.telescope.Telescope;

public final class TelescopeConfigRegistry {
    public static final LocalConfigManager<TelescopeConfig> CONFIG = SLibConfig.local(Telescope.MOD_ID, TelescopeConfig.class).build();

    private TelescopeConfigRegistry() {
    }

    public static void register() {
        CONFIG.register();
    }
}
