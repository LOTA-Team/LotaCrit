package com.lota.lotacrit;

import com.lota.lotacrit.config.LotaCritConfig;
import com.lota.lotacrit.init.LotaCritAttributes;
import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(LotaCritMod.MOD_ID)
public class LotaCritMod {
    public static final String MOD_ID = "lotacrit";
    public static final Logger LOGGER = LogUtils.getLogger();

    public LotaCritMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        LotaCritAttributes.ATTRIBUTES.register(modEventBus);
        modEventBus.addListener(LotaCritMod::onEntityAttributeModification);
        FMLJavaModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, LotaCritConfig.SPEC);
        MinecraftForge.EVENT_BUS.register(new com.lota.lotacrit.handler.VanillaCriticalHitHandler());
        MinecraftForge.EVENT_BUS.register(new com.lota.lotacrit.handler.EpicFightCriticalHitHandler());
    }

    private static void onEntityAttributeModification(EntityAttributeModificationEvent event) {
        LotaCritAttributes.addPlayerAttributes(event);
    }
}
