package net.mcreator.newzabri.procedure;

import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.command.ICommandSender;
import net.minecraft.client.gui.GuiTextField;

import net.mcreator.newzabri.NewzabriModVariables;
import net.mcreator.newzabri.ElementsNewzabriMod;

import java.util.Map;
import java.util.HashMap;

@ElementsNewzabriMod.ModElement.Tag
public class ProcedureReinforcedDirtArmCallBotProcedure extends ElementsNewzabriMod.ModElement {
	public ProcedureReinforcedDirtArmCallBotProcedure(ElementsNewzabriMod instance) {
		super(instance, 3);
	}

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			System.err.println("Failed to load dependency entity for procedure ReinforcedDirtArmCallBotProcedure!");
			return;
		}
		if (dependencies.get("guistate") == null) {
			System.err.println("Failed to load dependency guistate for procedure ReinforcedDirtArmCallBotProcedure!");
			return;
		}
		if (dependencies.get("x") == null) {
			System.err.println("Failed to load dependency x for procedure ReinforcedDirtArmCallBotProcedure!");
			return;
		}
		if (dependencies.get("y") == null) {
			System.err.println("Failed to load dependency y for procedure ReinforcedDirtArmCallBotProcedure!");
			return;
		}
		if (dependencies.get("z") == null) {
			System.err.println("Failed to load dependency z for procedure ReinforcedDirtArmCallBotProcedure!");
			return;
		}
		if (dependencies.get("world") == null) {
			System.err.println("Failed to load dependency world for procedure ReinforcedDirtArmCallBotProcedure!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		HashMap guistate = (HashMap) dependencies.get("guistate");
		int x = (int) dependencies.get("x");
		int y = (int) dependencies.get("y");
		int z = (int) dependencies.get("z");
		World world = (World) dependencies.get("world");
		if ((9 == ((new Object() {
			public String getText() {
				GuiTextField textField = (GuiTextField) guistate.get("text:bobbybot");
				if (textField != null) {
					return textField.getText();
				}
				return "";
			}
		}.getText())).length())) {
			if ((0.5 > Math.random())) {
				NewzabriModVariables.bobbybotname = (String) (new Object() {
					public String getText() {
						GuiTextField textField = (GuiTextField) guistate.get("text:bobbybot");
						if (textField != null) {
							return textField.getText();
						}
						return "";
					}
				}.getText());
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
					}, (("summon newzabri:bobby_bot_steve ~ ~ ~ {Owner:\"") + "" + ((entity.getDisplayName().getUnformattedText())) + ""
							+ ("\",CustomName:\"") + "" + ((new Object() {
								public String getText() {
									GuiTextField textField = (GuiTextField) guistate.get("text:bobbybot");
									if (textField != null) {
										return textField.getText();
									}
									return "";
								}
							}.getText())) + "" + ("\"}")));
				}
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
					}, (("tellraw @a [\"\",{\"color\":\"yellow\",\"text\":\"") + "" + ((new Object() {
						public String getText() {
							GuiTextField textField = (GuiTextField) guistate.get("text:bobbybot");
							if (textField != null) {
								return textField.getText();
							}
							return "";
						}
					}.getText())) + "" + (" joined the game\"}]")));
				}
				if (entity instanceof EntityPlayer)
					((EntityPlayer) entity).addExperienceLevel(-((int) 2));
			} else {
				NewzabriModVariables.bobbybotname = (String) (new Object() {
					public String getText() {
						GuiTextField textField = (GuiTextField) guistate.get("text:bobbybot");
						if (textField != null) {
							return textField.getText();
						}
						return "";
					}
				}.getText());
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
					}, (("summon newzabri:bobby_bot_alex ~ ~ ~ {Owner:\"") + "" + ((entity.getDisplayName().getUnformattedText())) + ""
							+ ("\",CustomName:\"") + "" + ((new Object() {
								public String getText() {
									GuiTextField textField = (GuiTextField) guistate.get("text:bobbybot");
									if (textField != null) {
										return textField.getText();
									}
									return "";
								}
							}.getText())) + "" + ("\"}")));
				}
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
					}, (("tellraw @a [\"\",{\"color\":\"yellow\",\"text\":\"") + "" + ((new Object() {
						public String getText() {
							GuiTextField textField = (GuiTextField) guistate.get("text:bobbybot");
							if (textField != null) {
								return textField.getText();
							}
							return "";
						}
					}.getText())) + "" + (" joined the game\"}]")));
				}
				if (entity instanceof EntityPlayer)
					((EntityPlayer) entity).addExperienceLevel(-((int) 2));
			}
		}
	}
}
