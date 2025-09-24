
package net.mcreator.royalrealms.client.screens;

import org.checkerframework.checker.units.qual.h;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.client.Minecraft;

import net.mcreator.royalrealms.procedures.ReturnWorldTimeProcedure;
import net.mcreator.royalrealms.procedures.ReturnSwoonProcedure;
import net.mcreator.royalrealms.procedures.ReturnSkullProcedure;
import net.mcreator.royalrealms.procedures.ReturnDoubleJumpProcedure;
import net.mcreator.royalrealms.procedures.ReturnAdrenalineProcedure;

@Mod.EventBusSubscriber({Dist.CLIENT})
public class DevOVLOverlay {
	@SubscribeEvent(priority = EventPriority.NORMAL)
	public static void eventHandler(RenderGuiEvent.Pre event) {
		int w = event.getWindow().getGuiScaledWidth();
		int h = event.getWindow().getGuiScaledHeight();
		Level world = null;
		double x = 0;
		double y = 0;
		double z = 0;
		Player entity = Minecraft.getInstance().player;
		if (entity != null) {
			world = entity.level();
			x = entity.getX();
			y = entity.getY();
			z = entity.getZ();
		}
		if (true) {
			event.getGuiGraphics().drawString(Minecraft.getInstance().font,

					ReturnAdrenalineProcedure.execute(entity), 15, 8, -1, false);
			event.getGuiGraphics().drawString(Minecraft.getInstance().font,

					ReturnSkullProcedure.execute(entity), 16, 21, -1, false);
			event.getGuiGraphics().drawString(Minecraft.getInstance().font,

					ReturnWorldTimeProcedure.execute(world), 15, 35, -1, false);
			event.getGuiGraphics().drawString(Minecraft.getInstance().font,

					ReturnSwoonProcedure.execute(entity), 15, 49, -1, false);
			event.getGuiGraphics().drawString(Minecraft.getInstance().font,

					ReturnDoubleJumpProcedure.execute(entity), 15, 63, -1, false);
		}
	}
}
