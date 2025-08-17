package net.mcreator.newzabri.procedure;

import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.command.ICommandSender;

import net.mcreator.newzabri.item.ItemStonedPlayerItem;
import net.mcreator.newzabri.NewzabriModVariables;
import net.mcreator.newzabri.ElementsNewzabriMod;

import java.util.Map;

@ElementsNewzabriMod.ModElement.Tag
public class ProcedureStonePlayerBlockBlockDestroyedByPlayer extends ElementsNewzabriMod.ModElement {
	public ProcedureStonePlayerBlockBlockDestroyedByPlayer(ElementsNewzabriMod instance) {
		super(instance, 66);
	}

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("x") == null) {
			System.err.println("Failed to load dependency x for procedure StonePlayerBlockBlockDestroyedByPlayer!");
			return;
		}
		if (dependencies.get("y") == null) {
			System.err.println("Failed to load dependency y for procedure StonePlayerBlockBlockDestroyedByPlayer!");
			return;
		}
		if (dependencies.get("z") == null) {
			System.err.println("Failed to load dependency z for procedure StonePlayerBlockBlockDestroyedByPlayer!");
			return;
		}
		if (dependencies.get("world") == null) {
			System.err.println("Failed to load dependency world for procedure StonePlayerBlockBlockDestroyedByPlayer!");
			return;
		}
		int x = (int) dependencies.get("x");
		int y = (int) dependencies.get("y");
		int z = (int) dependencies.get("z");
		World world = (World) dependencies.get("world");
		if (!world.isRemote) {
			EntityItem entityToSpawn = new EntityItem(world, x, y, z, new ItemStack(ItemStonedPlayerItem.block, (int) (1)));
			entityToSpawn.setPickupDelay(10);
			world.spawnEntity(entityToSpawn);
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
			}, (("gamemode spectator ") + "" + ((NewzabriModVariables.MapVariables.get(world).gecicistone))));
		}
		NewzabriModVariables.MapVariables.get(world).stonex = (double) x;
		NewzabriModVariables.MapVariables.get(world).syncData(world);
		NewzabriModVariables.MapVariables.get(world).stoney = (double) y;
		NewzabriModVariables.MapVariables.get(world).syncData(world);
		NewzabriModVariables.MapVariables.get(world).stonez = (double) z;
		NewzabriModVariables.MapVariables.get(world).syncData(world);
	}
}
