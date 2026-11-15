package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.event;

public interface IEvent {
    boolean shouldDoEvent();

    void doEvent();

    boolean shouldRemoveEvent();

    int tickSize();
}
