package com.cerbon.bosses_of_mass_destruction.client.network;

import com.cerbon.bosses_of_mass_destruction.block.custom.VoidBlossomBlock;
import com.cerbon.bosses_of_mass_destruction.block.custom.VoidLilyBlockEntity;
import com.cerbon.bosses_of_mass_destruction.entity.custom.gauntlet.GauntletEntity;
import com.cerbon.bosses_of_mass_destruction.entity.custom.void_blossom.VoidBlossomEntity;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.network.Network;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.VecUtils;
import com.cerbon.bosses_of_mass_destruction.item.custom.ChargedEnderPearlEntity;
import com.cerbon.bosses_of_mass_destruction.packet.custom.*;
import com.cerbon.bosses_of_mass_destruction.structure.structure_repair.ObsidilithStructureRepair;
import com.cerbon.bosses_of_mass_destruction.structure.structure_repair.VoidBlossomStructureRepair;
import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import com.cerbon.bosses_of_mass_destruction.util.VecId;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.client.network.event.RegisterClientPayloadHandlersEvent;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public final class BMDClientPacketHandlers {
    private BMDClientPacketHandlers() {
    }

    public static void register() {
        Network.registerClientHandler(BlindnessS2CPacket.class, packet -> {
            Minecraft client = Minecraft.getInstance();
            ClientLevel level = client.level;
            if (level == null) {
                return;
            }
            client.execute(() -> {
                Entity entity = level.getEntity(packet.entityId());
                List<Player> players = Arrays.stream(packet.playerIds())
                        .mapToObj(level::getEntity)
                        .filter(e -> e instanceof Player)
                        .map(e -> (Player) e)
                        .toList();
                if (entity instanceof GauntletEntity gauntletEntity) {
                    gauntletEntity.clientBlindnessHandler.handlePlayerEffects(players);
                }
            });
        });

        Network.registerClientHandler(ChangeHitboxS2CPacket.class, packet -> {
            Minecraft client = Minecraft.getInstance();
            ClientLevel level = client.level;
            if (level == null) {
                return;
            }
            client.execute(() -> {
                Entity entity = level.getEntity(packet.entityId());
                if (entity instanceof GauntletEntity gauntletEntity) {
                    if (packet.open()) {
                        gauntletEntity.hitboxHelper.setOpenHandHitbox();
                    } else {
                        gauntletEntity.hitboxHelper.setClosedFistHitbox();
                    }
                }
            });
        });

        Network.registerClientHandler(ChargedEnderPearlS2CPacket.class, packet -> {
            Minecraft client = Minecraft.getInstance();
            client.execute(() -> ChargedEnderPearlEntity.handlePearlImpact(packet.pos()));
        });

        Network.registerClientHandler(HealS2CPacket.class, packet -> {
            Minecraft client = Minecraft.getInstance();
            ClientLevel level = client.level;
            if (level == null) {
                return;
            }
            client.execute(() -> VoidBlossomBlock.handleVoidBlossomHeal(level, packet.source(), packet.dest()));
        });

        Network.registerClientHandler(ObsidilithReviveS2CPacket.class, packet -> {
            Minecraft client = Minecraft.getInstance();
            ClientLevel level = client.level;
            if (level == null) {
                return;
            }
            client.execute(() -> ObsidilithStructureRepair.handleObsidilithRevivePacket(packet.pos(), level));
        });

        Network.registerClientHandler(PlaceS2CPacket.class, packet -> {
            Minecraft client = Minecraft.getInstance();
            client.execute(() -> VoidBlossomBlock.handleVoidBlossomPlace(packet.pos()));
        });

        Network.registerClientHandler(SendDeltaMovementS2CPacket.class, packet -> {
            Minecraft client = Minecraft.getInstance();
            LocalPlayer localPlayer = client.player;
            if (localPlayer == null) {
                return;
            }
            client.execute(() -> localPlayer.setDeltaMovement(packet.deltaMovement()));
        });

        Network.registerClientHandler(SendParticleS2CPacket.class, packet -> {
            Minecraft client = Minecraft.getInstance();
            ClientLevel level = client.level;
            if (level == null) {
                return;
            }
            client.execute(() -> VoidLilyBlockEntity.spawnVoidLilyParticles(level, VecUtils.asVec3(packet.pos()), packet.dir()));
        });

        Network.registerClientHandler(SendVec3S2CPacket.class, packet -> {
            Minecraft client = Minecraft.getInstance();
            ClientLevel level = client.level;
            VecId vecId = VecId.fromInt(packet.id());
            if (level == null || vecId == null) {
                return;
            }
            client.execute(() -> vecId.effectHandler.get().clientHandler(level, packet.pos()));
        });

        Network.registerClientHandler(SpikeS2CPacket.class, packet -> {
            Minecraft client = Minecraft.getInstance();
            client.execute(() -> {
                ClientLevel clientLevel = client.level;
                if (clientLevel == null) {
                    return;
                }
                Entity entity = clientLevel.getEntity(packet.id());
                if (entity instanceof VoidBlossomEntity voidBlossomEntity) {
                    packet.spikePositions().forEach(voidBlossomEntity.clientSpikeHandler::addSpike);
                }
            });
        });

        Network.registerClientHandler(VoidBlossomReviveS2CPacket.class, packet -> {
            Minecraft client = Minecraft.getInstance();
            ClientLevel level = client.level;
            if (level == null) {
                return;
            }
            client.execute(() -> VoidBlossomStructureRepair.handleVoidBlossomRevivePacket(packet.pos(), level));
        });
    }

    @SuppressWarnings("unchecked")
    public static void onRegisterClientPayloads(RegisterClientPayloadHandlersEvent event) {
        for (Map.Entry<Class<?>, Consumer<?>> item : Network.getClientHandlers().entrySet()) {
            registerClientEntry(event, (Class<Object>) item.getKey(), (Consumer<Object>) item.getValue());
        }
    }

    private static <T> void registerClientEntry(RegisterClientPayloadHandlersEvent event, Class<T> packetClass, Consumer<T> handler) {
        Network.Entry<T> entry = Network.getEntry(packetClass);
        event.register(entry.wrapperType(), (payload, ctx) -> {
            try {
                handler.accept(payload.packet());
            } catch (Throwable t) {
                BMDConstants.LOGGER.error("Error handling clientbound packet {}", packetClass.getName(), t);
            }
        });
    }
}
