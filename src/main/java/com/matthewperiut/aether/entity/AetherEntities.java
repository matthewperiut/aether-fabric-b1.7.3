package com.matthewperiut.aether.entity;

import com.matthewperiut.aether.entity.living.*;
import com.matthewperiut.aether.entity.projectile.*;
import com.matthewperiut.aether.entity.special.EntityCloudParachute;
import com.matthewperiut.aether.entity.special.EntityFloatingBlock;
import com.matthewperiut.aether.entity.special.EntityMiniCloud;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.modificationstation.stationapi.api.event.entity.EntityRegisterEvent;
import net.modificationstation.stationapi.api.event.registry.EntityHandlerRegistryEvent;
import net.modificationstation.stationapi.api.event.registry.MobHandlerRegistryEvent;
import net.modificationstation.stationapi.api.registry.Registry;

import static com.matthewperiut.aether.Aether.NAMESPACE;

public class AetherEntities {

    @EventListener
    public void registerEntities(EntityRegisterEvent event) {
        event.register(NAMESPACE.id("AechorPlant"), EntityAechorPlant.class);
        event.register(NAMESPACE.id("Aerbunny"), EntityAerbunny.class);
        event.register(NAMESPACE.id("Aerwhale"), EntityAerwhale.class);
        event.register(NAMESPACE.id("Cockatrice"), EntityCockatrice.class);
        event.register(NAMESPACE.id("FlyingCow"), EntityFlyingCow.class);
        event.register(NAMESPACE.id("Mimic"), EntityMimic.class);
        event.register(NAMESPACE.id("Minicloud"), EntityMiniCloud.class);
        event.register(NAMESPACE.id("Moa"), EntityMoa.class);
        event.register(NAMESPACE.id("Slider"), EntitySlider.class);
        event.register(NAMESPACE.id("Phyg"), EntityPhyg.class);
        event.register(NAMESPACE.id("Sheepuff"), EntitySheepuff.class);
        event.register(NAMESPACE.id("Swet"), EntitySwet.class);
        event.register(NAMESPACE.id("Valkyrie"), EntityValkyrie.class);
        event.register(NAMESPACE.id("Sentry"), EntitySentry.class);
        event.register(NAMESPACE.id("Whirlwind"), EntityWhirly.class);
        event.register(NAMESPACE.id("Zephyr"), EntityZephyr.class);

        event.register(NAMESPACE.id("FireMonster"), EntityFireMonster.class);
        event.register(NAMESPACE.id("FireMinion"), EntityFireMinion.class);

        event.register(NAMESPACE.id("AetherLightning"), EntityAetherLightning.class);
        event.register(NAMESPACE.id("FlamingArrow"), EntityFlamingArrow.class);
        event.register(NAMESPACE.id("ZephyrSnowball"), EntityZephyrSnowball.class);
        event.register(NAMESPACE.id("PoisonNeedle"), EntityPoisonNeedle.class);
        event.register(NAMESPACE.id("PoisonDart"), EntityDartPoison.class);
        event.register(NAMESPACE.id("GoldenDart"), EntityDartGolden.class);
        event.register(NAMESPACE.id("EnchantedDart"), EntityDartEnchanted.class);
        event.register(NAMESPACE.id("CloudParachute"), EntityCloudParachute.class);
        event.register(NAMESPACE.id("FloatingBlock"), EntityFloatingBlock.class);
        event.register(NAMESPACE.id("FiroBall"), EntityFiroBall.class);
        event.register(NAMESPACE.id("HomeShot"), EntityHomeShot.class);
        event.register(NAMESPACE.id("LightningKnife"), EntityLightningKnife.class);
        event.register(NAMESPACE.id("NotchWave"), EntityNotchWave.class);
    }

    /*
     */

    @EventListener
    public void registerMobHandlers(MobHandlerRegistryEvent event) {
        //Registry.register(event.registry, MOD_ID.id("claysoldier"), EntityClayMan::new);
        Registry.register(event.registry, NAMESPACE.id("AechorPlant"), EntityAechorPlant::new);
        Registry.register(event.registry, NAMESPACE.id("Aerbunny"), EntityAerbunny::new);
        Registry.register(event.registry, NAMESPACE.id("Aerwhale"), EntityAerwhale::new);
        Registry.register(event.registry, NAMESPACE.id("Cockatrice"), EntityCockatrice::new);
        Registry.register(event.registry, NAMESPACE.id("FlyingCow"), EntityFlyingCow::new);
        Registry.register(event.registry, NAMESPACE.id("Mimic"), EntityMimic::new);
        Registry.register(event.registry, NAMESPACE.id("Minicloud"), EntityMiniCloud::new);
        Registry.register(event.registry, NAMESPACE.id("Moa"), EntityMoa::new);
        Registry.register(event.registry, NAMESPACE.id("Slider"), EntitySlider::new);
        Registry.register(event.registry, NAMESPACE.id("Phyg"), EntityPhyg::new);
        Registry.register(event.registry, NAMESPACE.id("Sheepuff"), EntitySheepuff::new);
        Registry.register(event.registry, NAMESPACE.id("Swet"), EntitySwet::new);
        Registry.register(event.registry, NAMESPACE.id("Valkyrie"), EntityValkyrie::new);
        Registry.register(event.registry, NAMESPACE.id("Sentry"), EntitySentry::new);

        Registry.register(event.registry, NAMESPACE.id("Whirlwind"), EntityWhirly::new);
        Registry.register(event.registry, NAMESPACE.id("Zephyr"), EntityZephyr::new);

        Registry.register(event.registry, NAMESPACE.id("FireMonster"), EntityFireMonster::new);
        Registry.register(event.registry, NAMESPACE.id("FireMinion"), EntityFireMinion::new);

    }

    @EventListener
    public void registerEntityHandlers(EntityHandlerRegistryEvent event) {
        Registry.register(event.registry, NAMESPACE.id("AetherLightning"), EntityAetherLightning::new);
        Registry.register(event.registry, NAMESPACE.id("FlamingArrow"), EntityFlamingArrow::new);
        Registry.register(event.registry, NAMESPACE.id("ZephyrSnowball"), EntityZephyrSnowball::new);
        Registry.register(event.registry, NAMESPACE.id("PoisonNeedle"), EntityPoisonNeedle::new);
        Registry.register(event.registry, NAMESPACE.id("PoisonDart"), EntityDartPoison::new);
        Registry.register(event.registry, NAMESPACE.id("GoldenDart"), EntityDartGolden::new);
        Registry.register(event.registry, NAMESPACE.id("EnchantedDart"), EntityDartEnchanted::new);
        Registry.register(event.registry, NAMESPACE.id("CloudParachute"), EntityCloudParachute::new);
        Registry.register(event.registry, NAMESPACE.id("FloatingBlock"), EntityFloatingBlock::new);
        Registry.register(event.registry, NAMESPACE.id("FiroBall"), EntityFiroBall::new);
        Registry.register(event.registry, NAMESPACE.id("LightningKnife"), EntityLightningKnife::new);
        Registry.register(event.registry, NAMESPACE.id("NotchWave"), EntityNotchWave::new);
        Registry.register(event.registry, NAMESPACE.id("HomeShot"), EntityHomeShot::new);
    }
}
