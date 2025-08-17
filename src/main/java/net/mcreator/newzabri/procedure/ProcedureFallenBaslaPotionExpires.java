package net.mcreator.newzabri.procedure;

import net.minecraft.world.World;
import net.minecraft.entity.Entity;

import net.mcreator.newzabri.NewzabriModVariables;
import net.mcreator.newzabri.ElementsNewzabriMod;

import java.util.Map;

@ElementsNewzabriMod.ModElement.Tag
public class ProcedureFallenBaslaPotionExpires extends ElementsNewzabriMod.ModElement {
	public ProcedureFallenBaslaPotionExpires(ElementsNewzabriMod instance) {
		super(instance, 37);
	}

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			System.err.println("Failed to load dependency entity for procedure FallenBaslaPotionExpires!");
			return;
		}
		if (dependencies.get("world") == null) {
			System.err.println("Failed to load dependency world for procedure FallenBaslaPotionExpires!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		World world = (World) dependencies.get("world");
		NewzabriModVariables.MapVariables.get(world).fallenname = (String) ("" + ((entity.getDisplayName().getUnformattedText())));
		NewzabriModVariables.MapVariables.get(world).syncData(world);
	}
}
