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
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

@Mod(BossesOfMassDestruction.MOD_ID)
public final class BossesOfMassDestruction {
    public static final String MOD_ID = BMDConstants.MOD_ID;

    public BossesOfMassDestruction(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, BMDConfig.SPEC);
        modEventBus.addListener(BMDConfig::onConfigLoading);
        modEventBus.addListener(BMDConfig::onConfigReloading);

        BMDAttachments.register(modEventBus);
        BMDSounds.register(modEventBus);
        BMDParticles.register(modEventBus);
        BMDBlocks.register(modEventBus);
        BMDBlockEntities.register(modEventBus);
        BMDItems.register(modEventBus);
        BMDCreativeModeTabs.register(modEventBus);
        BMDStructures.register(modEventBus);
        BMDEntities.register(modEventBus);
        BMDModEvents.register(modEventBus);

        Network.registerPacket(
                MultipartEntityInteractionC2SPacket.type(),
                MultipartEntityInteractionC2SPacket.class,
                MultipartEntityInteractionC2SPacket.STREAM_CODEC,
                MultipartEntityInteractionC2SPacket::handle
        );
        BMDPackets.register();
        modEventBus.addListener(Network::onRegisterPayloads);

        BMDEvents.register();
        NeoForge.EVENT_BUS.addListener((LevelTickEvent.Post event) -> LevelEventScheduler.get(event.getLevel()).updateEvents());
    }
}
