
package net.mcreator.newzabri.block;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.client.event.ModelRegistryEvent;

import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.block.SoundType;
import net.minecraft.block.Block;

import net.mcreator.newzabri.ElementsNewzabriMod;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraft.world.Teleporter;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.util.BlockRenderLayer;

@ElementsNewzabriMod.ModElement.Tag
public class BlockParadoxFinish extends ElementsNewzabriMod.ModElement {
	@GameRegistry.ObjectHolder("newzabri:paradox_finish")
	public static final Block block = null;
	public BlockParadoxFinish(ElementsNewzabriMod instance) {
		super(instance, 54);
	}

	@Override
	public void initElements() {
		elements.blocks.add(() -> new BlockCustom().setRegistryName("paradox_finish"));
		elements.items.add(() -> new ItemBlock(block).setRegistryName(block.getRegistryName()));
	}

	@SideOnly(Side.CLIENT)
	@Override
	public void registerModels(ModelRegistryEvent event) {
		ModelLoader.setCustomModelResourceLocation(Item.getItemFromBlock(block), 0,
				new ModelResourceLocation("newzabri:paradox_finish", "inventory"));
	}
	public static class BlockCustom extends Block {
		public BlockCustom() {
			super(Material.ROCK);
			setUnlocalizedName("paradox_finish");
			setSoundType(SoundType.GROUND);
			setHardness(1F);
			setResistance(10F);
			setLightLevel(0F);
			setLightOpacity(255);
			setCreativeTab(null);
			setBlockUnbreakable();
		}

		@SideOnly(Side.CLIENT)
		@Override
		public BlockRenderLayer getBlockLayer() {
			return BlockRenderLayer.TRANSLUCENT;
		}

		@Override
		public boolean isFullCube(IBlockState state) {
			return false;
		}

		@Override
		public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess source, BlockPos pos) {
			return new AxisAlignedBB(0, 0, 0, 0, 0, 0);
		}

		@Override
		public boolean isOpaqueCube(IBlockState state) {
			return false;
		}

		@Override
		public void onEntityCollidedWithBlock(World worldIn, BlockPos pos, IBlockState state, Entity entityIn) {
			if (!worldIn.isRemote && !entityIn.isRiding() && !entityIn.isBeingRidden() && entityIn instanceof EntityPlayerMP) {
				EntityPlayerMP thePlayer = (EntityPlayerMP) entityIn;
				if (thePlayer.timeUntilPortal > 0) {
					thePlayer.timeUntilPortal = 10;
				} else if (thePlayer.dimension != 14) {
					thePlayer.timeUntilPortal = 10;
					ReflectionHelper.setPrivateValue(EntityPlayerMP.class, thePlayer, true, "invulnerableDimensionChange", "field_184851_cj");
					if (!thePlayer.world.isRemote && !thePlayer.isRiding() && !thePlayer.isBeingRidden() && thePlayer instanceof EntityPlayerMP) {
						int dimensionID = 14;
						class TeleporterDirect extends Teleporter {
							public TeleporterDirect(WorldServer worldserver) {
								super(worldserver);
							}

							@Override
							public void placeInPortal(Entity entity, float yawrotation) {
							}

							@Override
							public boolean placeInExistingPortal(Entity entity, float yawrotation) {
								return true;
							}

							@Override
							public boolean makePortal(Entity entity) {
								return true;
							}
						}
						EntityPlayerMP _player = (EntityPlayerMP) thePlayer;
						_player.mcServer.getPlayerList().transferPlayerToDimension(_player, dimensionID, new TeleporterDirect(_player.getServerWorld()));
						_player.connection.setPlayerLocation(DimensionManager.getWorld(dimensionID).getSpawnPoint().getX(),
								DimensionManager.getWorld(dimensionID).getSpawnPoint().getY() + 20,
								DimensionManager.getWorld(dimensionID).getSpawnPoint().getZ(), _player.rotationYaw, _player.rotationPitch);
					}

				} else {
					thePlayer.timeUntilPortal = 10;
					ReflectionHelper.setPrivateValue(EntityPlayerMP.class, thePlayer, true, "invulnerableDimensionChange", "field_184851_cj");
					if (!thePlayer.world.isRemote && !thePlayer.isRiding() && !thePlayer.isBeingRidden() && thePlayer instanceof EntityPlayerMP) {
						int dimensionID = 0;
						class TeleporterDirect extends Teleporter {
							public TeleporterDirect(WorldServer worldserver) {
								super(worldserver);
							}

							@Override
							public void placeInPortal(Entity entity, float yawrotation) {
							}

							@Override
							public boolean placeInExistingPortal(Entity entity, float yawrotation) {
								return true;
							}

							@Override
							public boolean makePortal(Entity entity) {
								return true;
							}
						}
						EntityPlayerMP _player = (EntityPlayerMP) thePlayer;
						_player.mcServer.getPlayerList().transferPlayerToDimension(_player, dimensionID, new TeleporterDirect(_player.getServerWorld()));
						_player.connection.setPlayerLocation(DimensionManager.getWorld(dimensionID).getSpawnPoint().getX(),
								DimensionManager.getWorld(dimensionID).getSpawnPoint().getY() + 20,
								DimensionManager.getWorld(dimensionID).getSpawnPoint().getZ(), _player.rotationYaw, _player.rotationPitch);
					}

				}
			}
		}
	}
}
