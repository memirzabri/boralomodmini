
package net.mcreator.newzabri.item;

import org.lwjgl.opengl.GL11;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.client.event.ModelRegistryEvent;

import net.minecraft.world.World;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.item.EnumAction;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.init.Enchantments;
import net.minecraft.entity.projectile.EntityTippedArrow;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelBase;

import net.mcreator.newzabri.procedure.ProcedureResettingSwordBulletHitsBlock;
import net.mcreator.newzabri.ElementsNewzabriMod;

import java.util.Map;
import java.util.HashMap;

import com.google.common.collect.Multimap;

@ElementsNewzabriMod.ModElement.Tag
public class ItemResettingSword extends ElementsNewzabriMod.ModElement {
	@GameRegistry.ObjectHolder("newzabri:resetting_sword")
	public static final Item block = null;
	public static final int ENTITYID = 6;
	public ItemResettingSword(ElementsNewzabriMod instance) {
		super(instance, 12);
	}

	@Override
	public void initElements() {
		elements.items.add(() -> new RangedItem());
		elements.entities.add(() -> EntityEntryBuilder.create().entity(EntityArrowCustom.class)
				.id(new ResourceLocation("newzabri", "entitybulletresetting_sword"), ENTITYID).name("entitybulletresetting_sword")
				.tracker(64, 1, true).build());
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void registerModels(ModelRegistryEvent event) {
		ModelLoader.setCustomModelResourceLocation(block, 0, new ModelResourceLocation("newzabri:resetting_sword", "inventory"));
	}

	@SideOnly(Side.CLIENT)
	@Override
	public void preInit(FMLPreInitializationEvent event) {
		RenderingRegistry.registerEntityRenderingHandler(EntityArrowCustom.class, renderManager -> {
			return new RenderCustom(renderManager);
		});
	}
	public static class RangedItem extends Item {
		public RangedItem() {
			super();
			setMaxDamage(100);
			setFull3D();
			setUnlocalizedName("resetting_sword");
			setRegistryName("resetting_sword");
			maxStackSize = 1;
			setCreativeTab(CreativeTabs.COMBAT);
		}

		@Override
		public Multimap<String, AttributeModifier> getItemAttributeModifiers(EntityEquipmentSlot slot) {
			Multimap<String, AttributeModifier> multimap = super.getItemAttributeModifiers(slot);
			if (slot == EntityEquipmentSlot.MAINHAND) {
				multimap.put(SharedMonsterAttributes.ATTACK_DAMAGE.getName(),
						new AttributeModifier(ATTACK_DAMAGE_MODIFIER, "Ranged item modifier", (double) 3, 0));
				multimap.put(SharedMonsterAttributes.ATTACK_SPEED.getName(),
						new AttributeModifier(ATTACK_SPEED_MODIFIER, "Ranged item modifier", -2.4, 0));
			}
			return multimap;
		}

		@Override
		public void onPlayerStoppedUsing(ItemStack itemstack, World world, EntityLivingBase entityLivingBase, int timeLeft) {
			if (!world.isRemote && entityLivingBase instanceof EntityPlayerMP) {
				EntityPlayerMP entity = (EntityPlayerMP) entityLivingBase;
				int slotID = -1;
				for (int i = 0; i < entity.inventory.mainInventory.size(); i++) {
					ItemStack stack = entity.inventory.mainInventory.get(i);
					if (stack != null && stack.getItem() == new ItemStack(ItemResettingSword.block, (int) (1)).getItem()
							&& stack.getMetadata() == new ItemStack(ItemResettingSword.block, (int) (1)).getMetadata()) {
						slotID = i;
						break;
					}
				}
				if (entity.capabilities.isCreativeMode || EnchantmentHelper.getEnchantmentLevel(Enchantments.INFINITY, itemstack) > 0
						|| slotID != -1) {
					float power = 1.5f;
					EntityArrowCustom entityarrow = new EntityArrowCustom(world, entity);
					entityarrow.shoot(entity.getLookVec().x, entity.getLookVec().y, entity.getLookVec().z, power * 2, 0);
					entityarrow.setSilent(true);
					entityarrow.setIsCritical(false);
					entityarrow.setDamage(1);
					entityarrow.setKnockbackStrength(1);
					itemstack.damageItem(1, entity);
					int x = (int) entity.posX;
					int y = (int) entity.posY;
					int z = (int) entity.posZ;
					world.playSound((EntityPlayer) null, (double) x, (double) y, (double) z,
							(net.minecraft.util.SoundEvent) net.minecraft.util.SoundEvent.REGISTRY
									.getObject(new ResourceLocation(("entity.arrow.shoot"))),
							SoundCategory.NEUTRAL, 1, 1f / (itemRand.nextFloat() * 0.5f + 1f) + (power / 2));
					if (entity.capabilities.isCreativeMode) {
						entityarrow.pickupStatus = EntityArrow.PickupStatus.CREATIVE_ONLY;
					} else {
						if (new ItemStack(ItemResettingSword.block, (int) (1)).isItemStackDamageable()) {
							ItemStack stack = entity.inventory.getStackInSlot(slotID);
							if (stack.attemptDamageItem(1, itemRand, entity)) {
								stack.shrink(1);
								stack.setItemDamage(0);
							}
						} else {
							entity.inventory.clearMatchingItems(new ItemStack(ItemResettingSword.block, (int) (1)).getItem(), -1, 1, null);
						}
					}
					if (!world.isRemote)
						world.spawnEntity(entityarrow);
				}
			}
		}

		@Override
		public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer entity, EnumHand hand) {
			entity.setActiveHand(hand);
			return new ActionResult(EnumActionResult.SUCCESS, entity.getHeldItem(hand));
		}

		@Override
		public EnumAction getItemUseAction(ItemStack itemstack) {
			return EnumAction.BOW;
		}

		@Override
		public int getMaxItemUseDuration(ItemStack itemstack) {
			return 72000;
		}
	}

	public static class EntityArrowCustom extends EntityTippedArrow {
		public EntityArrowCustom(World a) {
			super(a);
		}

		public EntityArrowCustom(World worldIn, double x, double y, double z) {
			super(worldIn, x, y, z);
		}

		public EntityArrowCustom(World worldIn, EntityLivingBase shooter) {
			super(worldIn, shooter);
		}

		@Override
		protected void arrowHit(EntityLivingBase entity) {
			super.arrowHit(entity);
			entity.setArrowCountInEntity(entity.getArrowCountInEntity() - 1);
		}

		@Override
		public void onUpdate() {
			super.onUpdate();
			int x = (int) this.posX;
			int y = (int) this.posY;
			int z = (int) this.posZ;
			World world = this.world;
			Entity entity = (Entity) shootingEntity;
			if (this.inGround) {
				{
					Map<String, Object> $_dependencies = new HashMap<>();
					$_dependencies.put("x", x);
					$_dependencies.put("y", y);
					$_dependencies.put("z", z);
					$_dependencies.put("world", world);
					ProcedureResettingSwordBulletHitsBlock.executeProcedure($_dependencies);
				}
				this.world.removeEntity(this);
			}
		}
	}

	public static class RenderCustom extends Render {
		private static final ResourceLocation texture = new ResourceLocation("newzabri:textures/redkey_entity.png");
		public RenderCustom(RenderManager renderManager) {
			super(renderManager);
			shadowSize = 0.1f;
		}

		@Override
		public void doRender(Entity bullet, double d, double d1, double d2, float f, float f1) {
			bindEntityTexture(bullet);
			GL11.glPushMatrix();
			GL11.glTranslatef((float) d, (float) d1, (float) d2);
			GL11.glRotatef(f, 0, 1, 0);
			GL11.glRotatef(90f - bullet.prevRotationPitch - (bullet.rotationPitch - bullet.prevRotationPitch) * f1, 1, 0, 0);
			ModelBase model = new Modelproximity_projection_keys_projectile();
			model.render(bullet, 0, 0, 0, 0, 0, 0.0625f);
			GL11.glPopMatrix();
		}

		@Override
		protected ResourceLocation getEntityTexture(Entity entity) {
			return texture;
		}
	}

	// Made with Blockbench 4.10.4
	// Exported for Minecraft version 1.7 - 1.12
	// Paste this class into your mod and generate all required imports
	public static class Modelproximity_projection_keys_projectile extends ModelBase {
		private final ModelRenderer bone;
		public Modelproximity_projection_keys_projectile() {
			textureWidth = 128;
			textureHeight = 128;
			bone = new ModelRenderer(this);
			bone.setRotationPoint(0.0F, 24.0F, -8.0F);
			setRotationAngle(bone, 0.0F, 0.0F, 0.7854F);
			bone.cubeList.add(new ModelBox(bone, 49, 8, 9.0F, 8.0F, 1.5F, 4, 4, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 27, 82, 9.0F, 6.0F, 1.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 88, 110, 9.0F, 5.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 110, 85, 11.0F, 7.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 110, 80, 6.0F, 8.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 54, 110, 8.0F, 10.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 11, 82, 7.0F, 8.0F, 1.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 67, 79, -1.0F, 0.0F, 1.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 45, 48, 1.0F, 0.0F, 1.5F, 4, 4, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 81, 42, 1.0F, -2.0F, 1.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 82, 108, 3.0F, -1.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 21, 109, -2.0F, 0.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 66, 109, 0.0F, 2.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 110, 2, 1.0F, -3.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 110, 9, 5.0F, 1.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 78, 81, 5.0F, 2.0F, 1.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 110, 16, 7.0F, 3.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 49, 0, 5.0F, 4.0F, 1.5F, 4, 4, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 33, 110, 4.0F, 6.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 0, 82, 3.0F, 4.0F, 1.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 45, 110, 2.0F, 4.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 30, 45, -3.0F, -4.0F, 1.5F, 4, 4, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 78, 20, -3.0F, -6.0F, 1.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 78, 28, -5.0F, -4.0F, 1.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 60, 107, -3.0F, -7.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 107, 97, -1.0F, -5.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 98, 107, -6.0F, -4.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 107, 107, -4.0F, -2.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 0, 108, -10.0F, -8.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 78, 36, -9.0F, -8.0F, 1.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 9, 108, -8.0F, -6.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 45, 32, -7.0F, -8.0F, 1.5F, 4, 4, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 108, 42, -5.0F, -9.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 78, 69, -7.0F, -10.0F, 1.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 108, 47, -7.0F, -11.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 108, 52, -11.0F, -15.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 108, 57, -12.0F, -10.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 108, 65, -14.0F, -12.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 108, 72, -9.0F, -13.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 19, 79, -11.0F, -14.0F, 1.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 0, 48, -11.0F, -12.0F, 1.5F, 4, 4, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 46, 79, -13.0F, -12.0F, 1.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 15, 43, -15.0F, -16.0F, 1.5F, 4, 4, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 49, 63, -17.0F, -27.0F, 1.5F, 3, 3, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 36, 63, -26.0F, -18.0F, 1.5F, 3, 3, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 0, 63, -28.0F, -29.0F, 1.5F, 3, 3, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 60, 29, -25.0F, -26.0F, 1.5F, 3, 3, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 16, 17, -23.0F, -24.0F, 1.5F, 6, 6, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 76, 60, -15.0F, -18.0F, 1.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 27, 107, -13.0F, -17.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 107, 30, -15.0F, -19.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 78, 3, -17.0F, -16.0F, 1.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 59, 76, -17.0F, -20.0F, 1.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 107, 35, -18.0F, -16.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 39, 107, -16.0F, -14.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 30, 53, -19.0F, -18.0F, 1.5F, 4, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 76, 106, -17.0F, -21.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 107, 25, -20.0F, -18.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 15, 106, -22.0F, -18.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 92, 105, -23.0F, -18.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 54, 105, -23.0F, -17.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 45, 105, -24.0F, -20.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 103, 102, -27.0F, -26.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 86, 103, -25.0F, -28.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 84, 63, -26.0F, -26.0F, 1.5F, 1, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 104, 7, -24.0F, -23.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 104, 0, -22.0F, -25.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 54, 82, -25.0F, -27.0F, 1.5F, 2, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 33, 105, -24.0F, -19.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 104, 90, -25.0F, -19.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 104, 83, -17.0F, -23.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 104, 78, -17.0F, -24.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 70, 104, -16.0F, -24.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 21, 104, -19.0F, -25.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 104, 20, -18.0F, -25.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 104, 14, -18.0F, -26.0F, 1.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 34, 8, 9.0F, 8.0F, 6.5F, 4, 4, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 32, 70, 9.0F, 6.0F, 6.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 70, 33, 7.0F, 8.0F, 6.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 37, 95, 9.0F, 5.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 95, 38, 11.0F, 7.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 53, 95, 6.0F, 8.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 62, 95, 8.0F, 10.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 95, 93, 2.0F, 4.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 43, 70, 3.0F, 4.0F, 6.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 96, 43, 4.0F, 6.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 15, 35, 5.0F, 4.0F, 6.5F, 4, 4, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 96, 48, 7.0F, 3.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 70, 66, 5.0F, 2.0F, 6.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 96, 53, 5.0F, 1.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 96, 61, 1.0F, -3.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 96, 68, 0.0F, 2.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 85, 96, -2.0F, 0.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 27, 97, 3.0F, -1.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 67, 72, 1.0F, -2.0F, 6.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 35, 16, 1.0F, 0.0F, 6.5F, 4, 4, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 19, 73, -1.0F, 0.0F, 6.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 73, 47, -13.0F, -12.0F, 6.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 30, 35, -11.0F, -12.0F, 6.5F, 4, 4, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 51, 73, -11.0F, -14.0F, 6.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 43, 97, -9.0F, -13.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 68, 97, -14.0F, -12.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 0, 98, -12.0F, -10.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 98, 5, -11.0F, -15.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 9, 98, -7.0F, -11.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 75, 14, -7.0F, -10.0F, 6.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 98, 12, -5.0F, -9.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 0, 40, -7.0F, -8.0F, 6.5F, 4, 4, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 98, 18, -8.0F, -6.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 75, 75, -9.0F, -8.0F, 6.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 98, 23, -10.0F, -8.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 98, 76, -4.0F, -2.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 98, 81, -6.0F, -4.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 98, 88, -1.0F, -5.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 91, 98, -3.0F, -7.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 0, 76, -5.0F, -4.0F, 6.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 11, 76, -3.0F, -6.0F, 6.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 42, 24, -3.0F, -4.0F, 6.5F, 4, 4, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 21, 99, -16.0F, -14.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 74, 99, -18.0F, -16.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 27, 76, -17.0F, -16.0F, 6.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 33, 100, -15.0F, -19.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 49, 100, -13.0F, -17.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 38, 76, -15.0F, -18.0F, 6.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 42, 40, -15.0F, -16.0F, 6.5F, 4, 4, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 58, 100, -20.0F, -18.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 97, 100, -17.0F, -21.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 15, 51, -19.0F, -18.0F, 6.5F, 4, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 76, 53, -17.0F, -20.0F, 6.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 0, 10, -23.0F, -24.0F, 6.5F, 6, 6, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 57, 22, -17.0F, -27.0F, 6.5F, 3, 3, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 57, 37, -26.0F, -18.0F, 6.5F, 3, 3, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 15, 101, -22.0F, -18.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 101, 28, -23.0F, -18.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 101, 33, -23.0F, -17.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 80, 101, -24.0F, -20.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 101, 95, -24.0F, -19.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 27, 102, -25.0F, -19.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 39, 102, -17.0F, -23.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 102, 40, -17.0F, -24.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 102, 45, -16.0F, -24.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 102, 50, -19.0F, -25.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 102, 55, -18.0F, -25.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 102, 63, -18.0F, -26.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 57, 44, -28.0F, -29.0F, 6.5F, 3, 3, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 26, 59, -25.0F, -26.0F, 6.5F, 3, 3, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 64, 102, -24.0F, -23.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 102, 70, -22.0F, -25.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 38, 82, -25.0F, -27.0F, 6.5F, 2, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 84, 56, -26.0F, -26.0F, 6.5F, 1, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 0, 103, -27.0F, -26.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 9, 103, -25.0F, -28.0F, 6.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 19, 0, 9.0F, 8.0F, 11.5F, 4, 4, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 61, 5, 9.0F, 6.0F, 11.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 62, 13, 7.0F, 8.0F, 11.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 19, 85, 9.0F, 5.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 46, 85, 11.0F, 7.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 62, 85, 6.0F, 8.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 71, 85, 8.0F, 10.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 86, 0, 2.0F, 4.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 62, 63, 3.0F, 4.0F, 11.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 86, 14, 4.0F, 6.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 19, 8, 5.0F, 4.0F, 11.5F, 4, 4, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 86, 23, 7.0F, 3.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 13, 64, 5.0F, 2.0F, 11.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 86, 31, 5.0F, 1.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 86, 72, 1.0F, -3.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 86, 77, 0.0F, 2.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 86, 84, -2.0F, 0.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 35, 87, 3.0F, -1.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 65, 51, 1.0F, -2.0F, 11.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 0, 20, 1.0F, 0.0F, 11.5F, 4, 4, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 24, 66, -1.0F, 0.0F, 11.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 67, 19, -13.0F, -12.0F, 11.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 12, 27, -11.0F, -12.0F, 11.5F, 4, 4, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 67, 41, -11.0F, -14.0F, 11.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 52, 87, -9.0F, -13.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 77, 87, -14.0F, -12.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 0, 88, -12.0F, -10.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 9, 88, -11.0F, -15.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 25, 88, -7.0F, -11.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 68, 57, -7.0F, -10.0F, 11.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 89, 5, -5.0F, -9.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 27, 27, -7.0F, -8.0F, 11.5F, 4, 4, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 89, 36, -8.0F, -6.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 69, 0, -9.0F, -8.0F, 11.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 83, 89, -10.0F, -8.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 15, 90, -4.0F, -2.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 41, 90, -6.0F, -4.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 90, 45, -1.0F, -5.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 90, 51, -3.0F, -7.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 59, 69, -5.0F, -4.0F, 11.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 0, 70, -3.0F, -6.0F, 11.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 0, 32, -3.0F, -4.0F, 11.5F, 4, 4, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 58, 90, -16.0F, -14.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 90, 59, -18.0F, -16.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 70, 8, -17.0F, -16.0F, 11.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 90, 66, -15.0F, -19.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 67, 90, -13.0F, -17.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 11, 70, -15.0F, -18.0F, 11.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 34, 0, -15.0F, -16.0F, 11.5F, 4, 4, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 89, 91, -20.0F, -18.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 92, 10, -17.0F, -21.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 50, 16, -19.0F, -18.0F, 11.5F, 4, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 70, 25, -17.0F, -20.0F, 11.5F, 2, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 0, 0, -23.0F, -24.0F, 11.5F, 6, 6, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 0, 56, -17.0F, -27.0F, 11.5F, 3, 3, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 42, 56, -26.0F, -18.0F, 11.5F, 3, 3, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 92, 16, -22.0F, -18.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 92, 21, -23.0F, -18.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 92, 26, -23.0F, -17.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 31, 92, -24.0F, -20.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 47, 92, -24.0F, -19.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 73, 92, -25.0F, -19.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 92, 74, -17.0F, -23.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 92, 79, -17.0F, -24.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 92, 86, -16.0F, -24.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 0, 93, -19.0F, -25.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 9, 93, -18.0F, -25.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 21, 93, -18.0F, -26.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 55, 56, -28.0F, -29.0F, 11.5F, 3, 3, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 13, 57, -25.0F, -26.0F, 11.5F, 3, 3, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 79, 94, -24.0F, -23.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 95, 0, -22.0F, -25.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 81, 9, -25.0F, -27.0F, 11.5F, 2, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 84, 48, -26.0F, -26.0F, 11.5F, 1, 2, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 15, 95, -27.0F, -26.0F, 11.5F, 1, 1, 3, 0.0F, false));
			bone.cubeList.add(new ModelBox(bone, 95, 31, -25.0F, -28.0F, 11.5F, 1, 1, 3, 0.0F, false));
		}

		@Override
		public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
			bone.render(f5);
		}

		public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
			modelRenderer.rotateAngleX = x;
			modelRenderer.rotateAngleY = y;
			modelRenderer.rotateAngleZ = z;
		}

		public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity e) {
			super.setRotationAngles(f, f1, f2, f3, f4, f5, e);
		}
	}
}
