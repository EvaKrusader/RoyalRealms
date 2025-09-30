package net.mcreator.royalrealms.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.royalrealms.network.RoyalrealmsModVariables;
import net.mcreator.royalrealms.RoyalrealmsMod;

public class PleaseHoldOVLRandomDisplayOverlayIngameProcedure {
	public static boolean execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return false;
		if ((entity.getCapability(RoyalrealmsModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new RoyalrealmsModVariables.PlayerVariables())).gridworldRandomOVL != 0) {
			RoyalrealmsMod.queueServerWork((int) ((entity.getCapability(RoyalrealmsModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new RoyalrealmsModVariables.PlayerVariables())).gridworldRandomOVL * 20), () -> {
				{
					double _setval = 0;
					entity.getCapability(RoyalrealmsModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
						capability.gridworldRandomOVL = _setval;
						capability.syncPlayerVariables(entity);
					});
				}
				PleaseHoldOVLRandomDisplayOverlayIngameProcedure.execute(world, entity);
			});
			return true;
		}
		return false;
	}
}
