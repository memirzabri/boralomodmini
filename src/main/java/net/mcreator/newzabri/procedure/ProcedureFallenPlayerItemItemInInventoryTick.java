package net.mcreator.newzabri.procedure;

import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

import net.mcreator.newzabri.NewzabriModVariables;
import net.mcreator.newzabri.ElementsNewzabriMod;

import java.util.Map;

@ElementsNewzabriMod.ModElement.Tag
public class ProcedureFallenPlayerItemItemInInventoryTick extends ElementsNewzabriMod.ModElement {
	public ProcedureFallenPlayerItemItemInInventoryTick(ElementsNewzabriMod instance) {
		super(instance, 40);
	}

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("itemstack") == null) {
			System.err.println("Failed to load dependency itemstack for procedure FallenPlayerItemItemInInventoryTick!");
			return;
		}
		if (dependencies.get("world") == null) {
			System.err.println("Failed to load dependency world for procedure FallenPlayerItemItemInInventoryTick!");
			return;
		}
		ItemStack itemstack = (ItemStack) dependencies.get("itemstack");
		World world = (World) dependencies.get("world");
		if ((!(("").equals(((itemstack).hasTagCompound() ? (itemstack).getTagCompound().getString("fallenPlayerName") : ""))))) {
			((itemstack)).setStackDisplayName(((itemstack).hasTagCompound() ? (itemstack).getTagCompound().getString("fallenPlayerName") : ""));
		} else if ((!(("").equals((NewzabriModVariables.MapVariables.get(world).gecicifallen))))) {
			{
				ItemStack _stack = (itemstack);
				if (!_stack.hasTagCompound())
					_stack.setTagCompound(new NBTTagCompound());
				_stack.getTagCompound().setString("fallenPlayerName", (NewzabriModVariables.MapVariables.get(world).gecicifallen));
			}
		}
	}
}
