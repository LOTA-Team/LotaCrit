package com.lota.lotacrit.handler;

import net.minecraftforge.event.entity.player.CriticalHitEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class VanillaCriticalHitHandler {
    @SubscribeEvent
    public void onCriticalHit(CriticalHitEvent event) {
        if (!event.isVanillaCritical()) {
            return;
        }

        event.setResult(Event.Result.DENY);
        event.setDamageModifier(1.0F);
    }
}
