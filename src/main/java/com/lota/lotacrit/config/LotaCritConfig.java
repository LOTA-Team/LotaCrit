package com.lota.lotacrit.config;

import net.minecraftforge.common.ForgeConfigSpec;

public final class LotaCritConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.DoubleValue BASE_CRITICAL_CHANCE;
    public static final ForgeConfigSpec.DoubleValue BASE_CRITICAL_DAMAGE;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        builder.push("critical_strike");
        BASE_CRITICAL_CHANCE = builder
                .comment("Base critical strike chance in percent.")
                .defineInRange("baseCriticalChance", 10.0D, 0.0D, 1000.0D);
        BASE_CRITICAL_DAMAGE = builder
                .comment("Base bonus damage added by a critical strike in percent of the dealt Epic Fight damage.")
                .defineInRange("baseCriticalDamage", 50.0D, 0.0D, 1000.0D);
        builder.pop();
        SPEC = builder.build();
    }

    private LotaCritConfig() {
    }
}
