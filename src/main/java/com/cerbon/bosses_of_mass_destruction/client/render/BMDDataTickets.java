package com.cerbon.bosses_of_mass_destruction.client.render;

import com.geckolib.constant.dataticket.DataTicket;
import net.minecraft.world.entity.Entity;

public final class BMDDataTickets {
    public static final DataTicket<Entity> ENTITY = DataTicket.create("bmd_entity", Entity.class);
    public static final DataTicket<Float> ENTITY_YAW = DataTicket.create("bmd_entity_yaw", Float.class);
    public static final DataTicket<Object> ANIMATABLE = DataTicket.create("bmd_animatable", Object.class);

    private BMDDataTickets() {
    }
}
