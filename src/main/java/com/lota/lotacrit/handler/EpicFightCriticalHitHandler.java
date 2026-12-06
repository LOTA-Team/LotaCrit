package com.lota.lotacrit.handler;

import com.lota.lotacrit.api.event.CriticalHitRollEvent;
import com.lota.lotacrit.api.event.CriticalHitTriggeredEvent;
import com.lota.lotacrit.config.LotaCritConfig;
import com.lota.lotacrit.init.LotaCritAttributes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.world.entity.eventlistener.DealDamageEvent;
import yesman.epicfight.world.entity.eventlistener.PlayerEventListener;
import yesman.epicfight.world.entity.eventlistener.PlayerEventListener.EventType;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class EpicFightCriticalHitHandler {
    private static final UUID CRITICAL_DAMAGE_LISTENER_ID = UUID.fromString("d1c5b0d9-e597-48c8-9b3f-36f6e3ddb1f7");
    private static final long CRIT_VISUAL_COOLDOWN_TICKS = 2L;
    private static final Map<UUID, Long> LAST_CRIT_VISUAL_TICK = new ConcurrentHashMap<>();

    @SubscribeEvent
    public void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            attachListener(player);
        }
    }

    @SubscribeEvent
    public void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            attachListener(player);
        }
    }

    @SubscribeEvent
    public void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            attachListener(player);
        }
    }

    @SubscribeEvent
    public void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }

        ServerPlayerPatch playerPatch = EpicFightCapabilities.getEntityPatch(player, ServerPlayerPatch.class);
        if (playerPatch == null) {
            return;
        }

        playerPatch.getEventListener().removeListener(EventType.DEAL_DAMAGE_EVENT_DAMAGE, CRITICAL_DAMAGE_LISTENER_ID);
    }

    private void attachListener(ServerPlayer player) {
        ServerPlayerPatch playerPatch = EpicFightCapabilities.getEntityPatch(player, ServerPlayerPatch.class);
        if (playerPatch == null) {
            return;
        }

        PlayerEventListener eventListener = playerPatch.getEventListener();
        eventListener.removeListener(EventType.DEAL_DAMAGE_EVENT_DAMAGE, CRITICAL_DAMAGE_LISTENER_ID);
        eventListener.addEventListener(EventType.DEAL_DAMAGE_EVENT_DAMAGE, CRITICAL_DAMAGE_LISTENER_ID, this::handleDealDamage);
    }

    private void handleDealDamage(DealDamageEvent.Damage event) {
        ServerPlayer player = event.getPlayerPatch().getOriginal();
        float baseDamage = event.getForgeEvent().getAmount();
        if (baseDamage <= 0.0F) {
            return;
        }

        double criticalChance = LotaCritConfig.BASE_CRITICAL_CHANCE.get()
                + player.getAttributeValue(LotaCritAttributes.CRITICAL_CHANCE.get());
        double criticalDamagePercent = LotaCritConfig.BASE_CRITICAL_DAMAGE.get()
                + player.getAttributeValue(LotaCritAttributes.CRITICAL_DAMAGE.get());

        CriticalHitRollEvent rollEvent = new CriticalHitRollEvent(
                player,
                event.getTarget(),
                event.getDamageSource(),
                baseDamage,
                criticalChance,
                criticalDamagePercent
        );

        if (MinecraftForge.EVENT_BUS.post(rollEvent)) {
            return;
        }

        double clampedChance = Mth.clamp(rollEvent.getCriticalChance(), 0.0D, 100.0D);
        double clampedDamagePercent = Math.max(0.0D, rollEvent.getCriticalDamagePercent());
        boolean guaranteed = rollEvent.isGuaranteed();
        boolean isCriticalHit = guaranteed || player.getRandom().nextDouble() < clampedChance / 100.0D;
        if (!isCriticalHit) {
            return;
        }

        float bonusDamage = (float) (baseDamage * (clampedDamagePercent / 100.0D));
        float totalDamage = baseDamage + bonusDamage;
        event.getForgeEvent().setAmount(totalDamage);

        if (shouldPlayCriticalVisuals(player)) {
            player.level().playSound(
                    null,
                    player.getX(),
                    player.getY(),
                    player.getZ(),
                    SoundEvents.PLAYER_ATTACK_CRIT,
                    player.getSoundSource(),
                    1.0F,
                    1.0F
            );
            player.crit(event.getTarget());
        }

        MinecraftForge.EVENT_BUS.post(new CriticalHitTriggeredEvent(
                player,
                event.getTarget(),
                event.getDamageSource(),
                baseDamage,
                bonusDamage,
                totalDamage,
                clampedChance,
                clampedDamagePercent,
                guaranteed
        ));
    }

    private boolean shouldPlayCriticalVisuals(ServerPlayer player) {
        long currentTick = player.level().getGameTime();
        UUID playerId = player.getUUID();
        Long lastTick = LAST_CRIT_VISUAL_TICK.get(playerId);
        if (lastTick != null && currentTick - lastTick < CRIT_VISUAL_COOLDOWN_TICKS) {
            return false;
        }
        LAST_CRIT_VISUAL_TICK.put(playerId, currentTick);
        return true;
    }
}
