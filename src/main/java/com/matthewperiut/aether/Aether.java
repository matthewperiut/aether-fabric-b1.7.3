package com.matthewperiut.aether;

import com.matthewperiut.aether.network.AerbunnyJumpPacket;
import com.matthewperiut.aether.network.MountInputPacket;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.modificationstation.stationapi.api.util.Namespace;

public class Aether implements ModInitializer {
    @SuppressWarnings("UnstableApiUsage")
    public static final Namespace NAMESPACE = Namespace.resolve();

    public static boolean OLDSTAPI = false;

    @Override
    public void onInitialize() {
        MountInputPacket.register();
        AerbunnyJumpPacket.register();
        String stapi_version = String.valueOf(FabricLoader.getInstance().getModContainer("station-api-base").get().getMetadata().getVersion());
        if (stapi_version.equals("2.0-alpha.2-1.0.0") || stapi_version.equals("2.0-alpha.1.1-1.0.0") || stapi_version.equals("2.0-alpha.1-1.0.0")) {
            OLDSTAPI = true;
        }
    }
}
