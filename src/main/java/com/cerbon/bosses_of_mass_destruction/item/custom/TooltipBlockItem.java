package com.cerbon.bosses_of_mass_destruction.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.Consumer;

public class TooltipBlockItem extends BlockItem {
    private final List<String> tooltipKeys;
    private final ChatFormatting style;

    public TooltipBlockItem(Block block, Properties properties, List<String> tooltipKeys, ChatFormatting style) {
        super(block, properties);
        this.tooltipKeys = tooltipKeys;
        this.style = style;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltipAdder, @NotNull TooltipFlag flag) {
        for (String key : tooltipKeys) {
            tooltipAdder.accept(Component.translatable(key).withStyle(style));
        }
    }
}
