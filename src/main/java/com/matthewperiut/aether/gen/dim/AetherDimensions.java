package com.matthewperiut.aether.gen.dim;

import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.world.dimension.Dimension;
import net.modificationstation.stationapi.api.event.registry.DimensionRegistryEvent;
import net.modificationstation.stationapi.api.mod.entrypoint.Entrypoint;
import net.modificationstation.stationapi.api.mod.entrypoint.EventBusPolicy;
import net.modificationstation.stationapi.api.registry.DimensionContainer;
import net.modificationstation.stationapi.api.registry.DimensionRegistry;
import net.modificationstation.stationapi.api.util.Identifier;
import net.modificationstation.stationapi.api.util.Namespace;
import net.modificationstation.stationapi.api.util.Null;

import static com.matthewperiut.aether.Aether.NAMESPACE;

@Entrypoint(eventBus = @EventBusPolicy(registerInstance = false))
public class AetherDimensions {
    public static Identifier THE_AETHER;

    @EventListener
    public static void registerDimensions(DimensionRegistryEvent event) {
        DimensionRegistry r = event.registry;
        r.register(THE_AETHER = Identifier.of(NAMESPACE, "the_aether"), new DimensionContainer<Dimension>(AetherDimension::new));
    }
}
