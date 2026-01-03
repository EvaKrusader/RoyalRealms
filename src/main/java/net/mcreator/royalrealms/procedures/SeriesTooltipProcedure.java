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

import javax.annotation.Nullable;

import java.util.List;

@Mod.EventBusSubscriber
public class SeriesTooltipProcedure {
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
		if (itemstack.is(ItemTags.create(new ResourceLocation("minecraft:series_winter_paralysis")))) {
			tooltip.add(Component.literal("Part of the \"Winter Paralysis\" series"));
		}
		if (itemstack.is(ItemTags.create(new ResourceLocation("minecraft:series_bug_music")))) {
			tooltip.add(Component.literal("Part of the \"music for bugs\" series"));
		}
		if (itemstack.is(ItemTags.create(new ResourceLocation("minecraft:series_computer_trilogy")))) {
			tooltip.add(Component.literal("Part of the \"Computer\" series"));
			if (itemstack.is(ItemTags.create(new ResourceLocation("minecraft:series_computer_death")))) {
				tooltip.add(Component.literal("Part of the \"Computer Death\" series"));
			} else if (itemstack.is(ItemTags.create(new ResourceLocation("minecraft:series_computer_decay")))) {
				tooltip.add(Component.literal("Part of the \"Computer Decay\" series"));
			} else if (itemstack.is(ItemTags.create(new ResourceLocation("minecraft:series_computer_afterlife")))) {
				tooltip.add(Component.literal("Part of the \"Computer Afterlife\" series"));
			}
		}
		if (itemstack.is(ItemTags.create(new ResourceLocation("minecraft:series_vacant_places")))) {
			tooltip.add(Component.literal("Part of the \"Vacant Places\" series"));
		}
		if (itemstack.is(ItemTags.create(new ResourceLocation("minecraft:series_petscop")))) {
			tooltip.add(Component.literal("Part of the \"Petscop\" series"));
		}
	}
}
