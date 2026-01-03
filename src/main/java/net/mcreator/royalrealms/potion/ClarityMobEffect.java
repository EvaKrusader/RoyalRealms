
package net.mcreator.royalrealms.potion;

import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

public class ClarityMobEffect extends MobEffect {
	public ClarityMobEffect() {
		super(MobEffectCategory.BENEFICIAL, -52);
	}

	@Override
	public boolean isDurationEffectTick(int duration, int amplifier) {
		return true;
	}
}
