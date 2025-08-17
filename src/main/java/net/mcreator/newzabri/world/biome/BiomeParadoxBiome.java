
package net.mcreator.newzabri.world.biome;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

import net.minecraft.world.gen.feature.WorldGenAbstractTree;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.BlockPos;

import net.mcreator.newzabri.block.BlockParadoxOakPlanks;
import net.mcreator.newzabri.ElementsNewzabriMod;

import java.util.Random;

@ElementsNewzabriMod.ModElement.Tag
public class BiomeParadoxBiome extends ElementsNewzabriMod.ModElement {
	@GameRegistry.ObjectHolder("newzabri:paradox_biome")
	public static final BiomeGenCustom biome = null;
	public BiomeParadoxBiome(ElementsNewzabriMod instance) {
		super(instance, 46);
	}

	@Override
	public void initElements() {
		elements.biomes.add(() -> new BiomeGenCustom());
	}

	@Override
	public void init(FMLInitializationEvent event) {
	}
	static class BiomeGenCustom extends Biome {
		public BiomeGenCustom() {
			super(new Biome.BiomeProperties("Paradox Biome").setRainfall(0.5F).setBaseHeight(0.1F).setWaterColor(-16777216).setHeightVariation(0.2F)
					.setTemperature(0.5F));
			setRegistryName("paradox_biome");
			topBlock = BlockParadoxOakPlanks.block.getDefaultState();
			fillerBlock = BlockParadoxOakPlanks.block.getDefaultState();
			decorator.treesPerChunk = 0;
			decorator.flowersPerChunk = 0;
			decorator.grassPerChunk = 0;
			decorator.mushroomsPerChunk = 0;
			decorator.bigMushroomsPerChunk = 0;
			decorator.reedsPerChunk = 0;
			decorator.cactiPerChunk = 0;
			decorator.sandPatchesPerChunk = 0;
			decorator.gravelPatchesPerChunk = 0;
			this.spawnableMonsterList.clear();
			this.spawnableCreatureList.clear();
			this.spawnableWaterCreatureList.clear();
			this.spawnableCaveCreatureList.clear();
		}

		@SideOnly(Side.CLIENT)
		@Override
		public int getGrassColorAtPos(BlockPos pos) {
			return -16777216;
		}

		@SideOnly(Side.CLIENT)
		@Override
		public int getFoliageColorAtPos(BlockPos pos) {
			return -16777216;
		}

		@SideOnly(Side.CLIENT)
		@Override
		public int getSkyColorByTemp(float currentTemperature) {
			return -16777216;
		}

		@Override
		public WorldGenAbstractTree getRandomTreeFeature(Random rand) {
			return super.getRandomTreeFeature(rand);
		}
	}
}
