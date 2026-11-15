package com.cerbon.bosses_of_mass_destruction.packet.custom;

import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;

public class SpikeS2CPacket {
    public static final Identifier CHANNEL = Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "spike_s2c_packet");
    public static final StreamCodec<FriendlyByteBuf, SpikeS2CPacket> STREAM_CODEC = StreamCodec.ofMember(SpikeS2CPacket::write, SpikeS2CPacket::new);

    private final int id;
    private final List<BlockPos> spikePositions;

    public SpikeS2CPacket(int id, List<BlockPos> spikePositions) {
        this.id = id;
        this.spikePositions = spikePositions;
    }

    public SpikeS2CPacket(FriendlyByteBuf buf) {
        this.id = buf.readInt();
        int size = buf.readInt();
        this.spikePositions = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            this.spikePositions.add(buf.readBlockPos());
        }
    }

    public void write(FriendlyByteBuf buf) {
        buf.writeInt(id);
        buf.writeInt(spikePositions.size());
        for (BlockPos spikePos : spikePositions) {
            buf.writeBlockPos(spikePos);
        }
    }

    public int id() {
        return id;
    }

    public List<BlockPos> spikePositions() {
        return spikePositions;
    }

    public static CustomPacketPayload.Type<CustomPacketPayload> type() {
        return new CustomPacketPayload.Type<>(CHANNEL);
    }
}
