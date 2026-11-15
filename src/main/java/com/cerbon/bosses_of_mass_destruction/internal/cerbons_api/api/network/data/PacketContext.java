package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.network.data;

import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.Nullable;

public record PacketContext<T>(@Nullable ServerPlayer sender, T message, Side side) {
    public PacketContext(T message, Side side) {
        this(null, message, side);
    }
}
