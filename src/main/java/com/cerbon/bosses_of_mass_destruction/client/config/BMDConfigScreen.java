package com.cerbon.bosses_of_mass_destruction.client.config;

import com.cerbon.bosses_of_mass_destruction.config.BMDConfig;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * 基于原版控件的配置界面（供可选 ModMenu 打开，完整支持全部 5 个分类与 43 项参数编辑）
 */
public final class BMDConfigScreen extends Screen {
    private static final String PREFIX = "text.autoconfig.bosses_of_mass_destruction.";
    private static final int ROW_HEIGHT = 24;
    private static final int HEADER_HEIGHT = 56;
    private static final int FOOTER_HEIGHT = 36;

    private final Screen parent;
    private final List<Category> categories;
    private int selectedCategory = 0;
    private int scrollOffset = 0;
    private final List<RowBinding> activeRows = new ArrayList<>();

    public BMDConfigScreen(Screen parent) {
        super(Component.translatable("itemGroup.bosses_of_mass_destruction.items"));
        this.parent = parent;
        this.categories = buildCategories();
    }

    @Override
    protected void init() {
        clearWidgets();
        activeRows.clear();

        int tabCount = categories.size();
        int totalTabWidth = Math.min(width - 20, 440);
        int tabWidth = Math.max(60, (totalTabWidth - (tabCount - 1) * 4) / tabCount);
        int startX = (width - (tabWidth * tabCount + (tabCount - 1) * 4)) / 2;
        for (int i = 0; i < tabCount; i++) {
            int idx = i;
            Button tabBtn = Button.builder(categories.get(i).title, b -> {
                selectedCategory = idx;
                scrollOffset = 0;
                rebuildWidgets();
            }).bounds(startX + i * (tabWidth + 4), 26, tabWidth, 20).build();
            tabBtn.active = (i != selectedCategory);
            addRenderableWidget(tabBtn);
        }

        List<OptionSpec> options = categories.get(selectedCategory).options;
        int listHeight = Math.max(ROW_HEIGHT, height - HEADER_HEIGHT - FOOTER_HEIGHT);
        int maxRows = Math.max(1, listHeight / ROW_HEIGHT);
        int maxScroll = Math.max(0, options.size() - maxRows);
        if (scrollOffset > maxScroll) {
            scrollOffset = maxScroll;
        }

        int panelWidth = Math.min(width - 32, 420);
        int leftX = (width - panelWidth) / 2;
        int controlWidth = Math.min(160, panelWidth / 2 - 8);
        int controlX = leftX + panelWidth - controlWidth;

        for (int row = 0; row < maxRows; row++) {
            int optIndex = scrollOffset + row;
            if (optIndex >= options.size()) {
                break;
            }
            OptionSpec spec = options.get(optIndex);
            int y = HEADER_HEIGHT + row * ROW_HEIGHT;
            AbstractWidget widget = spec.createWidget(font, controlX, y, controlWidth, 20);
            addRenderableWidget(widget);
            activeRows.add(new RowBinding(spec.label, leftX, y + 6));
        }

        int footerY = height - 28;
        addRenderableWidget(Button.builder(Component.translatable("controls.reset"), b -> {
            BMDConfig.resetDefaults();
            rebuildWidgets();
        }).bounds(width / 2 - 154, footerY, 150, 20).build());

        addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, b -> onClose())
                .bounds(width / 2 + 4, footerY, 150, 20).build());
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        List<OptionSpec> options = categories.get(selectedCategory).options;
        int listHeight = Math.max(ROW_HEIGHT, height - HEADER_HEIGHT - FOOTER_HEIGHT);
        int maxRows = Math.max(1, listHeight / ROW_HEIGHT);
        int maxScroll = Math.max(0, options.size() - maxRows);
        if (maxScroll > 0) {
            int next = Math.max(0, Math.min(maxScroll, scrollOffset + (scrollY < 0 ? 1 : -1)));
            if (next != scrollOffset) {
                scrollOffset = next;
                rebuildWidgets();
                return true;
            }
        }
        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    @Override
    public void extractRenderState(@NotNull GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(guiGraphics, mouseX, mouseY, partialTick);
        guiGraphics.centeredText(font, title, width / 2, 10, 0xFFFFFFFF);
        for (RowBinding row : activeRows) {
            guiGraphics.text(font, row.label, row.x, row.y, 0xFFE0E0E0);
        }
    }

    @Override
    public void onClose() {
        BMDConfig.save();
        if (minecraft != null) {
            minecraft.gui.setScreen(parent);
        }
    }

    private List<Category> buildCategories() {
        BMDConfig cfg = BMDConfig.INSTANCE;
        List<Category> list = new ArrayList<>();

        list.add(new Category(Component.translatable(PREFIX + "category.Lich"), List.of(
                boolOpt("option.lichConfig.eternalNighttime", () -> cfg.lichConfig.eternalNighttime, v -> cfg.lichConfig.eternalNighttime = v),
                intOpt("option.lichConfig.experienceDrop", () -> cfg.lichConfig.experienceDrop, v -> cfg.lichConfig.experienceDrop = v),
                floatOpt("option.lichConfig.idleHealingPerTick", () -> cfg.lichConfig.idleHealingPerTick, v -> cfg.lichConfig.idleHealingPerTick = v),
                doubleOpt("option.lichConfig.health", () -> cfg.lichConfig.health, v -> cfg.lichConfig.health = v),
                doubleOpt("option.lichConfig.flyingSpeed", () -> cfg.lichConfig.flyingSpeed, v -> cfg.lichConfig.flyingSpeed = v),
                doubleOpt("option.lichConfig.minAttackDistance", () -> cfg.lichConfig.minAttackDistance, v -> cfg.lichConfig.minAttackDistance = v),
                doubleOpt("option.lichConfig.maxAttackDistance", () -> cfg.lichConfig.maxAttackDistance, v -> cfg.lichConfig.maxAttackDistance = v),
                doubleOpt("option.lichConfig.maxHeightAboveTarget", () -> cfg.lichConfig.maxHeightAboveTarget, v -> cfg.lichConfig.maxHeightAboveTarget = v),
                doubleOpt("option.lichConfig.minTeleportDistance", () -> cfg.lichConfig.minTeleportDistance, v -> cfg.lichConfig.minTeleportDistance = v),
                doubleOpt("option.lichConfig.maxTeleportDistance", () -> cfg.lichConfig.maxTeleportDistance, v -> cfg.lichConfig.maxTeleportDistance = v),
                doubleOpt("option.lichConfig.closeRangeTeleportThreshold", () -> cfg.lichConfig.closeRangeTeleportThreshold, v -> cfg.lichConfig.closeRangeTeleportThreshold = v),
                doubleOpt("option.lichConfig.closeRangeTeleportWeight", () -> cfg.lichConfig.closeRangeTeleportWeight, v -> cfg.lichConfig.closeRangeTeleportWeight = v),
                strOpt("option.lichConfig.missile.mobEffectId", () -> cfg.lichConfig.missile.mobEffectId, v -> cfg.lichConfig.missile.mobEffectId = v),
                intOpt("option.lichConfig.missile.mobEffectDuration", () -> cfg.lichConfig.missile.mobEffectDuration, v -> cfg.lichConfig.missile.mobEffectDuration = v),
                intOpt("option.lichConfig.missile.mobEffectAmplifier", () -> cfg.lichConfig.missile.mobEffectAmplifier, v -> cfg.lichConfig.missile.mobEffectAmplifier = v),
                doubleOpt("option.lichConfig.missile.damage", () -> cfg.lichConfig.missile.damage, v -> cfg.lichConfig.missile.damage = v),
                floatOpt("option.lichConfig.comet.explosionStrength", () -> cfg.lichConfig.comet.explosionStrength, v -> cfg.lichConfig.comet.explosionStrength = v),
                boolOpt("option.lichConfig.comet.destroysBlocks", () -> cfg.lichConfig.comet.destroysBlocks, v -> cfg.lichConfig.comet.destroysBlocks = v),
                boolOpt("option.lichConfig.summonMechanic.isEnabled", () -> cfg.lichConfig.summonMechanic.isEnabled, v -> cfg.lichConfig.summonMechanic.isEnabled = v),
                listOpt("option.lichConfig.summonMechanic.entitiesThatCountToSummonCounter",
                        () -> cfg.lichConfig.summonMechanic.entitiesThatCountToSummonCounter,
                        v -> cfg.lichConfig.summonMechanic.entitiesThatCountToSummonCounter = v),
                intOpt("option.lichConfig.summonMechanic.numEntitiesKilledToDropSoulStar",
                        () -> cfg.lichConfig.summonMechanic.numEntitiesKilledToDropSoulStar,
                        v -> cfg.lichConfig.summonMechanic.numEntitiesKilledToDropSoulStar = v)
        )));

        list.add(new Category(Component.translatable(PREFIX + "category.Obsidilith"), List.of(
                doubleOpt("option.obsidilithConfig.health", () -> cfg.obsidilithConfig.health, v -> cfg.obsidilithConfig.health = v),
                doubleOpt("option.obsidilithConfig.armor", () -> cfg.obsidilithConfig.armor, v -> cfg.obsidilithConfig.armor = v),
                doubleOpt("option.obsidilithConfig.attack", () -> cfg.obsidilithConfig.attack, v -> cfg.obsidilithConfig.attack = v),
                floatOpt("option.obsidilithConfig.idleHealingPerTick", () -> cfg.obsidilithConfig.idleHealingPerTick, v -> cfg.obsidilithConfig.idleHealingPerTick = v),
                intOpt("option.obsidilithConfig.experienceDrop", () -> cfg.obsidilithConfig.experienceDrop, v -> cfg.obsidilithConfig.experienceDrop = v),
                boolOpt("option.obsidilithConfig.spawnPillarOnDeath", () -> cfg.obsidilithConfig.spawnPillarOnDeath, v -> cfg.obsidilithConfig.spawnPillarOnDeath = v),
                floatOpt("option.obsidilithConfig.anvilAttackExplosionStrength", () -> cfg.obsidilithConfig.anvilAttackExplosionStrength, v -> cfg.obsidilithConfig.anvilAttackExplosionStrength = v)
        )));

        list.add(new Category(Component.translatable(PREFIX + "category.Gauntlet"), List.of(
                doubleOpt("option.gauntletConfig.health", () -> cfg.gauntletConfig.health, v -> cfg.gauntletConfig.health = v),
                doubleOpt("option.gauntletConfig.armor", () -> cfg.gauntletConfig.armor, v -> cfg.gauntletConfig.armor = v),
                doubleOpt("option.gauntletConfig.attack", () -> cfg.gauntletConfig.attack, v -> cfg.gauntletConfig.attack = v),
                floatOpt("option.gauntletConfig.idleHealingPerTick", () -> cfg.gauntletConfig.idleHealingPerTick, v -> cfg.gauntletConfig.idleHealingPerTick = v),
                intOpt("option.gauntletConfig.experienceDrop", () -> cfg.gauntletConfig.experienceDrop, v -> cfg.gauntletConfig.experienceDrop = v),
                boolOpt("option.gauntletConfig.spawnAncientDebrisOnDeath", () -> cfg.gauntletConfig.spawnAncientDebrisOnDeath, v -> cfg.gauntletConfig.spawnAncientDebrisOnDeath = v),
                doubleOpt("option.gauntletConfig.energizedPunchExplosionSize", () -> cfg.gauntletConfig.energizedPunchExplosionSize, v -> cfg.gauntletConfig.energizedPunchExplosionSize = v),
                doubleOpt("option.gauntletConfig.normalPunchExplosionMultiplier", () -> cfg.gauntletConfig.normalPunchExplosionMultiplier, v -> cfg.gauntletConfig.normalPunchExplosionMultiplier = v),
                doubleOpt("option.gauntletConfig.eyeDamageMultiplier", () -> cfg.gauntletConfig.eyeDamageMultiplier, v -> cfg.gauntletConfig.eyeDamageMultiplier = v),
                doubleOpt("option.gauntletConfig.nonEyeDamageMultiplier", () -> cfg.gauntletConfig.nonEyeDamageMultiplier, v -> cfg.gauntletConfig.nonEyeDamageMultiplier = v)
        )));

        list.add(new Category(Component.translatable(PREFIX + "category.VoidBlossom"), List.of(
                doubleOpt("option.voidBlossomConfig.health", () -> cfg.voidBlossomConfig.health, v -> cfg.voidBlossomConfig.health = v),
                doubleOpt("option.voidBlossomConfig.armor", () -> cfg.voidBlossomConfig.armor, v -> cfg.voidBlossomConfig.armor = v),
                doubleOpt("option.voidBlossomConfig.attack", () -> cfg.voidBlossomConfig.attack, v -> cfg.voidBlossomConfig.attack = v),
                floatOpt("option.voidBlossomConfig.idleHealingPerTick", () -> cfg.voidBlossomConfig.idleHealingPerTick, v -> cfg.voidBlossomConfig.idleHealingPerTick = v),
                intOpt("option.voidBlossomConfig.experienceDrop", () -> cfg.voidBlossomConfig.experienceDrop, v -> cfg.voidBlossomConfig.experienceDrop = v)
        )));

        list.add(new Category(Component.translatable(PREFIX + "category.General"), List.of(
                intOpt("option.generalConfig.tableOfElevationRadius", () -> cfg.generalConfig.tableOfElevationRadius, v -> cfg.generalConfig.tableOfElevationRadius = v)
        )));

        return list;
    }

    private static OptionSpec boolOpt(String key, Supplier<Boolean> getter, Consumer<Boolean> setter) {
        Component label = Component.translatable(PREFIX + key);
        return new OptionSpec(label, (font, x, y, w, h) ->
                CycleButton.onOffBuilder(getter.get())
                        .displayOnlyValue()
                        .create(x, y, w, h, label, (btn, val) -> setter.accept(val)));
    }

    private static OptionSpec intOpt(String key, Supplier<Integer> getter, Consumer<Integer> setter) {
        return textOpt(key, () -> Integer.toString(getter.get()), text -> {
            try {
                setter.accept(Integer.parseInt(text.trim()));
            } catch (NumberFormatException ignored) {
            }
        });
    }

    private static OptionSpec floatOpt(String key, Supplier<Float> getter, Consumer<Float> setter) {
        return textOpt(key, () -> Float.toString(getter.get()), text -> {
            try {
                setter.accept(Float.parseFloat(text.trim()));
            } catch (NumberFormatException ignored) {
            }
        });
    }

    private static OptionSpec doubleOpt(String key, Supplier<Double> getter, Consumer<Double> setter) {
        return textOpt(key, () -> Double.toString(getter.get()), text -> {
            try {
                setter.accept(Double.parseDouble(text.trim()));
            } catch (NumberFormatException ignored) {
            }
        });
    }

    private static OptionSpec strOpt(String key, Supplier<String> getter, Consumer<String> setter) {
        return textOpt(key, getter, setter);
    }

    private static OptionSpec listOpt(String key, Supplier<List<String>> getter, Consumer<List<String>> setter) {
        return textOpt(key, () -> String.join(",", getter.get()), text -> {
            List<String> values = Arrays.stream(text.split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .toList();
            setter.accept(new ArrayList<>(values));
        });
    }

    private static OptionSpec textOpt(String key, Supplier<String> getter, Consumer<String> responder) {
        Component label = Component.translatable(PREFIX + key);
        return new OptionSpec(label, (font, x, y, w, h) -> {
            EditBox box = new EditBox(font, x, y, w, h, label);
            box.setMaxLength(1024);
            box.setValue(getter.get());
            box.setResponder(responder);
            return box;
        });
    }

    private record Category(Component title, List<OptionSpec> options) {
    }

    private record RowBinding(Component label, int x, int y) {
    }

    @FunctionalInterface
    private interface WidgetFactory {
        AbstractWidget create(net.minecraft.client.gui.Font font, int x, int y, int w, int h);
    }

    private record OptionSpec(Component label, WidgetFactory factory) {
        AbstractWidget createWidget(net.minecraft.client.gui.Font font, int x, int y, int w, int h) {
            return factory.create(font, x, y, w, h);
        }
    }
}
