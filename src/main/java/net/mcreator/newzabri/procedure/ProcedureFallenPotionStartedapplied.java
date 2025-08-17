package net.mcreator.newzabri.procedure;

import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.command.ICommandSender;

import net.mcreator.newzabri.block.BlockFallenPlayerBlock;
import net.mcreator.newzabri.NewzabriModVariables;
import net.mcreator.newzabri.ElementsNewzabriMod;

import java.util.Map;

@ElementsNewzabriMod.ModElement.Tag
public class ProcedureFallenPotionStartedapplied extends ElementsNewzabriMod.ModElement {
	public ProcedureFallenPotionStartedapplied(ElementsNewzabriMod instance) {
		super(instance, 26);
	}

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			System.err.println("Failed to load dependency entity for procedure FallenPotionStartedapplied!");
			return;
		}
		if (dependencies.get("x") == null) {
			System.err.println("Failed to load dependency x for procedure FallenPotionStartedapplied!");
			return;
		}
		if (dependencies.get("y") == null) {
			System.err.println("Failed to load dependency y for procedure FallenPotionStartedapplied!");
			return;
		}
		if (dependencies.get("z") == null) {
			System.err.println("Failed to load dependency z for procedure FallenPotionStartedapplied!");
			return;
		}
		if (dependencies.get("world") == null) {
			System.err.println("Failed to load dependency world for procedure FallenPotionStartedapplied!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		int x = (int) dependencies.get("x");
		int y = (int) dependencies.get("y");
		int z = (int) dependencies.get("z");
		World world = (World) dependencies.get("world");
		NewzabriModVariables.MapVariables.get(world).gecicifallen = (String) (entity.getDisplayName().getUnformattedText());
		NewzabriModVariables.MapVariables.get(world).syncData(world);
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
			}, "mpm url @p https://t.novaskin.me/e40e9a172d403d2bacfbadc046d8b4ff9b34e4b07f390a3a746fc0b4a18f59b5");
		}
		if (entity instanceof EntityLivingBase)
			((EntityLivingBase) entity).addPotionEffect(new PotionEffect(MobEffects.SLOWNESS, (int) 999999, (int) 255, (false), (false)));
		NewzabriModVariables.fallenyaw = (double) (entity.rotationYaw);
		NewzabriModVariables.fallenpitch = (double) (entity.rotationPitch);
		world.setBlockState(new BlockPos((int) x, (int) y, (int) z), BlockFallenPlayerBlock.block.getDefaultState(), 3);
	}
}
