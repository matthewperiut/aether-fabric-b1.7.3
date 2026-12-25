package com.matthewperiut.aether;

import com.matthewperiut.aether.network.AerbunnyJumpPacket;
import com.matthewperiut.aether.network.MountInputPacket;
import net.fabricmc.api.ModInitializer;
import net.modificationstation.stationapi.api.util.Namespace;

public class Aether implements ModInitializer {
    @SuppressWarnings("UnstableApiUsage")
    public static final Namespace NAMESPACE = Namespace.resolve();

    @Override
    public void onInitialize() {
        MountInputPacket.register();
        AerbunnyJumpPacket.register();
    }
}
