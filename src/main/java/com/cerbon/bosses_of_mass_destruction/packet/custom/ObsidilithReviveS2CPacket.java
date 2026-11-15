package com.cerbon.bosses_of_mass_destruction.packet.custom;

import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.PacketUtils;
import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;

public class ObsidilithReviveS2CPacket {
    public static final Identifier CHANNEL = Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "obsidilith_revive_s2c_packet");
    public static final StreamCodec<FriendlyByteBuf, ObsidilithReviveS2CPacket> STREAM_CODEC = StreamCodec.ofMember(ObsidilithReviveS2CPacket::write, ObsidilithReviveS2CPacket::new);

    private final Vec3 pos;

    public ObsidilithReviveS2CPacket(Vec3 pos) {
        this.pos = pos;
    }

    public ObsidilithReviveS2CPacket(FriendlyByteBuf buf) {
        this.pos = PacketUtils.readVec3(buf);
    }

    public void write(FriendlyByteBuf buf) {
        PacketUtils.writeVec3(buf, this.pos);
    }

    public Vec3 pos() {
        return pos;
    }

    public static CustomPacketPayload.Type<CustomPacketPayload> type() {
        return new CustomPacketPayload.Type<>(CHANNEL);
    }
}
