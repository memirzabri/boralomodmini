package net.mcreator.newzabri.procedure;

import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

import net.mcreator.newzabri.NewzabriModVariables;
import net.mcreator.newzabri.ElementsNewzabriMod;

import java.util.Map;

@ElementsNewzabriMod.ModElement.Tag
public class ProcedureStonedEntityItemLivingEntityIsHitWithItem extends ElementsNewzabriMod.ModElement {
	public ProcedureStonedEntityItemLivingEntityIsHitWithItem(ElementsNewzabriMod instance) {
		super(instance, 62);
	}

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("itemstack") == null) {
			System.err.println("Failed to load dependency itemstack for procedure StonedEntityItemLivingEntityIsHitWithItem!");
			return;
		}
		if (dependencies.get("world") == null) {
			System.err.println("Failed to load dependency world for procedure StonedEntityItemLivingEntityIsHitWithItem!");
			return;
		}
		ItemStack itemstack = (ItemStack) dependencies.get("itemstack");
		World world = (World) dependencies.get("world");
		if ((!(((NewzabriModVariables.WorldVariables.get(world).stoneuuid)).equals("")))) {
			if (((((itemstack).hasTagCompound() ? (itemstack).getTagCompound().getString("uuid") : "")).equals(""))) {
				{
					ItemStack _stack = (itemstack);
					if (!_stack.hasTagCompound())
						_stack.setTagCompound(new NBTTagCompound());
					_stack.getTagCompound().setString("uuid", (NewzabriModVariables.WorldVariables.get(world).stoneuuid));
				}
				((itemstack)).setStackDisplayName(((itemstack).hasTagCompound() ? (itemstack).getTagCompound().getString("uuid") : ""));
				NewzabriModVariables.WorldVariables.get(world).stoneuuid = (String) "";
				NewzabriModVariables.WorldVariables.get(world).syncData(world);
			}
		}
	}
}
