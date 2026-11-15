package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.packet;

import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.multipart_entities.client.PlayerInteractMultipartEntity;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.multipart_entities.entity.MultipartAwareEntity;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.network.data.PacketContext;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.network.data.Side;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.PacketUtils;
import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public class MultipartEntityInteractionC2SPacket {
    public static final Identifier CHANNEL = Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "multipart_entity_interaction");
    public static final StreamCodec<FriendlyByteBuf, MultipartEntityInteractionC2SPacket> STREAM_CODEC =
            StreamCodec.ofMember(MultipartEntityInteractionC2SPacket::write, MultipartEntityInteractionC2SPacket::new);

    private final int entityId;
    private final String part;
    private final InteractionHand hand;
    private final boolean isSneaking;
    private final PlayerInteractMultipartEntity.InteractionType interactionType;
    private final Vec3 location;

    public MultipartEntityInteractionC2SPacket(
            int entityId,
            String part,
            InteractionHand hand,
            boolean isSneaking,
            PlayerInteractMultipartEntity.InteractionType interactionType,
            Vec3 location
    ) {
        this.entityId = entityId;
        this.part = part;
        this.hand = hand;
        this.isSneaking = isSneaking;
        this.interactionType = interactionType;
        this.location = location;
    }

    public MultipartEntityInteractionC2SPacket(FriendlyByteBuf buf) {
        this.entityId = buf.readInt();
        this.part = buf.readUtf(32767);
        this.hand = buf.readEnum(InteractionHand.class);
        this.isSneaking = buf.readBoolean();
        this.interactionType = buf.readEnum(PlayerInteractMultipartEntity.InteractionType.class);
        this.location = PacketUtils.readVec3(buf);
    }

    public void write(FriendlyByteBuf buf) {
        buf.writeInt(entityId);
        buf.writeUtf(part);
        buf.writeEnum(hand);
        buf.writeBoolean(isSneaking);
        buf.writeEnum(interactionType);
        PacketUtils.writeVec3(buf, location);
    }

    public static void handle(PacketContext<MultipartEntityInteractionC2SPacket> ctx) {
        if (ctx.side().equals(Side.CLIENT) || ctx.sender() == null) {
            return;
        }
        ServerPlayer serverPlayer = ctx.sender();
        MultipartEntityInteractionC2SPacket packet = ctx.message();
        ServerLevel serverLevel = serverPlayer.level();

        serverPlayer.setShiftKeyDown(packet.isSneaking);
        Entity entity = serverLevel.getEntity(packet.entityId);
        if (entity == null || serverPlayer.distanceToSqr(entity) > 64.0 * 64.0) {
            return;
        }

        switch (packet.interactionType) {
            case INTERACT -> {
                InteractionResult result = InteractionResult.PASS;
                if (entity instanceof MultipartAwareEntity multipartAwareEntity) {
                    result = multipartAwareEntity.interact(serverPlayer, packet.hand, packet.part);
                }
                if (result == InteractionResult.PASS) {
                    serverPlayer.interactOn(entity, packet.hand, packet.location);
                }
            }
            case ATTACK -> {
                if (entity instanceof MultipartAwareEntity multipartAwareEntity) {
                    multipartAwareEntity.setNextDamagedPart(packet.part);
                }
                serverPlayer.attack(entity);
            }
        }
    }

    public static CustomPacketPayload.Type<CustomPacketPayload> type() {
        return new CustomPacketPayload.Type<>(CHANNEL);
    }
}
