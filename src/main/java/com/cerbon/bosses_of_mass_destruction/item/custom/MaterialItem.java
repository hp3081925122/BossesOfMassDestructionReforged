package com.cerbon.bosses_of_mass_destruction.item.custom;

import java.util.function.Consumer;

import net.minecraft.world.item.component.TooltipDisplay;

import org.jetbrains.annotations.NotNull;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

public class MaterialItem extends Item {

    public MaterialItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltipAdder, @NotNull TooltipFlag tooltipFlag) {
        tooltipAdder.accept(Component.translatable("item.bosses_of_mass_destruction.crafting_material.tooltip").withStyle(ChatFormatting.DARK_GRAY));
        super.appendHoverText(stack, context, display, tooltipAdder, tooltipFlag);
    }
}
