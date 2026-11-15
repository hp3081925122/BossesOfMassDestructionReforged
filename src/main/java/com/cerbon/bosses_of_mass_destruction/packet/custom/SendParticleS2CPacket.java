package com.cerbon.bosses_of_mass_destruction.packet.custom;

import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.PacketUtils;
import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;

public class SendParticleS2CPacket {
    public static final Identifier CHANNEL = Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "send_particle_s2c_packet");
    public static final StreamCodec<FriendlyByteBuf, SendParticleS2CPacket> STREAM_CODEC = StreamCodec.ofMember(SendParticleS2CPacket::write, SendParticleS2CPacket::new);

    private final BlockPos pos;
    private final Vec3 dir;

    public SendParticleS2CPacket(BlockPos pos, Vec3 dir) {
        this.pos = pos;
        this.dir = dir;
    }

    public SendParticleS2CPacket(FriendlyByteBuf buf) {
        this.pos = buf.readBlockPos();
        this.dir = PacketUtils.readVec3(buf);
    }

    public void write(FriendlyByteBuf buf) {
        buf.writeBlockPos(this.pos);
        PacketUtils.writeVec3(buf, dir);
    }

    public BlockPos pos() {
        return pos;
    }

    public Vec3 dir() {
        return dir;
    }

    public static CustomPacketPayload.Type<CustomPacketPayload> type() {
        return new CustomPacketPayload.Type<>(CHANNEL);
    }
}
