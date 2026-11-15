package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.network.data;

public enum Side {
    CLIENT,
    SERVER;

    public Side opposite() {
        return CLIENT.equals(this) ? SERVER : CLIENT;
    }
}
