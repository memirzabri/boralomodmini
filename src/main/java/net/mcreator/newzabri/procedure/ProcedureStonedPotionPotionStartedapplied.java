package net.mcreator.newzabri.procedure;

import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;

import net.mcreator.newzabri.block.BlockStonePlayerBlock;
import net.mcreator.newzabri.NewzabriModVariables;
import net.mcreator.newzabri.ElementsNewzabriMod;

import java.util.Map;

@ElementsNewzabriMod.ModElement.Tag
public class ProcedureStonedPotionPotionStartedapplied extends ElementsNewzabriMod.ModElement {
	public ProcedureStonedPotionPotionStartedapplied(ElementsNewzabriMod instance) {
		super(instance, 57);
	}

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			System.err.println("Failed to load dependency entity for procedure StonedPotionPotionStartedapplied!");
			return;
		}
		if (dependencies.get("x") == null) {
			System.err.println("Failed to load dependency x for procedure StonedPotionPotionStartedapplied!");
			return;
		}
		if (dependencies.get("y") == null) {
			System.err.println("Failed to load dependency y for procedure StonedPotionPotionStartedapplied!");
			return;
		}
		if (dependencies.get("z") == null) {
			System.err.println("Failed to load dependency z for procedure StonedPotionPotionStartedapplied!");
			return;
		}
		if (dependencies.get("world") == null) {
			System.err.println("Failed to load dependency world for procedure StonedPotionPotionStartedapplied!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		int x = (int) dependencies.get("x");
		int y = (int) dependencies.get("y");
		int z = (int) dependencies.get("z");
		World world = (World) dependencies.get("world");
		NewzabriModVariables.MapVariables.get(world).gecicistone = (String) (String) entity.getUniqueID().toString();;
		NewzabriModVariables.MapVariables.get(world).syncData(world);
		NewzabriModVariables.MapVariables.get(world).stonedname = (String) (entity.getDisplayName().getUnformattedText());
		NewzabriModVariables.MapVariables.get(world).syncData(world);
		world.setBlockState(new BlockPos((int) x, (int) y, (int) z), BlockStonePlayerBlock.block.getDefaultState(), 3);
		NewzabriModVariables.MapVariables.get(world).stonepitch = (double) (entity.rotationPitch);
		NewzabriModVariables.MapVariables.get(world).syncData(world);
		NewzabriModVariables.MapVariables.get(world).stoneyaw = (double) (entity.rotationYaw);
		NewzabriModVariables.MapVariables.get(world).syncData(world);
	}
}
