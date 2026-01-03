package net.mcreator.royalrealms.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.item.ItemStack;
import net.minecraft.tags.ItemTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;

import net.mcreator.royalrealms.init.RoyalrealmsModItems;

import javax.annotation.Nullable;

import java.util.List;

@Mod.EventBusSubscriber
public class TrimItemsTooltipProcedure {
	@OnlyIn(Dist.CLIENT)
	@SubscribeEvent
	public static void onItemTooltip(ItemTooltipEvent event) {
		execute(event, event.getItemStack(), event.getToolTip());
	}

	public static void execute(ItemStack itemstack, List<Component> tooltip) {
		execute(null, itemstack, tooltip);
	}

	private static void execute(@Nullable Event event, ItemStack itemstack, List<Component> tooltip) {
		if (tooltip == null)
			return;
		if (itemstack.getItem() == RoyalrealmsModItems.LUST_TRIM_ITEM.get()) {
			tooltip.add(1, Component.literal("\u00A77Lust Armor Trim"));
		} else if (itemstack.getItem() == RoyalrealmsModItems.WEIRD_TRIM_ITEM.get()) {
			tooltip.add(1, Component.literal("\u00A77Weird Armor Trim"));
		} else if (itemstack.getItem() == RoyalrealmsModItems.HALFSIES_TRIM_ITEM.get()) {
			tooltip.add(1, Component.literal("\u00A77Halfsies Armor Trim"));
		}
		if (itemstack.is(ItemTags.create(new ResourceLocation("minecraft:trim_items")))) {
			tooltip.add(Component.literal(""));
			tooltip.add(Component.literal("\u00A77Applies to:"));
			tooltip.add(Component.literal(" \u00A79Armor"));
			tooltip.add(Component.literal("\u00A77Ingredients:"));
			tooltip.add(Component.literal(" \u00A79Ingots & Crystals"));
		}
	}
}
