package com.lota.lotacrit.init;

import com.lota.lotacrit.LotaCritMod;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class LotaCritAttributes {
    public static final DeferredRegister<Attribute> ATTRIBUTES =
            DeferredRegister.create(ForgeRegistries.ATTRIBUTES, LotaCritMod.MOD_ID);

    public static final RegistryObject<Attribute> CRITICAL_CHANCE = ATTRIBUTES.register(
            "critical_chance",
            () -> new RangedAttribute("attribute.name.lotacrit.critical_chance", 0.0D, -1024.0D, 1024.0D).setSyncable(true)
    );

    public static final RegistryObject<Attribute> CRITICAL_DAMAGE = ATTRIBUTES.register(
            "critical_damage",
            () -> new RangedAttribute("attribute.name.lotacrit.critical_damage", 0.0D, -1024.0D, 1024.0D).setSyncable(true)
    );

    private LotaCritAttributes() {
    }

    public static void addPlayerAttributes(EntityAttributeModificationEvent event) {
        event.add(EntityType.PLAYER, CRITICAL_CHANCE.get());
        event.add(EntityType.PLAYER, CRITICAL_DAMAGE.get());
    }
}
