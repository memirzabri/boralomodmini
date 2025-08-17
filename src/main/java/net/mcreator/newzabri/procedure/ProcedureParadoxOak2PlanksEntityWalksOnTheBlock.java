package net.mcreator.newzabri.procedure;

import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.world.gen.structure.template.Template;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import net.minecraft.world.WorldServer;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.Rotation;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Mirror;
import net.minecraft.util.EnumFacing;
import net.minecraft.server.MinecraftServer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.command.ICommandSender;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;

import net.mcreator.newzabri.entity.EntityBobbyBotSteve;
import net.mcreator.newzabri.NewzabriModVariables;
import net.mcreator.newzabri.ElementsNewzabriMod;

import java.util.Map;

@ElementsNewzabriMod.ModElement.Tag
public class ProcedureParadoxOak2PlanksEntityWalksOnTheBlock extends ElementsNewzabriMod.ModElement {
	public ProcedureParadoxOak2PlanksEntityWalksOnTheBlock(ElementsNewzabriMod instance) {
		super(instance, 52);
	}

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			System.err.println("Failed to load dependency entity for procedure ParadoxOak2PlanksEntityWalksOnTheBlock!");
			return;
		}
		if (dependencies.get("x") == null) {
			System.err.println("Failed to load dependency x for procedure ParadoxOak2PlanksEntityWalksOnTheBlock!");
			return;
		}
		if (dependencies.get("y") == null) {
			System.err.println("Failed to load dependency y for procedure ParadoxOak2PlanksEntityWalksOnTheBlock!");
			return;
		}
		if (dependencies.get("z") == null) {
			System.err.println("Failed to load dependency z for procedure ParadoxOak2PlanksEntityWalksOnTheBlock!");
			return;
		}
		if (dependencies.get("world") == null) {
			System.err.println("Failed to load dependency world for procedure ParadoxOak2PlanksEntityWalksOnTheBlock!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		int x = (int) dependencies.get("x");
		int y = (int) dependencies.get("y");
		int z = (int) dependencies.get("z");
		World world = (World) dependencies.get("world");
		if (((NewzabriModVariables.intheparadox) == (false))) {
			NewzabriModVariables.intheparadox = (boolean) (true);
			NewzabriModVariables.MapVariables.get(world).paradoxplayerx = (double) (entity.posX);
			NewzabriModVariables.MapVariables.get(world).syncData(world);
			NewzabriModVariables.MapVariables.get(world).paradoxplayery = (double) (entity.posY);
			NewzabriModVariables.MapVariables.get(world).syncData(world);
			NewzabriModVariables.MapVariables.get(world).paradoxplayerz = (double) (entity.posZ);
			NewzabriModVariables.MapVariables.get(world).syncData(world);
		}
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
				if ((((NewzabriModVariables.MapVariables.get(world).paradoxplayerx) == (entity.posX))
						&& (((NewzabriModVariables.MapVariables.get(world).paradoxplayery) == (entity.posY))
								&& (((NewzabriModVariables.MapVariables.get(world).paradoxplayerz) == (entity.posZ))
										&& ((entity instanceof EntityBobbyBotSteve.EntityCustom) || (entity instanceof EntityPlayer)))))) {
					if (entity instanceof EntityLivingBase)
						((EntityLivingBase) entity).addPotionEffect(new PotionEffect(MobEffects.SLOWNESS, (int) 280, (int) 255, (false), (false)));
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
							if (((entity.getHorizontalFacing()) == EnumFacing.SOUTH)) {
								if (!world.isRemote && world.getMinecraftServer() != null) {
									world.getMinecraftServer().getCommandManager().executeCommand(new ICommandSender() {
										@Override
										public String getName() {
											return "";
										}

										@Override
										public boolean canUseCommand(int permission, String command) {
											return true;
										}

										@Override
										public World getEntityWorld() {
											return world;
										}

										@Override
										public MinecraftServer getServer() {
											return world.getMinecraftServer();
										}

										@Override
										public boolean sendCommandFeedback() {
											return false;
										}

										@Override
										public BlockPos getPosition() {
											return new BlockPos((int) x, (int) y, (int) z);
										}

										@Override
										public Vec3d getPositionVector() {
											return new Vec3d(x, y, z);
										}
									}, "fill ~10 ~10 ~10 ~-10 ~-10 ~-10 minecraft:planks 0 replace newzabri:paradox_oak_2");
								}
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
										if (!world.isRemote) {
											Template template = ((WorldServer) world).getStructureTemplateManager()
													.getTemplate(world.getMinecraftServer(), new ResourceLocation("newzabri", "paradox_finish"));
											if (template != null) {
												BlockPos spawnTo = new BlockPos((int) (x - 1), (int) y, (int) (z + 38));
												IBlockState iblockstate = world.getBlockState(spawnTo);
												world.notifyBlockUpdate(spawnTo, iblockstate, iblockstate, 3);
												template.addBlocksToWorldChunk(world, spawnTo,
														new PlacementSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE)
																.setChunk((ChunkPos) null).setReplacedBlock((Block) null)
																.setIgnoreStructureBlock(false).setIgnoreEntities(false));
											}
										}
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
												if (!world.isRemote) {
													Template template = ((WorldServer) world).getStructureTemplateManager().getTemplate(
															world.getMinecraftServer(), new ResourceLocation("newzabri", "paradox_finish"));
													if (template != null) {
														BlockPos spawnTo = new BlockPos((int) (x - 1), (int) y, (int) (z + 30));
														IBlockState iblockstate = world.getBlockState(spawnTo);
														world.notifyBlockUpdate(spawnTo, iblockstate, iblockstate, 3);
														template.addBlocksToWorldChunk(world, spawnTo,
																new PlacementSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE)
																		.setChunk((ChunkPos) null).setReplacedBlock((Block) null)
																		.setIgnoreStructureBlock(false).setIgnoreEntities(false));
													}
												}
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
														if (!world.isRemote) {
															Template template = ((WorldServer) world).getStructureTemplateManager().getTemplate(
																	world.getMinecraftServer(), new ResourceLocation("newzabri", "paradox_finish"));
															if (template != null) {
																BlockPos spawnTo = new BlockPos((int) (x - 1), (int) y, (int) (z + 22));
																IBlockState iblockstate = world.getBlockState(spawnTo);
																world.notifyBlockUpdate(spawnTo, iblockstate, iblockstate, 3);
																template.addBlocksToWorldChunk(world, spawnTo,
																		new PlacementSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE)
																				.setChunk((ChunkPos) null).setReplacedBlock((Block) null)
																				.setIgnoreStructureBlock(false).setIgnoreEntities(false));
															}
														}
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
																if (!world.isRemote) {
																	Template template = ((WorldServer) world).getStructureTemplateManager()
																			.getTemplate(world.getMinecraftServer(),
																					new ResourceLocation("newzabri", "paradox_finish"));
																	if (template != null) {
																		BlockPos spawnTo = new BlockPos((int) (x - 1), (int) y, (int) (z + 14));
																		IBlockState iblockstate = world.getBlockState(spawnTo);
																		world.notifyBlockUpdate(spawnTo, iblockstate, iblockstate, 3);
																		template.addBlocksToWorldChunk(world, spawnTo,
																				new PlacementSettings().setRotation(Rotation.NONE)
																						.setMirror(Mirror.NONE).setChunk((ChunkPos) null)
																						.setReplacedBlock((Block) null).setIgnoreStructureBlock(false)
																						.setIgnoreEntities(false));
																	}
																}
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
																		if (!world.isRemote) {
																			Template template = ((WorldServer) world).getStructureTemplateManager()
																					.getTemplate(world.getMinecraftServer(),
																							new ResourceLocation("newzabri", "paradox_finish"));
																			if (template != null) {
																				BlockPos spawnTo = new BlockPos((int) (x - 1), (int) y,
																						(int) (z + 6));
																				IBlockState iblockstate = world.getBlockState(spawnTo);
																				world.notifyBlockUpdate(spawnTo, iblockstate, iblockstate, 3);
																				template.addBlocksToWorldChunk(world, spawnTo, new PlacementSettings()
																						.setRotation(Rotation.NONE).setMirror(Mirror.NONE)
																						.setChunk((ChunkPos) null).setReplacedBlock((Block) null)
																						.setIgnoreStructureBlock(false).setIgnoreEntities(false));
																			}
																		}
																		NewzabriModVariables.intheparadox = (boolean) (false);
																		MinecraftForge.EVENT_BUS.unregister(this);
																	}
																}.start(world, (int) 40);
																MinecraftForge.EVENT_BUS.unregister(this);
															}
														}.start(world, (int) 40);
														MinecraftForge.EVENT_BUS.unregister(this);
													}
												}.start(world, (int) 40);
												MinecraftForge.EVENT_BUS.unregister(this);
											}
										}.start(world, (int) 40);
										MinecraftForge.EVENT_BUS.unregister(this);
									}
								}.start(world, (int) 40);
							} else if (((entity.getHorizontalFacing()) == EnumFacing.NORTH)) {
								if (!world.isRemote && world.getMinecraftServer() != null) {
									world.getMinecraftServer().getCommandManager().executeCommand(new ICommandSender() {
										@Override
										public String getName() {
											return "";
										}

										@Override
										public boolean canUseCommand(int permission, String command) {
											return true;
										}

										@Override
										public World getEntityWorld() {
											return world;
										}

										@Override
										public MinecraftServer getServer() {
											return world.getMinecraftServer();
										}

										@Override
										public boolean sendCommandFeedback() {
											return false;
										}

										@Override
										public BlockPos getPosition() {
											return new BlockPos((int) x, (int) y, (int) z);
										}

										@Override
										public Vec3d getPositionVector() {
											return new Vec3d(x, y, z);
										}
									}, "fill ~10 ~10 ~10 ~-10 ~-10 ~-10 minecraft:planks 0 replace boralo_mod:paradox_oak_2");
								}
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
										if (!world.isRemote) {
											Template template = ((WorldServer) world).getStructureTemplateManager()
													.getTemplate(world.getMinecraftServer(), new ResourceLocation("newzabri", "paradox_finish"));
											if (template != null) {
												BlockPos spawnTo = new BlockPos((int) (x - 1), (int) y, (int) (z - 39));
												IBlockState iblockstate = world.getBlockState(spawnTo);
												world.notifyBlockUpdate(spawnTo, iblockstate, iblockstate, 3);
												template.addBlocksToWorldChunk(world, spawnTo,
														new PlacementSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE)
																.setChunk((ChunkPos) null).setReplacedBlock((Block) null)
																.setIgnoreStructureBlock(false).setIgnoreEntities(false));
											}
										}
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
												if (!world.isRemote) {
													Template template = ((WorldServer) world).getStructureTemplateManager().getTemplate(
															world.getMinecraftServer(), new ResourceLocation("newzabri", "paradox_finish"));
													if (template != null) {
														BlockPos spawnTo = new BlockPos((int) (x - 1), (int) y, (int) (z - 31));
														IBlockState iblockstate = world.getBlockState(spawnTo);
														world.notifyBlockUpdate(spawnTo, iblockstate, iblockstate, 3);
														template.addBlocksToWorldChunk(world, spawnTo,
																new PlacementSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE)
																		.setChunk((ChunkPos) null).setReplacedBlock((Block) null)
																		.setIgnoreStructureBlock(false).setIgnoreEntities(false));
													}
												}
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
														if (!world.isRemote) {
															Template template = ((WorldServer) world).getStructureTemplateManager().getTemplate(
																	world.getMinecraftServer(), new ResourceLocation("newzabri", "paradox_finish"));
															if (template != null) {
																BlockPos spawnTo = new BlockPos((int) (x - 1), (int) y, (int) (z - 23));
																IBlockState iblockstate = world.getBlockState(spawnTo);
																world.notifyBlockUpdate(spawnTo, iblockstate, iblockstate, 3);
																template.addBlocksToWorldChunk(world, spawnTo,
																		new PlacementSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE)
																				.setChunk((ChunkPos) null).setReplacedBlock((Block) null)
																				.setIgnoreStructureBlock(false).setIgnoreEntities(false));
															}
														}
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
																if (!world.isRemote) {
																	Template template = ((WorldServer) world).getStructureTemplateManager()
																			.getTemplate(world.getMinecraftServer(),
																					new ResourceLocation("newzabri", "paradox_finish"));
																	if (template != null) {
																		BlockPos spawnTo = new BlockPos((int) (x - 1), (int) y, (int) (z - 15));
																		IBlockState iblockstate = world.getBlockState(spawnTo);
																		world.notifyBlockUpdate(spawnTo, iblockstate, iblockstate, 3);
																		template.addBlocksToWorldChunk(world, spawnTo,
																				new PlacementSettings().setRotation(Rotation.NONE)
																						.setMirror(Mirror.NONE).setChunk((ChunkPos) null)
																						.setReplacedBlock((Block) null).setIgnoreStructureBlock(false)
																						.setIgnoreEntities(false));
																	}
																}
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
																		if (!world.isRemote) {
																			Template template = ((WorldServer) world).getStructureTemplateManager()
																					.getTemplate(world.getMinecraftServer(),
																							new ResourceLocation("newzabri", "paradox_finish"));
																			if (template != null) {
																				BlockPos spawnTo = new BlockPos((int) (x - 1), (int) y,
																						(int) (z - 7));
																				IBlockState iblockstate = world.getBlockState(spawnTo);
																				world.notifyBlockUpdate(spawnTo, iblockstate, iblockstate, 3);
																				template.addBlocksToWorldChunk(world, spawnTo, new PlacementSettings()
																						.setRotation(Rotation.NONE).setMirror(Mirror.NONE)
																						.setChunk((ChunkPos) null).setReplacedBlock((Block) null)
																						.setIgnoreStructureBlock(false).setIgnoreEntities(false));
																			}
																		}
																		NewzabriModVariables.intheparadox = (boolean) (false);
																		MinecraftForge.EVENT_BUS.unregister(this);
																	}
																}.start(world, (int) 40);
																MinecraftForge.EVENT_BUS.unregister(this);
															}
														}.start(world, (int) 40);
														MinecraftForge.EVENT_BUS.unregister(this);
													}
												}.start(world, (int) 40);
												MinecraftForge.EVENT_BUS.unregister(this);
											}
										}.start(world, (int) 40);
										MinecraftForge.EVENT_BUS.unregister(this);
									}
								}.start(world, (int) 40);
							}
							MinecraftForge.EVENT_BUS.unregister(this);
						}
					}.start(world, (int) 80);
				} else {
					NewzabriModVariables.intheparadox = (boolean) (false);
				}
				MinecraftForge.EVENT_BUS.unregister(this);
			}
		}.start(world, (int) 20);
	}
}
