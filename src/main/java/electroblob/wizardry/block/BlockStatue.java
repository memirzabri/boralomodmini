package electroblob.wizardry.block;

import electroblob.wizardry.tileentity.TileEntityStatue;
import electroblob.wizardry.util.BlockUtils;
import net.minecraft.block.Block;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import net.mcreator.newzabri.NewzabriModVariables;
import net.mcreator.newzabri.item.ItemStonedEntityItem;
import net.mcreator.newzabri.item.ItemStoneConverterer;

import javax.annotation.Nullable;
import java.util.Random;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumHand;
import java.util.Map;
import java.util.HashMap;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.util.text.TextComponentString;

public class BlockStatue extends Block implements ITileEntityProvider {

	private boolean isIce;

	/** The NBT tag name for storing the petrified flag (used for rendering) in the target's tag compound. */
	public static final String PETRIFIED_NBT_KEY = "petrified";
	/** The NBT tag name for storing the frozen flag (used for rendering) in the target's tag compound. */
	public static final String FROZEN_NBT_KEY = "frozen";

	public BlockStatue(Material material){
		super(material);
		this.isIce = material == Material.ICE;
		if(this.isIce){
			this.setDefaultSlipperiness(0.98f);
			this.setSoundType(SoundType.GLASS);
		}
	}

	// The number of these methods is quite simply ridiculous. This one seems to be for placement logic and block
	// connections (fences, glass panes, etc.)...
	@Override
	public boolean isFullCube(IBlockState state){
		return false;
	}

	// ...this one isn't used much but has something to do with redstone...
	@Override
	public boolean isBlockNormalCube(IBlockState state){
		return false;
	}

	// ... this one is for most other game logic...
	@Override
	public boolean isNormalCube(IBlockState state){
		return false;
	}

	// Forge version of the above method. I still need to override both though because vanilla uses the other one.
	@Override
	public boolean isNormalCube(IBlockState state, IBlockAccess world, BlockPos pos){
		return false;
	}

	// ... and this one is for rendering.
	@Override
	public boolean isOpaqueCube(IBlockState state){
		return false;
	}

	public BlockRenderLayer getRenderLayer(){
		return this.isIce ? BlockRenderLayer.TRANSLUCENT : BlockRenderLayer.SOLID;
	}

	@Override
	public EnumBlockRenderType getRenderType(IBlockState state){
		return this.isIce ? EnumBlockRenderType.MODEL : EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
	}

	@Override
	public boolean hasTileEntity(IBlockState state){
		return true;
	}

	@Override
	public TileEntity createNewTileEntity(World world, int metadata){
		return new TileEntityStatue(this.isIce);
	}

	@Override
	public int quantityDropped(Random random){
		return 0;
	}

	@Override
	public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer entity, EnumHand hand, EnumFacing direction,
	float hitX, float hitY, float hitZ) {
		super.onBlockActivated(world, pos, state, entity, hand, direction, hitX, hitY, hitZ);
		int x = pos.getX();
		int y = pos.getY();
		int z = pos.getZ();
		{
			if ((((entity instanceof EntityLivingBase) ? ((EntityLivingBase) entity).getHeldItemMainhand() : ItemStack.EMPTY)
				.getItem() == new ItemStack(ItemStoneConverterer.block, (int) (1)).getItem())) {
			{
				TileEntityStatue tileentity = (TileEntityStatue)world.getTileEntity(pos);

				world.setBlockState(new BlockPos(pos.getX(), pos.getY(), pos.getZ()), Blocks.AIR.getDefaultState(), 3);

				if(tileentity != null && tileentity.position == 1 && tileentity.creature != null){
					tileentity.creature.getEntityData().removeTag(BlockStatue.PETRIFIED_NBT_KEY);
					tileentity.creature.isDead = false;
				
					world.spawnEntity(tileentity.creature);

					tileentity.creature.isDead = false;

					tileentity.creature.setInWeb();
				}
			}
		}

		}
		return true;
	}

	@Override
	public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
		drops.add(new ItemStack(ItemStonedEntityItem.block, (int) (1)));
	}

	public void breakBlock(World world, BlockPos pos, IBlockState state){

		if(!world.isRemote){

			TileEntityStatue tileentity = (TileEntityStatue)world.getTileEntity(pos);

			// This is only when position == 1 because world.destroyBlock calls this function for the other blocks.
			if(tileentity != null && tileentity.position == 1 && tileentity.creature != null){
				tileentity.creature.getEntityData().removeTag(BlockStatue.PETRIFIED_NBT_KEY);
				tileentity.creature.isDead = false;

				tileentity.creature.setPosition(pos.getX(), 255, pos.getZ());
				world.setBlockState(new BlockPos(pos.getX(), 254, pos.getZ()), Blocks.BARRIER.getDefaultState(), 3);

				tileentity.creature.addPotionEffect(new PotionEffect(MobEffects.SLOWNESS, (int) 999999, (int) 255, (false), (false)));

				
				world.spawnEntity(tileentity.creature);

				tileentity.creature.setInWeb();
				tileentity.creature.setPosition(pos.getX(), 255, pos.getZ());

				NewzabriModVariables.WorldVariables.get(world).stoneuuid = (String) tileentity.creature.getUniqueID().toString();
				NewzabriModVariables.WorldVariables.get(world).syncData(world);
			}
		}

		super.breakBlock(world, pos, state);
	}

	@SuppressWarnings("deprecation")
	@SideOnly(Side.CLIENT)
	@Override
	public boolean shouldSideBeRendered(IBlockState blockState, IBlockAccess blockAccess, BlockPos pos,
			EnumFacing side){

		IBlockState iblockstate = blockAccess.getBlockState(pos.offset(side));
		Block block = iblockstate.getBlock();

		return this.isIce && block == this ? false : super.shouldSideBeRendered(blockState, blockAccess, pos, side);
	}
	
	// Making this an instance method means it works equally well for both types of statue
	public boolean convertToStatue(EntityLiving target, @Nullable EntityLivingBase caster, int duration){
		
		if(target.deathTime > 0) return false;

		BlockPos pos = new BlockPos(target);
		World world = target.world;

		target.hurtTime = 0; // Stops the entity looking red while frozen and the resulting z-fighting
		target.extinguish();

		// Short mobs such as spiders and pigs
		if(BlockUtils.canBlockBeReplaced(world, pos) && BlockUtils.canPlaceBlock(caster, world, pos)){
			
			world.setBlockState(pos, this.getDefaultState());
			if(world.getTileEntity(pos) instanceof TileEntityStatue){
				((TileEntityStatue)world.getTileEntity(pos)).setCreatureAndPart(target, 1, 1);
				((TileEntityStatue)world.getTileEntity(pos)).setLifetime(duration);
			}
			
			target.getEntityData().setBoolean(this.isIce ? FROZEN_NBT_KEY : PETRIFIED_NBT_KEY, true);
			target.setDead();
			return true;
		}
			
		return false;
	}
	
}
