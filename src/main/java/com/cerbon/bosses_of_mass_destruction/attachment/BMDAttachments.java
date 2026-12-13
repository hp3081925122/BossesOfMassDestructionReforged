package com.cerbon.bosses_of_mass_destruction.attachment;

import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.data.HistoricalData;
import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class BMDAttachments {
    public static final AttachmentType<HistoricalData<Vec3>> HISTORICAL_DATA = AttachmentRegistry.createDefaulted(
            Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "historical_data"),
            () -> new HistoricalData<>(Vec3.ZERO, 10)
    );

    public static HistoricalData<Vec3> getHistoricalData(Entity entity) {
        return entity.getAttachedOrCreate(HISTORICAL_DATA);
    }

    public static List<Vec3> getPlayerPositions(ServerPlayer player) {
        return getHistoricalData(player).getAll();
    }

    public static void register() {
    }
}
