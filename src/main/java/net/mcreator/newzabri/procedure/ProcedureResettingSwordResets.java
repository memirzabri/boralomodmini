package net.mcreator.newzabri.procedure;

import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;

import net.mcreator.newzabri.ElementsNewzabriMod;

import java.util.Map;

@ElementsNewzabriMod.ModElement.Tag
public class ProcedureResettingSwordResets extends ElementsNewzabriMod.ModElement {
	public ProcedureResettingSwordResets(ElementsNewzabriMod instance) {
		super(instance, 15);
	}

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("x") == null) {
			System.err.println("Failed to load dependency x for procedure ResettingSwordResets!");
			return;
		}
		if (dependencies.get("y") == null) {
			System.err.println("Failed to load dependency y for procedure ResettingSwordResets!");
			return;
		}
		if (dependencies.get("z") == null) {
			System.err.println("Failed to load dependency z for procedure ResettingSwordResets!");
			return;
		}
		if (dependencies.get("world") == null) {
			System.err.println("Failed to load dependency world for procedure ResettingSwordResets!");
			return;
		}
		int x = (int) dependencies.get("x");
		int y = (int) dependencies.get("y");
		int z = (int) dependencies.get("z");
		World world = (World) dependencies.get("world");
		if ((true)) {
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
				}, (("fill ") + "" + ((x + 1)) + "" + (" ") + "" + ((y + (-2))) + "" + (" ") + "" + ((z + 1)) + "" + (" ") + "" + ((x + (-1))) + ""
						+ (" ") + "" + ((y + 1)) + "" + (" ") + "" + ((z + (-1))) + "" + (" dirt 0 replace minecraft:stone")));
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
				}, (("fill ") + "" + ((x + 2)) + "" + (" ") + "" + ((y + (-1))) + "" + (" ") + "" + ((z + 1)) + "" + (" ") + "" + ((x + (-2))) + ""
						+ (" ") + "" + ((y + 1)) + "" + (" ") + "" + ((z + (-1))) + "" + (" dirt 0 replace minecraft:stone")));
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
				}, (("fill ") + "" + ((x + 1)) + "" + (" ") + "" + ((y + (-1))) + "" + (" ") + "" + ((z + 2)) + "" + (" ") + "" + ((x + (-1))) + ""
						+ (" ") + "" + ((y + 1)) + "" + (" ") + "" + ((z + (-2))) + "" + (" dirt 0 replace minecraft:stone")));
			}
		}
		if ((true)) {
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
				}, (("fill ") + "" + ((x + 1)) + "" + (" ") + "" + ((y + (-2))) + "" + (" ") + "" + ((z + 1)) + "" + (" ") + "" + ((x + (-1))) + ""
						+ (" ") + "" + ((y + 1)) + "" + (" ") + "" + ((z + (-1))) + "" + (" grass 0 replace minecraft:dirt")));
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
				}, (("fill ") + "" + ((x + 2)) + "" + (" ") + "" + ((y + (-1))) + "" + (" ") + "" + ((z + 1)) + "" + (" ") + "" + ((x + (-2))) + ""
						+ (" ") + "" + ((y + 1)) + "" + (" ") + "" + ((z + (-1))) + "" + (" grass 0 replace minecraft:dirt")));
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
				}, (("fill ") + "" + ((x + 1)) + "" + (" ") + "" + ((y + (-1))) + "" + (" ") + "" + ((z + 2)) + "" + (" ") + "" + ((x + (-1))) + ""
						+ (" ") + "" + ((y + 1)) + "" + (" ") + "" + ((z + (-2))) + "" + (" grass 0 replace minecraft:dirt")));
			}
		}
	}
}
