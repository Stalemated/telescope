package com.stalemated.telescope.config;

import com.stalemated.lib.config.SLibConfig;
import com.stalemated.lib.config.SyncedConfigManager;
import com.stalemated.telescope.Telescope;

public final class TelescopeConfigRegistry {
    public static final SyncedConfigManager<TelescopeConfig> CONFIG = SLibConfig.synced(Telescope.MOD_ID, TelescopeConfig.class).build();

    private TelescopeConfigRegistry() {
    }

    public static void register() {
        CONFIG.register();
    }
}
