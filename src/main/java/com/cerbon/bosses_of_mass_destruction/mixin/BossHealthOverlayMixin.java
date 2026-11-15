package com.cerbon.bosses_of_mass_destruction.mixin;

import com.cerbon.bosses_of_mass_destruction.client.render.NodeBossBarRenderer;
import com.cerbon.bosses_of_mass_destruction.entity.BMDEntities;
import com.cerbon.bosses_of_mass_destruction.entity.custom.lich.LichUtils;
import com.cerbon.bosses_of_mass_destruction.entity.custom.obsidilith.ObsidilithUtils;
import com.cerbon.bosses_of_mass_destruction.entity.custom.void_blossom.VoidBlossomEntity;
import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.BossHealthOverlay;
import net.minecraft.resources.Identifier;
import net.minecraft.world.BossEvent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BossHealthOverlay.class)
public class BossHealthOverlayMixin {
    @Shadow
    @Final
    private static Identifier[] BAR_BACKGROUND_SPRITES;

    @Shadow
    @Final
    private static Identifier[] BAR_PROGRESS_SPRITES;

    @Unique
    private static final NodeBossBarRenderer bmd$lichBossBarRenderer = new NodeBossBarRenderer(
            () -> BMDEntities.LICH.get().getDescriptionId(),
            LichUtils.hpPercentRageModes,
            Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "textures/gui/lich_boss_bar_dividers.png"),
            LichUtils.textureSize
    );

    @Unique
    private static final NodeBossBarRenderer bmd$voidBlossomBarRenderer = new NodeBossBarRenderer(
            () -> BMDEntities.VOID_BLOSSOM.get().getDescriptionId(),
            VoidBlossomEntity.hpMilestones,
            Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "textures/gui/void_blossom_boss_bar_dividers.png"),
            LichUtils.textureSize
    );

    @Unique
    private static final NodeBossBarRenderer bmd$obsidilithBossBarRenderer = new NodeBossBarRenderer(
            () -> BMDEntities.OBSIDILITH.get().getDescriptionId(),
            ObsidilithUtils.hpPillarShieldMilestones,
            Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "textures/gui/obsidilith_boss_bar_dividers.png"),
            LichUtils.textureSize
    );

    @Inject(
            method = "extractBar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IILnet/minecraft/world/BossEvent;)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void bmd$drawCustomBossBar(GuiGraphicsExtractor guiGraphics, int x, int y, BossEvent bossEvent, CallbackInfo ci) {
        bmd$lichBossBarRenderer.renderBossBar(BAR_BACKGROUND_SPRITES, BAR_PROGRESS_SPRITES, guiGraphics, x, y, bossEvent, ci);
        if (ci.isCancelled()) {
            return;
        }
        bmd$voidBlossomBarRenderer.renderBossBar(BAR_BACKGROUND_SPRITES, BAR_PROGRESS_SPRITES, guiGraphics, x, y, bossEvent, ci);
        if (ci.isCancelled()) {
            return;
        }
        bmd$obsidilithBossBarRenderer.renderBossBar(BAR_BACKGROUND_SPRITES, BAR_PROGRESS_SPRITES, guiGraphics, x, y, bossEvent, ci);
    }
}
