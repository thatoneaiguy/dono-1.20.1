package com.everest.config;

import me.fzzyhmstrs.fzzy_config.annotations.ClientModifiable;
import me.fzzyhmstrs.fzzy_config.config.Config;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;

import static com.everest.Donation.MOD_ID;

public class DonationConfig extends Config {
    public DonationConfig() {
        super(Identifier.of(MOD_ID, "donation_button"));
    }

    @ClientModifiable
    public boolean enabled = true;
}
