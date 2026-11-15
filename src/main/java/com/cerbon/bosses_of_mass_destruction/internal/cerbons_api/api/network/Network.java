package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.network;

import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.network.data.PacketContext;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.network.data.Side;
import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public final class Network {
    public record Wrapper<T>(CustomPacketPayload.Type<Wrapper<T>> type, T packet) implements CustomPacketPayload {
        @Override
        public @NotNull Type<Wrapper<T>> type() {
            return type;
        }
    }

    public record Entry<T>(
            CustomPacketPayload.Type<Wrapper<T>> wrapperType,
            Class<T> packetClass,
            StreamCodec<FriendlyByteBuf, Wrapper<T>> wrapperCodec,
            @Nullable Consumer<PacketContext<T>> serverHandler
    ) {
    }

    private static final Map<Class<?>, Entry<?>> ENTRIES = new LinkedHashMap<>();
    private static final Map<Class<?>, Consumer<?>> CLIENT_HANDLERS = new LinkedHashMap<>();
    private static volatile BiConsumer<CustomPacketPayload, Boolean> clientSender = (payload, ignoreCheck) -> {};

    private Network() {
    }

    public static void setClientSender(BiConsumer<CustomPacketPayload, Boolean> sender) {
        clientSender = sender;
    }

    public static Collection<Entry<?>> getEntries() {
        return ENTRIES.values();
    }

    public static <T> void registerPacket(
            CustomPacketPayload.Type<? extends CustomPacketPayload> rawType,
            Class<T> packetClass,
            StreamCodec<? super FriendlyByteBuf, T> codec,
            @Nullable Consumer<PacketContext<T>> serverHandler
    ) {
        CustomPacketPayload.Type<Wrapper<T>> wrapperType = new CustomPacketPayload.Type<>(rawType.id());
        StreamCodec<FriendlyByteBuf, Wrapper<T>> wrapperCodec = CustomPacketPayload.codec(
                (wrapper, buf) -> codec.encode(buf, wrapper.packet()),
                buf -> new Wrapper<>(wrapperType, codec.decode(buf))
        );
        ENTRIES.put(packetClass, new Entry<>(wrapperType, packetClass, wrapperCodec, serverHandler));
    }

    public static <T> void registerClientHandler(Class<T> packetClass, Consumer<T> clientHandler) {
        CLIENT_HANDLERS.put(packetClass, clientHandler);
    }

    public static void onRegisterPayloads(RegisterPayloadHandlersEvent event) {
        for (Entry<?> entry : ENTRIES.values()) {
            registerEntry(event, entry);
        }
    }

    private static <T> void registerEntry(RegisterPayloadHandlersEvent event, Entry<T> entry) {
        PayloadRegistrar registrar = event.registrar(entry.wrapperType().id().getNamespace()).optional();
        if (entry.serverHandler() != null) {
            registrar.commonToServer(entry.wrapperType(), entry.wrapperCodec(), (payload, ctx) -> {
                try {
                    if (ctx.player() instanceof ServerPlayer serverPlayer) {
                        entry.serverHandler().accept(new PacketContext<>(serverPlayer, payload.packet(), Side.SERVER));
                    }
                } catch (Throwable t) {
                    BMDConstants.LOGGER.error("Error handling serverbound packet {}", entry.packetClass().getName(), t);
                }
            });
        } else {
            registrar.commonToClient(entry.wrapperType(), entry.wrapperCodec());
        }
    }

    public static Map<Class<?>, Consumer<?>> getClientHandlers() {
        return CLIENT_HANDLERS;
    }

    @SuppressWarnings("unchecked")
    public static <T> Entry<T> getEntry(Class<T> packetClass) {
        Entry<T> entry = (Entry<T>) ENTRIES.get(packetClass);
        if (entry == null) {
            throw new IllegalStateException("Packet not registered: " + packetClass.getName());
        }
        return entry;
    }

    @SuppressWarnings("unchecked")
    public static <T> void sendToServer(T packet, boolean ignoreCheck) {
        Entry<T> entry = getEntry((Class<T>) packet.getClass());
        clientSender.accept(new Wrapper<>(entry.wrapperType(), packet), ignoreCheck);
    }

    @SuppressWarnings("unchecked")
    public static <T> void sendToClient(T packet, ServerPlayer player, boolean ignoreCheck) {
        Entry<T> entry = getEntry((Class<T>) packet.getClass());
        if (ignoreCheck || player.connection.hasChannel(entry.wrapperType())) {
            PacketDistributor.sendToPlayer(player, new Wrapper<>(entry.wrapperType(), packet));
        }
    }
}
