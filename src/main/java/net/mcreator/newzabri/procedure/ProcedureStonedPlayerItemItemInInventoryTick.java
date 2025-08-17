package net.mcreator.newzabri.procedure;

import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

import net.mcreator.newzabri.NewzabriModVariables;
import net.mcreator.newzabri.ElementsNewzabriMod;

import java.util.Map;

@ElementsNewzabriMod.ModElement.Tag
public class ProcedureStonedPlayerItemItemInInventoryTick extends ElementsNewzabriMod.ModElement {
	public ProcedureStonedPlayerItemItemInInventoryTick(ElementsNewzabriMod instance) {
		super(instance, 68);
	}

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("itemstack") == null) {
			System.err.println("Failed to load dependency itemstack for procedure StonedPlayerItemItemInInventoryTick!");
			return;
		}
		if (dependencies.get("world") == null) {
			System.err.println("Failed to load dependency world for procedure StonedPlayerItemItemInInventoryTick!");
			return;
		}
		ItemStack itemstack = (ItemStack) dependencies.get("itemstack");
		World world = (World) dependencies.get("world");
		if (((((itemstack).hasTagCompound() ? (itemstack).getTagCompound().getString("stoneName") : "")).equals(""))) {
			if ((!(((NewzabriModVariables.MapVariables.get(world).stonedname)).equals("")))) {
				{
					ItemStack _stack = (itemstack);
					if (!_stack.hasTagCompound())
						_stack.setTagCompound(new NBTTagCompound());
					_stack.getTagCompound().setString("stonedName", (NewzabriModVariables.MapVariables.get(world).stonedname));
				}
				((itemstack)).setStackDisplayName((NewzabriModVariables.MapVariables.get(world).stonedname));
			}
		}
		if (((((itemstack).hasTagCompound() ? (itemstack).getTagCompound().getString("stoneUUID") : "")).equals(""))) {
			if ((!(((NewzabriModVariables.WorldVariables.get(world).stoneuuid)).equals("")))) {
				{
					ItemStack _stack = (itemstack);
					if (!_stack.hasTagCompound())
						_stack.setTagCompound(new NBTTagCompound());
					_stack.getTagCompound().setString("stonedUUID", (NewzabriModVariables.MapVariables.get(world).gecicistone));
				}
				((itemstack)).setStackDisplayName((NewzabriModVariables.MapVariables.get(world).stonedname));
			}
		}
	}
}
