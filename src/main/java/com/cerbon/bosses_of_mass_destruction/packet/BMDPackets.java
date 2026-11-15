package com.cerbon.bosses_of_mass_destruction.packet;

import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.network.Network;
import com.cerbon.bosses_of_mass_destruction.packet.custom.*;

public class BMDPackets {
    public void registerPackets() {
        Network.registerPacket(BlindnessS2CPacket.type(), BlindnessS2CPacket.class, BlindnessS2CPacket.STREAM_CODEC, null);
        Network.registerPacket(ChangeHitboxS2CPacket.type(), ChangeHitboxS2CPacket.class, ChangeHitboxS2CPacket.STREAM_CODEC, null);
        Network.registerPacket(ChargedEnderPearlS2CPacket.type(), ChargedEnderPearlS2CPacket.class, ChargedEnderPearlS2CPacket.STREAM_CODEC, null);
        Network.registerPacket(HealS2CPacket.type(), HealS2CPacket.class, HealS2CPacket.STREAM_CODEC, null);
        Network.registerPacket(ObsidilithReviveS2CPacket.type(), ObsidilithReviveS2CPacket.class, ObsidilithReviveS2CPacket.STREAM_CODEC, null);
        Network.registerPacket(PlaceS2CPacket.type(), PlaceS2CPacket.class, PlaceS2CPacket.STREAM_CODEC, null);
        Network.registerPacket(SendDeltaMovementS2CPacket.type(), SendDeltaMovementS2CPacket.class, SendDeltaMovementS2CPacket.STREAM_CODEC, null);
        Network.registerPacket(SendParticleS2CPacket.type(), SendParticleS2CPacket.class, SendParticleS2CPacket.STREAM_CODEC, null);
        Network.registerPacket(SendVec3S2CPacket.type(), SendVec3S2CPacket.class, SendVec3S2CPacket.STREAM_CODEC, null);
        Network.registerPacket(SpikeS2CPacket.type(), SpikeS2CPacket.class, SpikeS2CPacket.STREAM_CODEC, null);
        Network.registerPacket(VoidBlossomReviveS2CPacket.type(), VoidBlossomReviveS2CPacket.class, VoidBlossomReviveS2CPacket.STREAM_CODEC, null);
    }

    public static void register() {
        new BMDPackets().registerPackets();
    }
}
