package net.mcreator.royalrealms.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.royalrealms.network.RoyalrealmsModVariables;

public class ReturnDoubleJumpProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "Double jumps : " + new java.text.DecimalFormat("##").format((entity.getCapability(RoyalrealmsModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new RoyalrealmsModVariables.PlayerVariables())).playerDoubleJumps);
	}
}
