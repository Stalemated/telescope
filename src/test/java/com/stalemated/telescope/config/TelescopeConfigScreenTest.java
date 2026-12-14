package com.stalemated.telescope.config;

import com.stalemated.lib.compat.yacl.SLibTesting;
import com.stalemated.lib.config.InMemoryConfigManager;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;

class TelescopeConfigScreenTest {
    @Test
    void theConfigScreenBuilds() throws Exception {
        SLibTesting.assertScreenBuilds(
                TelescopeConfigScreen.builder(null, new InMemoryConfigManager<>(new TelescopeConfig(), TelescopeConfig::new, null)),
                Path.of(TelescopeConfigScreenTest.class.getResource("/assets/telescope/lang/en_us.json").toURI())
        );
    }
}
