package com.lota.lotacrit.api.event;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.eventbus.api.Cancelable;
import net.minecraftforge.eventbus.api.Event;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;

@Cancelable
public class CriticalHitRollEvent extends Event {
    private final ServerPlayer player;
    private final LivingEntity target;
    private final EpicFightDamageSource damageSource;
    private final float dealtDamage;
    private double criticalChance;
    private double criticalDamagePercent;
    private boolean guaranteed;

    public CriticalHitRollEvent(
            ServerPlayer player,
            LivingEntity target,
            EpicFightDamageSource damageSource,
            float dealtDamage,
            double criticalChance,
            double criticalDamagePercent
    ) {
        this.player = player;
        this.target = target;
        this.damageSource = damageSource;
        this.dealtDamage = dealtDamage;
        this.criticalChance = criticalChance;
        this.criticalDamagePercent = criticalDamagePercent;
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

    public float getDealtDamage() {
        return dealtDamage;
    }

    public double getCriticalChance() {
        return criticalChance;
    }

    public void setCriticalChance(double criticalChance) {
        this.criticalChance = criticalChance;
    }

    public void addCriticalChance(double value) {
        this.criticalChance += value;
    }

    public double getCriticalDamagePercent() {
        return criticalDamagePercent;
    }

    public void setCriticalDamagePercent(double criticalDamagePercent) {
        this.criticalDamagePercent = criticalDamagePercent;
    }

    public void addCriticalDamagePercent(double value) {
        this.criticalDamagePercent += value;
    }

    public boolean isGuaranteed() {
        return guaranteed;
    }

    public void setGuaranteed(boolean guaranteed) {
        this.guaranteed = guaranteed;
    }
}
