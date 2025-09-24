
package net.mcreator.royalrealms.item;

import top.theillusivec4.curios.api.type.capability.ICurioItem;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class EternalLanternItem extends Item implements ICurioItem {
	public EternalLanternItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
	}
}
