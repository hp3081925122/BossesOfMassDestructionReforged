package com.cerbon.bosses_of_mass_destruction.client;

import com.cerbon.bosses_of_mass_destruction.attachment.saved_data.LevelChunkBlockCache;
import com.cerbon.bosses_of_mass_destruction.client.network.BMDClientPacketHandlers;
import com.cerbon.bosses_of_mass_destruction.client.particle.BMDParticlePipelines;
import com.cerbon.bosses_of_mass_destruction.client.particle.BMDParticleProviders;
import com.cerbon.bosses_of_mass_destruction.client.particle.ClientParticleSpawner;
import com.cerbon.bosses_of_mass_destruction.client.render.BMDRenderers;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.event.LevelEventScheduler;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.particle.ClientParticleBuilder;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.network.Network;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;

public final class BMDClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientParticleBuilder.setSpawner(ClientParticleSpawner::spawn);
        Network.setClientSender((payload, ignoreCheck) -> {
            if (Minecraft.getInstance().getConnection() != null && (ignoreCheck || ClientPlayNetworking.canSend(payload.type()))) {
                ClientPlayNetworking.send(payload);
            }
        });
        BMDClientPacketHandlers.register();
        BMDClientPacketHandlers.registerClientPayloads();

        BMDParticlePipelines.init();
        BMDRenderers.register();
        BMDParticleProviders.register();

        ClientTickEvents.END_LEVEL_TICK.register(level -> LevelEventScheduler.get(level).updateEvents());
        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> {
            LevelEventScheduler.resetClient();
            LevelChunkBlockCache.resetClient();
        });
    }
}
