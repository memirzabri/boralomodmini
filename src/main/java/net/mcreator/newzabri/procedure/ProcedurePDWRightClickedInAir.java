package net.mcreator.newzabri.procedure;

import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.world.World;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;

import net.mcreator.newzabri.item.ItemPDWBullets;
import net.mcreator.newzabri.ElementsNewzabriMod;

import java.util.Random;
import java.util.Map;

@ElementsNewzabriMod.ModElement.Tag
public class ProcedurePDWRightClickedInAir extends ElementsNewzabriMod.ModElement {
	public ProcedurePDWRightClickedInAir(ElementsNewzabriMod instance) {
		super(instance, 71);
	}

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			System.err.println("Failed to load dependency entity for procedure PDWRightClickedInAir!");
			return;
		}
		if (dependencies.get("itemstack") == null) {
			System.err.println("Failed to load dependency itemstack for procedure PDWRightClickedInAir!");
			return;
		}
		if (dependencies.get("x") == null) {
			System.err.println("Failed to load dependency x for procedure PDWRightClickedInAir!");
			return;
		}
		if (dependencies.get("y") == null) {
			System.err.println("Failed to load dependency y for procedure PDWRightClickedInAir!");
			return;
		}
		if (dependencies.get("z") == null) {
			System.err.println("Failed to load dependency z for procedure PDWRightClickedInAir!");
			return;
		}
		if (dependencies.get("world") == null) {
			System.err.println("Failed to load dependency world for procedure PDWRightClickedInAir!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		ItemStack itemstack = (ItemStack) dependencies.get("itemstack");
		int x = (int) dependencies.get("x");
		int y = (int) dependencies.get("y");
		int z = (int) dependencies.get("z");
		World world = (World) dependencies.get("world");
		if (((((itemstack)).getItemDamage()) <= 41)) {
			if (entity instanceof EntityLivingBase) { // EntityLivingBase is used instead of LivingEntity in 1.12.2
				Entity _ent = entity;
				if (!_ent.world.isRemote) { // .isRemote is a field, not a method in 1.12.2
					ItemPDWBullets.shoot(_ent.world, (EntityLivingBase) entity, new Random(), (float) 5, (float) 0.3, (int) 0.3);
				}
			}
			world.playSound((EntityPlayer) null, x, y, z,
					(net.minecraft.util.SoundEvent) net.minecraft.util.SoundEvent.REGISTRY.getObject(new ResourceLocation("block.anvil.hit")),
					SoundCategory.NEUTRAL, (float) 1, (float) 1);
			new Object() {
				private int ticks = 0;
				private int waitTicks;
				private World world;
				public void start(World world, int waitTicks) {
					this.waitTicks = waitTicks;
					MinecraftForge.EVENT_BUS.register(this);
					this.world = world;
				}

				@SubscribeEvent
				public void tick(TickEvent.ServerTickEvent event) {
					if (event.phase == TickEvent.Phase.END) {
						this.ticks += 1;
						if (this.ticks >= this.waitTicks) {
							run();
						}
					}
				}

				private void run() {
					if (((((itemstack)).getItemDamage()) <= 42)) {
						{
							ItemStack _ist = (itemstack);
							if (_ist.attemptDamageItem((int) 1, new Random(), null)) {
								_ist.shrink(1);
								_ist.setItemDamage(0);
							}
						}
					}
					MinecraftForge.EVENT_BUS.unregister(this);
				}
			}.start(world, (int) 3);
		} else {
			if (((entity instanceof EntityPlayer)
					? ((EntityPlayer) entity).inventory.hasItemStack(new ItemStack(Items.REDSTONE, (int) (1)))
					: false)) {
				if (entity instanceof EntityPlayer)
					((EntityPlayer) entity).inventory.clearMatchingItems(new ItemStack(Items.REDSTONE, (int) (1)).getItem(), -1, (int) 1, null);
				world.playSound((EntityPlayer) null, x, y, z,
						(net.minecraft.util.SoundEvent) net.minecraft.util.SoundEvent.REGISTRY.getObject(new ResourceLocation("block.anvil.destroy")),
						SoundCategory.NEUTRAL, (float) 1, (float) 1);
				if (entity instanceof EntityPlayer)
					((EntityPlayer) entity).getCooldownTracker().setCooldown(((itemstack)).getItem(), (int) 40);
				new Object() {
					private int ticks = 0;
					private int waitTicks;
					private World world;
					public void start(World world, int waitTicks) {
						this.waitTicks = waitTicks;
						MinecraftForge.EVENT_BUS.register(this);
						this.world = world;
					}

					@SubscribeEvent
					public void tick(TickEvent.ServerTickEvent event) {
						if (event.phase == TickEvent.Phase.END) {
							this.ticks += 1;
							if (this.ticks >= this.waitTicks) {
								run();
							}
						}
					}

					private void run() {
						((itemstack)).setItemDamage((int) 1);
						MinecraftForge.EVENT_BUS.unregister(this);
					}
				}.start(world, (int) 3);
			}
		}
	}
}
