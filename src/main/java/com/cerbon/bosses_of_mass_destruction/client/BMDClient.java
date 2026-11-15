package com.cerbon.bosses_of_mass_destruction.client;

import com.cerbon.bosses_of_mass_destruction.BossesOfMassDestruction;
import com.cerbon.bosses_of_mass_destruction.attachment.saved_data.LevelChunkBlockCache;
import com.cerbon.bosses_of_mass_destruction.client.network.BMDClientPacketHandlers;
import com.cerbon.bosses_of_mass_destruction.client.particle.BMDParticlePipelines;
import com.cerbon.bosses_of_mass_destruction.client.particle.BMDParticleProviders;
import com.cerbon.bosses_of_mass_destruction.client.particle.ClientParticleSpawner;
import com.cerbon.bosses_of_mass_destruction.client.render.BMDRenderers;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.event.LevelEventScheduler;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.particle.ClientParticleBuilder;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.network.Network;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = BossesOfMassDestruction.MOD_ID, dist = Dist.CLIENT)
public final class BMDClient {
    public BMDClient(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);

        ClientParticleBuilder.setSpawner(ClientParticleSpawner::spawn);
        Network.setClientSender((payload, ignoreCheck) -> {
            ClientPacketListener connection = Minecraft.getInstance().getConnection();
            if (connection != null && (ignoreCheck || connection.hasChannel(payload.type()))) {
                ClientPacketDistributor.sendToServer(payload);
            }
        });
        BMDClientPacketHandlers.register();

        modEventBus.addListener(BMDRenderers::onRegisterRenderers);
        modEventBus.addListener(BMDParticleProviders::onRegisterParticleProviders);
        modEventBus.addListener(BMDParticlePipelines::onRegisterPipelines);
        modEventBus.addListener(BMDClientPacketHandlers::onRegisterClientPayloads);

        NeoForge.EVENT_BUS.addListener((ClientPlayerNetworkEvent.LoggingIn event) -> {
            LevelEventScheduler.resetClient();
            LevelChunkBlockCache.resetClient();
        });
    }
}
