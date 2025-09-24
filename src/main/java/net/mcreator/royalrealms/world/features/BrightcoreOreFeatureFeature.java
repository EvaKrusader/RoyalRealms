
package net.mcreator.royalrealms.world.features;

import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.WorldGenLevel;

import net.mcreator.royalrealms.procedures.BrightcoreExtraGenerationProcedure;

public class BrightcoreOreFeatureFeature extends OreFeature {
	public BrightcoreOreFeatureFeature() {
		super(OreConfiguration.CODEC);
	}

	public boolean place(FeaturePlaceContext<OreConfiguration> context) {
		WorldGenLevel world = context.level();
		int x = context.origin().getX();
		int y = context.origin().getY();
		int z = context.origin().getZ();
		if (!BrightcoreExtraGenerationProcedure.execute(world, x, y, z))
			return false;
		return super.place(context);
	}
}
