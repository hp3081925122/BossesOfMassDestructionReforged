package com.cerbon.bosses_of_mass_destruction.item.custom;

import java.util.function.Consumer;

import net.minecraft.world.item.component.TooltipDisplay;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CrystalFruitItem extends Item {

    public CrystalFruitItem(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltipAdder, @NotNull TooltipFlag tooltipFlag) {
        tooltipAdder.accept(Component.translatable("item.bosses_of_mass_destruction.crystal_fruit.tooltip").withStyle(ChatFormatting.DARK_GRAY));
        super.appendHoverText(stack, context, display, tooltipAdder, tooltipFlag);
    }
}
