package net.mcreator.royalrealms.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import net.mcreator.royalrealms.init.RoyalrealmsModMobEffects;
import net.mcreator.royalrealms.init.RoyalrealmsModItems;

import javax.annotation.Nullable;

import java.util.List;

@Mod.EventBusSubscriber
public class ExperienceAmuletSpecialInformationProcedure {
	@OnlyIn(Dist.CLIENT)
	@SubscribeEvent
	public static void onItemTooltip(ItemTooltipEvent event) {
		execute(event, event.getEntity(), event.getItemStack(), event.getToolTip());
	}

	public static void execute(Entity entity, ItemStack itemstack, List<Component> tooltip) {
		execute(null, entity, itemstack, tooltip);
	}

	private static void execute(@Nullable Event event, Entity entity, ItemStack itemstack, List<Component> tooltip) {
		if (entity == null || tooltip == null)
			return;
		if ((entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(RoyalrealmsModMobEffects.CLARITY.get())) == true) {
			if (itemstack.getItem() == RoyalrealmsModItems.EXPERIENCE_AMULET.get()) {
				tooltip.add(Component.literal("Prevents death by channeling your experience into health "));
				tooltip.add(Component.literal("[Adds 1 heart in exchange for 5 XP levels]"));
			}
			if (itemstack.getItem() == RoyalrealmsModItems.FLUORITE_NECKLACE.get()) {
				tooltip.add(Component.literal("Prevents death by channeling your experience into health "));
				tooltip.add(Component.literal("[Adds 1 heart in exchange for 5 XP levels]"));
			}
			if (itemstack.getItem() == RoyalrealmsModItems.CURSED_SKULL.get()) {
				tooltip.add(Component.literal("Prevents death by channeling your experience into health "));
				tooltip.add(Component.literal("[Adds 1 heart in exchange for 5 XP levels]"));
			}
			if (itemstack.getItem() == RoyalrealmsModItems.FALL_BREAKER_CHARM.get()) {
				tooltip.add(Component.literal("Prevents death by channeling your experience into health "));
				tooltip.add(Component.literal("[Adds 1 heart in exchange for 5 XP levels]"));
			}
			if (itemstack.getItem() == RoyalrealmsModItems.INVISIBLE_CLOAK.get()) {
				tooltip.add(Component.literal("Prevents death by channeling your experience into health "));
				tooltip.add(Component.literal("[Adds 1 heart in exchange for 5 XP levels]"));
			}
			if (itemstack.getItem() == RoyalrealmsModItems.ETERNAL_LANTERN.get()) {
				tooltip.add(Component.literal("Prevents death by channeling your experience into health "));
				tooltip.add(Component.literal("[Adds 1 heart in exchange for 5 XP levels]"));
			}
			if (itemstack.getItem() == RoyalrealmsModItems.SMALL_WINGS.get()) {
				tooltip.add(Component.literal("Prevents death by channeling your experience into health "));
				tooltip.add(Component.literal("[Adds 1 heart in exchange for 5 XP levels]"));
			}
			if (itemstack.getItem() == RoyalrealmsModItems.ENDER_CORE.get()) {
				tooltip.add(Component.literal("Prevents death by channeling your experience into health "));
				tooltip.add(Component.literal("[Adds 1 heart in exchange for 5 XP levels]"));
			}
		}
	}
}
