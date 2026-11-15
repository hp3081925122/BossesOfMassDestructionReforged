package com.cerbon.bosses_of_mass_destruction.client.render;

import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.MathUtils;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.function.Supplier;

public class NodeBossBarRenderer {
    private final Supplier<String> entityTypeKeySupplier;
    private final List<Float> hpPercentages;
    private final Identifier noteTexture;
    private final int textureSize;

    public NodeBossBarRenderer(Supplier<String> entityTypeKeySupplier, List<Float> hpPercentages, Identifier noteTexture, int textureSize) {
        this.entityTypeKeySupplier = entityTypeKeySupplier;
        this.hpPercentages = hpPercentages;
        this.noteTexture = noteTexture;
        this.textureSize = textureSize;
    }

    public void renderBossBar(
            Identifier[] backgroundTexture,
            Identifier[] progressTexture,
            GuiGraphicsExtractor guiGraphics,
            int x,
            int y,
            BossEvent bossEvent,
            CallbackInfo callbackInfo
    ) {
        Component name = bossEvent.getName();
        ComponentContents barContent = name.getContents();

        if (barContent instanceof TranslatableContents translatableContents && translatableContents.getKey().equals(entityTypeKeySupplier.get())) {
            int colorLocation = bossEvent.getColor().ordinal();
            guiGraphics.blitSprite(
                    RenderPipelines.GUI_TEXTURED, backgroundTexture[colorLocation], 182, 5, 0, 0, x, y, 182, 5
            );

            int i = Mth.lerpDiscrete(bossEvent.getProgress(), 0, 182);
            if (i > 0) {
                int progressLocation = bossEvent.getColor().ordinal();
                guiGraphics.blitSprite(
                        RenderPipelines.GUI_TEXTURED, progressTexture[progressLocation], 182, 5, 0, 0, x, y, i, 5
                );
            }

            renderBossNodes(bossEvent, guiGraphics, x, y);
            callbackInfo.cancel();
        }
    }

    private void renderBossNodes(BossEvent bossEvent, GuiGraphicsExtractor guiGraphics, int x, int y) {
        int steppedPercentage = (int) (192 * MathUtils.roundedStep(bossEvent.getProgress(), hpPercentages, true)) + 7;
        guiGraphics.blit(
                RenderPipelines.GUI_TEXTURED,
                noteTexture,
                x - 3,
                y - 1,
                0f,
                0f,
                steppedPercentage,
                7,
                steppedPercentage,
                7,
                textureSize,
                textureSize
        );

        int steppedPercentageReverse = 192 - steppedPercentage;
        if (steppedPercentageReverse > 0) {
            guiGraphics.blit(
                    RenderPipelines.GUI_TEXTURED,
                    noteTexture,
                    x - 3 + steppedPercentage,
                    y - 1,
                    (float) steppedPercentage,
                    7f,
                    steppedPercentageReverse,
                    7,
                    steppedPercentageReverse,
                    7,
                    textureSize,
                    textureSize
            );
        }
    }
}
