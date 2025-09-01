package com.everest.config;

import com.everest.Donation;
import me.fzzyhmstrs.fzzy_config.api.ConfigApiJava;

public class Configs {
    public static DonationConfig config = ConfigApiJava.registerAndLoadConfig(DonationConfig::new);

    public static void init() {}
}
