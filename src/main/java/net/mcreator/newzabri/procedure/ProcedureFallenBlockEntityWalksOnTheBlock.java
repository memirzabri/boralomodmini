package net.mcreator.newzabri.procedure;

import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.world.World;
import net.minecraft.potion.PotionEffect;
import net.minecraft.item.ItemStack;
import net.minecraft.init.MobEffects;
import net.minecraft.init.Blocks;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;

import net.mcreator.newzabri.potion.PotionFallenBasla;
import net.mcreator.newzabri.potion.PotionFallen;
import net.mcreator.newzabri.item.ItemFallen5;
import net.mcreator.newzabri.item.ItemFallen4;
import net.mcreator.newzabri.item.ItemFallen3;
import net.mcreator.newzabri.item.ItemFallen2;
import net.mcreator.newzabri.item.ItemFallen1;
import net.mcreator.newzabri.ElementsNewzabriMod;

import java.util.Map;
import java.util.Collection;

@ElementsNewzabriMod.ModElement.Tag
public class ProcedureFallenBlockEntityWalksOnTheBlock extends ElementsNewzabriMod.ModElement {
	public ProcedureFallenBlockEntityWalksOnTheBlock(ElementsNewzabriMod instance) {
		super(instance, 30);
	}

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			System.err.println("Failed to load dependency entity for procedure FallenBlockEntityWalksOnTheBlock!");
			return;
		}
		if (dependencies.get("world") == null) {
			System.err.println("Failed to load dependency world for procedure FallenBlockEntityWalksOnTheBlock!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		World world = (World) dependencies.get("world");
		if ((!(new Object() {
			boolean check() {
				if (entity instanceof EntityLivingBase) {
					Collection<PotionEffect> effects = ((EntityLivingBase) entity).getActivePotionEffects();
					for (PotionEffect effect : effects) {
						if (effect.getPotion() == PotionFallenBasla.potion)
							return true;
					}
				}
				return false;
			}
		}.check()))) {
			if ((!(new Object() {
				boolean check() {
					if (entity instanceof EntityLivingBase) {
						Collection<PotionEffect> effects = ((EntityLivingBase) entity).getActivePotionEffects();
						for (PotionEffect effect : effects) {
							if (effect.getPotion() == PotionFallen.potion)
								return true;
						}
					}
					return false;
				}
			}.check()))) {
				if (entity instanceof EntityLivingBase)
					((EntityLivingBase) entity).addPotionEffect(new PotionEffect(PotionFallenBasla.potion, (int) 120, (int) 1, (false), (false)));
				if (entity instanceof EntityLivingBase)
					((EntityLivingBase) entity).addPotionEffect(new PotionEffect(MobEffects.SLOWNESS, (int) 999999, (int) 255, (false), (false)));
				if (entity instanceof EntityLivingBase)
					((EntityLivingBase) entity).addPotionEffect(new PotionEffect(MobEffects.JUMP_BOOST, (int) 999999, (int) 100, (false), (false)));
				if (entity instanceof EntityPlayer) {
					((EntityPlayer) entity).inventory.armorInventory.set(3, new ItemStack(ItemFallen1.helmet, (int) (1)));
					if (entity instanceof EntityPlayerMP)
						((EntityPlayerMP) entity).inventory.markDirty();
				}
				/* @ItemStack */
				if (entity instanceof EntityPlayer) {
					((EntityPlayer) entity).inventory.armorInventory.set(2, new ItemStack(ItemFallen1.body, (int) (1)));
					if (entity instanceof EntityPlayerMP)
						((EntityPlayerMP) entity).inventory.markDirty();
				}
				/* @ItemStack */
				if (entity instanceof EntityPlayer) {
					((EntityPlayer) entity).inventory.armorInventory.set(1, new ItemStack(ItemFallen1.legs, (int) (1)));
					if (entity instanceof EntityPlayerMP)
						((EntityPlayerMP) entity).inventory.markDirty();
				}
				/* @ItemStack */
				if (entity instanceof EntityPlayer) {
					((EntityPlayer) entity).inventory.armorInventory.set(0, new ItemStack(Blocks.AIR, (int) (1)));
					if (entity instanceof EntityPlayerMP)
						((EntityPlayerMP) entity).inventory.markDirty();
				}
				/* @ItemStack */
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
						if (entity instanceof EntityPlayer) {
							((EntityPlayer) entity).inventory.armorInventory.set(3, new ItemStack(ItemFallen2.helmet, (int) (1)));
							if (entity instanceof EntityPlayerMP)
								((EntityPlayerMP) entity).inventory.markDirty();
						}
						/* @ItemStack */
						if (entity instanceof EntityPlayer) {
							((EntityPlayer) entity).inventory.armorInventory.set(2, new ItemStack(ItemFallen2.body, (int) (1)));
							if (entity instanceof EntityPlayerMP)
								((EntityPlayerMP) entity).inventory.markDirty();
						}
						/* @ItemStack */
						if (entity instanceof EntityPlayer) {
							((EntityPlayer) entity).inventory.armorInventory.set(1, new ItemStack(ItemFallen2.legs, (int) (1)));
							if (entity instanceof EntityPlayerMP)
								((EntityPlayerMP) entity).inventory.markDirty();
						}
						/* @ItemStack */
						if (entity instanceof EntityPlayer) {
							((EntityPlayer) entity).inventory.armorInventory.set(0, new ItemStack(Blocks.AIR, (int) (1)));
							if (entity instanceof EntityPlayerMP)
								((EntityPlayerMP) entity).inventory.markDirty();
						}
						/* @ItemStack */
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
								if (entity instanceof EntityPlayer) {
									((EntityPlayer) entity).inventory.armorInventory.set(3, new ItemStack(ItemFallen3.helmet, (int) (1)));
									if (entity instanceof EntityPlayerMP)
										((EntityPlayerMP) entity).inventory.markDirty();
								}
								/* @ItemStack */
								if (entity instanceof EntityPlayer) {
									((EntityPlayer) entity).inventory.armorInventory.set(2, new ItemStack(ItemFallen3.body, (int) (1)));
									if (entity instanceof EntityPlayerMP)
										((EntityPlayerMP) entity).inventory.markDirty();
								}
								/* @ItemStack */
								if (entity instanceof EntityPlayer) {
									((EntityPlayer) entity).inventory.armorInventory.set(1, new ItemStack(ItemFallen3.legs, (int) (1)));
									if (entity instanceof EntityPlayerMP)
										((EntityPlayerMP) entity).inventory.markDirty();
								}
								/* @ItemStack */
								if (entity instanceof EntityPlayer) {
									((EntityPlayer) entity).inventory.armorInventory.set(0, new ItemStack(Blocks.AIR, (int) (1)));
									if (entity instanceof EntityPlayerMP)
										((EntityPlayerMP) entity).inventory.markDirty();
								}
								/* @ItemStack */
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
										if (entity instanceof EntityPlayer) {
											((EntityPlayer) entity).inventory.armorInventory.set(3, new ItemStack(ItemFallen4.helmet, (int) (1)));
											if (entity instanceof EntityPlayerMP)
												((EntityPlayerMP) entity).inventory.markDirty();
										}
										/* @ItemStack */
										if (entity instanceof EntityPlayer) {
											((EntityPlayer) entity).inventory.armorInventory.set(2, new ItemStack(ItemFallen4.body, (int) (1)));
											if (entity instanceof EntityPlayerMP)
												((EntityPlayerMP) entity).inventory.markDirty();
										}
										/* @ItemStack */
										if (entity instanceof EntityPlayer) {
											((EntityPlayer) entity).inventory.armorInventory.set(1, new ItemStack(ItemFallen4.legs, (int) (1)));
											if (entity instanceof EntityPlayerMP)
												((EntityPlayerMP) entity).inventory.markDirty();
										}
										/* @ItemStack */
										if (entity instanceof EntityPlayer) {
											((EntityPlayer) entity).inventory.armorInventory.set(0, new ItemStack(Blocks.AIR, (int) (1)));
											if (entity instanceof EntityPlayerMP)
												((EntityPlayerMP) entity).inventory.markDirty();
										}
										/* @ItemStack */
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
												if (entity instanceof EntityPlayer) {
													((EntityPlayer) entity).inventory.armorInventory.set(3,
															new ItemStack(ItemFallen5.helmet, (int) (1)));
													if (entity instanceof EntityPlayerMP)
														((EntityPlayerMP) entity).inventory.markDirty();
												}
												/* @ItemStack */
												if (entity instanceof EntityPlayer) {
													((EntityPlayer) entity).inventory.armorInventory.set(2,
															new ItemStack(ItemFallen5.body, (int) (1)));
													if (entity instanceof EntityPlayerMP)
														((EntityPlayerMP) entity).inventory.markDirty();
												}
												/* @ItemStack */
												if (entity instanceof EntityPlayer) {
													((EntityPlayer) entity).inventory.armorInventory.set(1,
															new ItemStack(ItemFallen5.legs, (int) (1)));
													if (entity instanceof EntityPlayerMP)
														((EntityPlayerMP) entity).inventory.markDirty();
												}
												/* @ItemStack */
												if (entity instanceof EntityPlayer) {
													((EntityPlayer) entity).inventory.armorInventory.set(0, new ItemStack(Blocks.AIR, (int) (1)));
													if (entity instanceof EntityPlayerMP)
														((EntityPlayerMP) entity).inventory.markDirty();
												}
												/* @ItemStack */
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
														if (entity instanceof EntityLivingBase)
															((EntityLivingBase) entity).addPotionEffect(
																	new PotionEffect(PotionFallen.potion, (int) 999999, (int) 1, (false), (false)));
														MinecraftForge.EVENT_BUS.unregister(this);
													}
												}.start(world, (int) 20);
												MinecraftForge.EVENT_BUS.unregister(this);
											}
										}.start(world, (int) 20);
										MinecraftForge.EVENT_BUS.unregister(this);
									}
								}.start(world, (int) 20);
								MinecraftForge.EVENT_BUS.unregister(this);
							}
						}.start(world, (int) 20);
						MinecraftForge.EVENT_BUS.unregister(this);
					}
				}.start(world, (int) 20);
			}
		}
	}
}
