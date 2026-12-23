package com.matthewperiut.aether.blockentity;

import com.matthewperiut.aether.blockentity.block.BlockEntityEnchanter;
import com.matthewperiut.aether.blockentity.block.BlockEntityFreezer;
import com.matthewperiut.aether.blockentity.block.BlockEntityIncubator;
import com.matthewperiut.aether.blockentity.block.BlockEntityTreasureChest;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.modificationstation.stationapi.api.event.block.entity.BlockEntityRegisterEvent;
import net.modificationstation.stationapi.api.mod.entrypoint.Entrypoint;
import net.modificationstation.stationapi.api.util.Namespace;
import net.modificationstation.stationapi.api.util.Null;

import static com.matthewperiut.aether.Aether.NAMESPACE;

public class AetherBlockEntities {

    @EventListener
    public void registerTileEntities(BlockEntityRegisterEvent event) {
        event.register(NAMESPACE.id("treasure_chest").toString(), BlockEntityTreasureChest.class);
        event.register(NAMESPACE.id("freezer").toString(), BlockEntityFreezer.class);
        event.register(NAMESPACE.id("enchanter").toString(), BlockEntityEnchanter.class);
        event.register(NAMESPACE.id("incubator").toString(), BlockEntityIncubator.class);
    }
}
