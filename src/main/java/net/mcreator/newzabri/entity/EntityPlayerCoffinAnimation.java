
package net.mcreator.newzabri.entity;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.client.registry.RenderingRegistry;

import net.minecraft.world.biome.Biome;
import net.minecraft.world.World;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.DamageSource;
import net.minecraft.item.Item;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelBase;

import net.mcreator.newzabri.ElementsNewzabriMod;

import java.util.Iterator;
import java.util.ArrayList;

@ElementsNewzabriMod.ModElement.Tag
public class EntityPlayerCoffinAnimation extends ElementsNewzabriMod.ModElement {
	public static final int ENTITYID = 7;
	public static final int ENTITYID_RANGED = 8;
	public EntityPlayerCoffinAnimation(ElementsNewzabriMod instance) {
		super(instance, 20);
	}

	@Override
	public void initElements() {
		elements.entities.add(
				() -> EntityEntryBuilder.create().entity(EntityCustom.class).id(new ResourceLocation("newzabri", "player_coffin_animation"), ENTITYID)
						.name("player_coffin_animation").tracker(64, 3, true).build());
	}

	private Biome[] allbiomes(net.minecraft.util.registry.RegistryNamespaced<ResourceLocation, Biome> in) {
		Iterator<Biome> itr = in.iterator();
		ArrayList<Biome> ls = new ArrayList<Biome>();
		while (itr.hasNext())
			ls.add(itr.next());
		return ls.toArray(new Biome[ls.size()]);
	}

	@SideOnly(Side.CLIENT)
	@Override
	public void preInit(FMLPreInitializationEvent event) {
		RenderingRegistry.registerEntityRenderingHandler(EntityCustom.class, renderManager -> {
			return new RenderLiving(renderManager, new ModelPlayerCoffin(), 0.5f) {
				protected ResourceLocation getEntityTexture(Entity entity) {
					return new ResourceLocation("newzabri:textures/bobby1545bot.png");
				}
			};
		});
	}
	public static class EntityCustom extends EntityMob {
		public EntityCustom(World world) {
			super(world);
			setSize(0.6f, 1.8f);
			experienceValue = 0;
			this.isImmuneToFire = false;
			setNoAI(!true);
			enablePersistence();
		}

		@Override
		protected void initEntityAI() {
			super.initEntityAI();
		}

		@Override
		public EnumCreatureAttribute getCreatureAttribute() {
			return EnumCreatureAttribute.UNDEFINED;
		}

		@Override
		protected boolean canDespawn() {
			return false;
		}

		@Override
		protected Item getDropItem() {
			return null;
		}

		@Override
		public net.minecraft.util.SoundEvent getAmbientSound() {
			return (net.minecraft.util.SoundEvent) net.minecraft.util.SoundEvent.REGISTRY.getObject(new ResourceLocation(""));
		}

		@Override
		public net.minecraft.util.SoundEvent getHurtSound(DamageSource ds) {
			return (net.minecraft.util.SoundEvent) net.minecraft.util.SoundEvent.REGISTRY.getObject(new ResourceLocation("entity.generic.hurt"));
		}

		@Override
		public net.minecraft.util.SoundEvent getDeathSound() {
			return (net.minecraft.util.SoundEvent) net.minecraft.util.SoundEvent.REGISTRY.getObject(new ResourceLocation("entity.generic.death"));
		}

		@Override
		protected float getSoundVolume() {
			return 1.0F;
		}

		@Override
		protected void applyEntityAttributes() {
			super.applyEntityAttributes();
			if (this.getEntityAttribute(SharedMonsterAttributes.ARMOR) != null)
				this.getEntityAttribute(SharedMonsterAttributes.ARMOR).setBaseValue(0D);
			if (this.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED) != null)
				this.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.3D);
			if (this.getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH) != null)
				this.getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(10D);
			if (this.getEntityAttribute(SharedMonsterAttributes.ATTACK_DAMAGE) != null)
				this.getEntityAttribute(SharedMonsterAttributes.ATTACK_DAMAGE).setBaseValue(3D);
		}
	}

	// by MemirZabri A.�? LTD. tarafından tüm hakları alınmıştır.
	public static class ModelPlayerCoffin extends ModelBase {
		private final ModelRenderer Head;
		private final ModelRenderer HatLayer_r1;
		private final ModelRenderer Body;
		private final ModelRenderer BodyLayer_r1;
		private final ModelRenderer RightArm;
		private final ModelRenderer RightArmLayer_r1;
		private final ModelRenderer LeftArm;
		private final ModelRenderer LeftArmLayer_r1;
		private final ModelRenderer RightLeg;
		private final ModelRenderer RightLegLayer_r1;
		private final ModelRenderer LeftLeg;
		private final ModelRenderer LeftLegLayer_r1;
		public ModelPlayerCoffin() {
			textureWidth = 64;
			textureHeight = 64;
			Head = new ModelRenderer(this);
			Head.setRotationPoint(0.0F, 22.0F, 16.0F);
			setRotationAngle(Head, 0.0F, -0.4363F, 0.0F);
			HatLayer_r1 = new ModelRenderer(this);
			HatLayer_r1.setRotationPoint(0.0F, 0.0F, -24.0F);
			Head.addChild(HatLayer_r1);
			setRotationAngle(HatLayer_r1, -1.5708F, 0.0F, 0.0F);
			HatLayer_r1.cubeList.add(new ModelBox(HatLayer_r1, 32, 0, -4.0F, -32.0F, -4.0F, 8, 8, 8, 0.5F, false));
			HatLayer_r1.cubeList.add(new ModelBox(HatLayer_r1, 0, 0, -4.0F, -32.0F, -4.0F, 8, 8, 8, 0.0F, false));
			Body = new ModelRenderer(this);
			Body.setRotationPoint(0.0F, 0.0F, 0.0F);
			BodyLayer_r1 = new ModelRenderer(this);
			BodyLayer_r1.setRotationPoint(0.0F, 22.0F, -8.0F);
			Body.addChild(BodyLayer_r1);
			setRotationAngle(BodyLayer_r1, -1.5708F, 0.0F, 0.0F);
			BodyLayer_r1.cubeList.add(new ModelBox(BodyLayer_r1, 16, 32, -4.0F, -24.0F, -2.0F, 8, 12, 4, 0.25F, false));
			BodyLayer_r1.cubeList.add(new ModelBox(BodyLayer_r1, 16, 16, -4.0F, -24.0F, -2.0F, 8, 12, 4, 0.0F, false));
			RightArm = new ModelRenderer(this);
			RightArm.setRotationPoint(-5.0F, 2.0F, 0.0F);
			RightArmLayer_r1 = new ModelRenderer(this);
			RightArmLayer_r1.setRotationPoint(5.0F, 20.0F, -8.0F);
			RightArm.addChild(RightArmLayer_r1);
			setRotationAngle(RightArmLayer_r1, -1.5708F, 0.0F, 0.0F);
			RightArmLayer_r1.cubeList.add(new ModelBox(RightArmLayer_r1, 40, 32, -8.0F, -24.0F, -2.0F, 4, 12, 4, 0.25F, false));
			RightArmLayer_r1.cubeList.add(new ModelBox(RightArmLayer_r1, 40, 16, -8.0F, -24.0F, -2.0F, 4, 12, 4, 0.0F, false));
			LeftArm = new ModelRenderer(this);
			LeftArm.setRotationPoint(5.0F, 2.0F, 0.0F);
			LeftArmLayer_r1 = new ModelRenderer(this);
			LeftArmLayer_r1.setRotationPoint(-5.0F, 20.0F, -8.0F);
			LeftArm.addChild(LeftArmLayer_r1);
			setRotationAngle(LeftArmLayer_r1, -1.5708F, 0.0F, 0.0F);
			LeftArmLayer_r1.cubeList.add(new ModelBox(LeftArmLayer_r1, 48, 48, 4.0F, -24.0F, -2.0F, 4, 12, 4, 0.25F, false));
			LeftArmLayer_r1.cubeList.add(new ModelBox(LeftArmLayer_r1, 32, 48, 4.0F, -24.0F, -2.0F, 4, 12, 4, 0.0F, false));
			RightLeg = new ModelRenderer(this);
			RightLeg.setRotationPoint(-1.9F, 12.0F, 0.0F);
			RightLegLayer_r1 = new ModelRenderer(this);
			RightLegLayer_r1.setRotationPoint(1.9F, 10.0F, -8.0F);
			RightLeg.addChild(RightLegLayer_r1);
			setRotationAngle(RightLegLayer_r1, -1.5708F, 0.0F, 0.0F);
			RightLegLayer_r1.cubeList.add(new ModelBox(RightLegLayer_r1, 0, 32, -3.9F, -12.0F, -2.0F, 4, 12, 4, 0.25F, false));
			RightLegLayer_r1.cubeList.add(new ModelBox(RightLegLayer_r1, 0, 16, -3.9F, -12.0F, -2.0F, 4, 12, 4, 0.0F, false));
			LeftLeg = new ModelRenderer(this);
			LeftLeg.setRotationPoint(2.9F, 12.0F, 0.0F);
			setRotationAngle(LeftLeg, 0.0F, -0.4363F, 0.0F);
			LeftLegLayer_r1 = new ModelRenderer(this);
			LeftLegLayer_r1.setRotationPoint(-1.9F, 10.0F, -8.0F);
			LeftLeg.addChild(LeftLegLayer_r1);
			setRotationAngle(LeftLegLayer_r1, -1.5708F, 0.0F, 0.0F);
			LeftLegLayer_r1.cubeList.add(new ModelBox(LeftLegLayer_r1, 0, 48, -0.1F, -12.0F, -2.0F, 4, 12, 4, 0.25F, false));
			LeftLegLayer_r1.cubeList.add(new ModelBox(LeftLegLayer_r1, 16, 48, -0.1F, -12.0F, -2.0F, 4, 12, 4, 0.0F, false));
		}

		@Override
		public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
			Head.render(f5);
			Body.render(f5);
			RightArm.render(f5);
			LeftArm.render(f5);
			RightLeg.render(f5);
			LeftLeg.render(f5);
		}

		public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
			modelRenderer.rotateAngleX = x;
			modelRenderer.rotateAngleY = y;
			modelRenderer.rotateAngleZ = z;
		}

		public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity e) {
			super.setRotationAngles(f, f1, f2, f3, f4, f5, e);
			this.RightArm.rotateAngleX = MathHelper.cos(f * 0.6662F + (float) Math.PI) * f1;
			this.LeftLeg.rotateAngleX = MathHelper.cos(f * 1.0F) * -1.0F * f1;
			this.Head.rotateAngleY = f3 / (180F / (float) Math.PI);
			this.Head.rotateAngleX = f4 / (180F / (float) Math.PI);
			this.LeftArm.rotateAngleX = MathHelper.cos(f * 0.6662F + (float) Math.PI) * f1;
			this.RightLeg.rotateAngleX = MathHelper.cos(f * 1.0F) * 1.0F * f1;
		}
	}
}
