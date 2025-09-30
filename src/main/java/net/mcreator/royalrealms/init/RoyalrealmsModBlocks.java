
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.royalrealms.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.level.block.Block;

import net.mcreator.royalrealms.block.VantawhiteBlock;
import net.mcreator.royalrealms.block.VantablackBlock;
import net.mcreator.royalrealms.block.TungstenOreBlock;
import net.mcreator.royalrealms.block.TungstenBlockBlock;
import net.mcreator.royalrealms.block.TelosteelOreBlock;
import net.mcreator.royalrealms.block.TelosteelBlockBlock;
import net.mcreator.royalrealms.block.StarliteOreBlock;
import net.mcreator.royalrealms.block.StarliteBlockBlock;
import net.mcreator.royalrealms.block.SpectralBlockBlock;
import net.mcreator.royalrealms.block.RawTungstenBlockBlock;
import net.mcreator.royalrealms.block.RainbowBlock;
import net.mcreator.royalrealms.block.OlympianStoneBlock;
import net.mcreator.royalrealms.block.OlympianGrassBlock;
import net.mcreator.royalrealms.block.ObsidianGlassBlock;
import net.mcreator.royalrealms.block.NeoniumOreBlock;
import net.mcreator.royalrealms.block.NeoniumBlockBlock;
import net.mcreator.royalrealms.block.LongTntBlock;
import net.mcreator.royalrealms.block.GridstoneTilesStairsBlock;
import net.mcreator.royalrealms.block.GridstoneTilesSlabBlock;
import net.mcreator.royalrealms.block.GridstoneTilesBlock;
import net.mcreator.royalrealms.block.GridstoneStairsBlock;
import net.mcreator.royalrealms.block.GridstoneSlabBlock;
import net.mcreator.royalrealms.block.GridstoneBlockTileBlock;
import net.mcreator.royalrealms.block.GridstoneBlockBlock;
import net.mcreator.royalrealms.block.GridstoneBlock;
import net.mcreator.royalrealms.block.GridportalBlock;
import net.mcreator.royalrealms.block.GridlightTilesBlock;
import net.mcreator.royalrealms.block.GridlightBlockBlock;
import net.mcreator.royalrealms.block.GridglassTilesBlock;
import net.mcreator.royalrealms.block.GridglassBlockBlock;
import net.mcreator.royalrealms.block.GridglassBlock;
import net.mcreator.royalrealms.block.FluoriteOreBlock;
import net.mcreator.royalrealms.block.FluoriteBlockBlock;
import net.mcreator.royalrealms.block.FixHoleBlock;
import net.mcreator.royalrealms.block.CorruptedLiquidBlock;
import net.mcreator.royalrealms.block.ByrilliumBlockRefinedBlock;
import net.mcreator.royalrealms.block.BrightcoreOreBlock;
import net.mcreator.royalrealms.block.BrightcoreBlockBlock;
import net.mcreator.royalrealms.block.BlueSmoothSandstoneStairsBlock;
import net.mcreator.royalrealms.block.BlueSmoothSandstoneSlabBlock;
import net.mcreator.royalrealms.block.BlueSmoothSandstoneBlock;
import net.mcreator.royalrealms.block.BlueSandstoneWallBlock;
import net.mcreator.royalrealms.block.BlueSandstoneStairsBlock;
import net.mcreator.royalrealms.block.BlueSandstoneSlabBlock;
import net.mcreator.royalrealms.block.BlueSandstoneBlock;
import net.mcreator.royalrealms.block.BlueSandBlock;
import net.mcreator.royalrealms.block.BlueCutSandstoneSlabBlock;
import net.mcreator.royalrealms.block.BlueCutSandstoneBlock;
import net.mcreator.royalrealms.block.BlueChiseledSandstoneBlock;
import net.mcreator.royalrealms.block.BirylliumOreBlock;
import net.mcreator.royalrealms.block.BirylliumBlockBlock;
import net.mcreator.royalrealms.RoyalrealmsMod;

public class RoyalrealmsModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, RoyalrealmsMod.MODID);
	public static final RegistryObject<Block> TELOSTEEL_ORE = REGISTRY.register("telosteel_ore", () -> new TelosteelOreBlock());
	public static final RegistryObject<Block> TELOSTEEL_BLOCK = REGISTRY.register("telosteel_block", () -> new TelosteelBlockBlock());
	public static final RegistryObject<Block> STARLITE_ORE = REGISTRY.register("starlite_ore", () -> new StarliteOreBlock());
	public static final RegistryObject<Block> STARLITE_BLOCK = REGISTRY.register("starlite_block", () -> new StarliteBlockBlock());
	public static final RegistryObject<Block> NEONIUM_ORE = REGISTRY.register("neonium_ore", () -> new NeoniumOreBlock());
	public static final RegistryObject<Block> NEONIUM_BLOCK = REGISTRY.register("neonium_block", () -> new NeoniumBlockBlock());
	public static final RegistryObject<Block> FIX_HOLE = REGISTRY.register("fix_hole", () -> new FixHoleBlock());
	public static final RegistryObject<Block> BRIGHTCORE_ORE = REGISTRY.register("brightcore_ore", () -> new BrightcoreOreBlock());
	public static final RegistryObject<Block> BRIGHTCORE_BLOCK = REGISTRY.register("brightcore_block", () -> new BrightcoreBlockBlock());
	public static final RegistryObject<Block> TUNGSTEN_ORE = REGISTRY.register("tungsten_ore", () -> new TungstenOreBlock());
	public static final RegistryObject<Block> TUNGSTEN_BLOCK = REGISTRY.register("tungsten_block", () -> new TungstenBlockBlock());
	public static final RegistryObject<Block> RAW_TUNGSTEN_BLOCK = REGISTRY.register("raw_tungsten_block", () -> new RawTungstenBlockBlock());
	public static final RegistryObject<Block> FLUORITE_ORE = REGISTRY.register("fluorite_ore", () -> new FluoriteOreBlock());
	public static final RegistryObject<Block> FLUORITE_BLOCK = REGISTRY.register("fluorite_block", () -> new FluoriteBlockBlock());
	public static final RegistryObject<Block> OBSIDIAN_GLASS = REGISTRY.register("obsidian_glass", () -> new ObsidianGlassBlock());
	public static final RegistryObject<Block> SPECTRAL_BLOCK = REGISTRY.register("spectral_block", () -> new SpectralBlockBlock());
	public static final RegistryObject<Block> VANTABLACK = REGISTRY.register("vantablack", () -> new VantablackBlock());
	public static final RegistryObject<Block> RAINBOW = REGISTRY.register("rainbow", () -> new RainbowBlock());
	public static final RegistryObject<Block> BIRYLLIUM_ORE = REGISTRY.register("biryllium_ore", () -> new BirylliumOreBlock());
	public static final RegistryObject<Block> BIRYLLIUM_BLOCK = REGISTRY.register("biryllium_block", () -> new BirylliumBlockBlock());
	public static final RegistryObject<Block> BIRYLLIUM_BLOCK_REFINED = REGISTRY.register("biryllium_block_refined", () -> new ByrilliumBlockRefinedBlock());
	public static final RegistryObject<Block> OLYMPIAN_GRASS = REGISTRY.register("olympian_grass", () -> new OlympianGrassBlock());
	public static final RegistryObject<Block> OLYMPIAN_STONE = REGISTRY.register("olympian_stone", () -> new OlympianStoneBlock());
	public static final RegistryObject<Block> VANTAWHITE = REGISTRY.register("vantawhite", () -> new VantawhiteBlock());
	public static final RegistryObject<Block> GRIDSTONE = REGISTRY.register("gridstone", () -> new GridstoneBlock());
	public static final RegistryObject<Block> GRIDSTONE_TILES = REGISTRY.register("gridstone_tiles", () -> new GridstoneTilesBlock());
	public static final RegistryObject<Block> GRIDSTONE_BLOCK = REGISTRY.register("gridstone_block", () -> new GridstoneBlockBlock());
	public static final RegistryObject<Block> GRIDLIGHT_TILES = REGISTRY.register("gridlight_tiles", () -> new GridlightTilesBlock());
	public static final RegistryObject<Block> GRIDLIGHT_BLOCK = REGISTRY.register("gridlight_block", () -> new GridlightBlockBlock());
	public static final RegistryObject<Block> GRIDSTONE_SLAB = REGISTRY.register("gridstone_slab", () -> new GridstoneSlabBlock());
	public static final RegistryObject<Block> GRIDSTONE_STAIRS = REGISTRY.register("gridstone_stairs", () -> new GridstoneStairsBlock());
	public static final RegistryObject<Block> GRIDSTONE_TILES_SLAB = REGISTRY.register("gridstone_tiles_slab", () -> new GridstoneTilesSlabBlock());
	public static final RegistryObject<Block> GRIDSTONE_TILES_STAIRS = REGISTRY.register("gridstone_tiles_stairs", () -> new GridstoneTilesStairsBlock());
	public static final RegistryObject<Block> GRIDPORTAL = REGISTRY.register("gridportal", () -> new GridportalBlock());
	public static final RegistryObject<Block> GRIDGLASS_BLOCK = REGISTRY.register("gridglass_block", () -> new GridglassBlockBlock());
	public static final RegistryObject<Block> GRIDGLASS = REGISTRY.register("gridglass", () -> new GridglassBlock());
	public static final RegistryObject<Block> GRIDGLASS_TILES = REGISTRY.register("gridglass_tiles", () -> new GridglassTilesBlock());
	public static final RegistryObject<Block> GRIDSTONE_BLOCK_TILE = REGISTRY.register("gridstone_block_tile", () -> new GridstoneBlockTileBlock());
	public static final RegistryObject<Block> CORRUPTED_LIQUID = REGISTRY.register("corrupted_liquid", () -> new CorruptedLiquidBlock());
	public static final RegistryObject<Block> LONG_TNT = REGISTRY.register("long_tnt", () -> new LongTntBlock());
	public static final RegistryObject<Block> BLUE_SAND = REGISTRY.register("blue_sand", () -> new BlueSandBlock());
	public static final RegistryObject<Block> BLUE_SANDSTONE = REGISTRY.register("blue_sandstone", () -> new BlueSandstoneBlock());
	public static final RegistryObject<Block> BLUE_SANDSTONE_STAIRS = REGISTRY.register("blue_sandstone_stairs", () -> new BlueSandstoneStairsBlock());
	public static final RegistryObject<Block> BLUE_SANDSTONE_SLAB = REGISTRY.register("blue_sandstone_slab", () -> new BlueSandstoneSlabBlock());
	public static final RegistryObject<Block> BLUE_SANDSTONE_WALL = REGISTRY.register("blue_sandstone_wall", () -> new BlueSandstoneWallBlock());
	public static final RegistryObject<Block> BLUE_CHISELED_SANDSTONE = REGISTRY.register("blue_chiseled_sandstone", () -> new BlueChiseledSandstoneBlock());
	public static final RegistryObject<Block> BLUE_CUT_SANDSTONE = REGISTRY.register("blue_cut_sandstone", () -> new BlueCutSandstoneBlock());
	public static final RegistryObject<Block> BLUE_CUT_SANDSTONE_SLAB = REGISTRY.register("blue_cut_sandstone_slab", () -> new BlueCutSandstoneSlabBlock());
	public static final RegistryObject<Block> BLUE_SMOOTH_SANDSTONE = REGISTRY.register("blue_smooth_sandstone", () -> new BlueSmoothSandstoneBlock());
	public static final RegistryObject<Block> BLUE_SMOOTH_SANDSTONE_STAIRS = REGISTRY.register("blue_smooth_sandstone_stairs", () -> new BlueSmoothSandstoneStairsBlock());
	public static final RegistryObject<Block> BLUE_SMOOTH_SANDSTONE_SLAB = REGISTRY.register("blue_smooth_sandstone_slab", () -> new BlueSmoothSandstoneSlabBlock());

	// Start of user code block custom blocks
	// End of user code block custom blocks
	@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
	public static class BlocksClientSideHandler {
		@SubscribeEvent
		public static void blockColorLoad(RegisterColorHandlersEvent.Block event) {
			OlympianGrassBlock.blockColorLoad(event);
		}

		@SubscribeEvent
		public static void itemColorLoad(RegisterColorHandlersEvent.Item event) {
			OlympianGrassBlock.itemColorLoad(event);
		}
	}
}
