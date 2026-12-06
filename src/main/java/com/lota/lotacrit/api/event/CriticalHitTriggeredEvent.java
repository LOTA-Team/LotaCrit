package com.lota.lotacrit.api.event;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.eventbus.api.Event;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;

public class CriticalHitTriggeredEvent extends Event {
    private final ServerPlayer player;
    private final LivingEntity target;
    private final EpicFightDamageSource damageSource;
    private final float baseDamage;
    private final float bonusDamage;
    private final float totalDamage;
    private final double criticalChance;
    private final double criticalDamagePercent;
    private final boolean guaranteed;

    public CriticalHitTriggeredEvent(
            ServerPlayer player,
            LivingEntity target,
            EpicFightDamageSource damageSource,
            float baseDamage,
            float bonusDamage,
            float totalDamage,
            double criticalChance,
            double criticalDamagePercent,
            boolean guaranteed
    ) {
        this.player = player;
        this.target = target;
        this.damageSource = damageSource;
        this.baseDamage = baseDamage;
        this.bonusDamage = bonusDamage;
        this.totalDamage = totalDamage;
        this.criticalChance = criticalChance;
        this.criticalDamagePercent = criticalDamagePercent;
        this.guaranteed = guaranteed;
    }

    public ServerPlayer getPlayer() {
        return player;
    }

    public LivingEntity getTarget() {
        return target;
    }

    public EpicFightDamageSource getDamageSource() {
        return damageSource;
    }

    public float getBaseDamage() {
        return baseDamage;
    }

    public float getBonusDamage() {
        return bonusDamage;
    }

    public float getTotalDamage() {
        return totalDamage;
    }

    public double getCriticalChance() {
        return criticalChance;
    }

    public double getCriticalDamagePercent() {
        return criticalDamagePercent;
    }

    public boolean isGuaranteed() {
        return guaranteed;
    }
}
