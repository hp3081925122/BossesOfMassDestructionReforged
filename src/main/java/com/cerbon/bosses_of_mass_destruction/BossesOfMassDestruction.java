package com.cerbon.bosses_of_mass_destruction;

import com.cerbon.bosses_of_mass_destruction.attachment.BMDAttachments;
import com.cerbon.bosses_of_mass_destruction.block.BMDBlockEntities;
import com.cerbon.bosses_of_mass_destruction.block.BMDBlocks;
import com.cerbon.bosses_of_mass_destruction.config.BMDConfig;
import com.cerbon.bosses_of_mass_destruction.entity.BMDEntities;
import com.cerbon.bosses_of_mass_destruction.event.BMDEvents;
import com.cerbon.bosses_of_mass_destruction.event.BMDModEvents;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.event.LevelEventScheduler;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.network.Network;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.packet.MultipartEntityInteractionC2SPacket;
import com.cerbon.bosses_of_mass_destruction.item.BMDCreativeModeTabs;
import com.cerbon.bosses_of_mass_destruction.item.BMDItems;
import com.cerbon.bosses_of_mass_destruction.packet.BMDPackets;
import com.cerbon.bosses_of_mass_destruction.particle.BMDParticles;
import com.cerbon.bosses_of_mass_destruction.sound.BMDSounds;
import com.cerbon.bosses_of_mass_destruction.structure.BMDStructures;
import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;

public final class BossesOfMassDestruction implements ModInitializer {
    public static final String MOD_ID = BMDConstants.MOD_ID;

    @Override
    public void onInitialize() {
        BMDConfig.load();

        BMDAttachments.register();
        BMDSounds.register();
        BMDParticles.register();
        BMDBlocks.register();
        BMDBlockEntities.register();
        BMDItems.register();
        BMDCreativeModeTabs.register();
        BMDStructures.register();
        BMDEntities.register();
        BMDModEvents.register();

        Network.registerPacket(
                MultipartEntityInteractionC2SPacket.type(),
                MultipartEntityInteractionC2SPacket.class,
                MultipartEntityInteractionC2SPacket.STREAM_CODEC,
                MultipartEntityInteractionC2SPacket::handle
        );
        BMDPackets.register();
        Network.registerPayloads();

        BMDEvents.register();
        ServerTickEvents.END_LEVEL_TICK.register(level -> LevelEventScheduler.get(level).updateEvents());
    }
}
