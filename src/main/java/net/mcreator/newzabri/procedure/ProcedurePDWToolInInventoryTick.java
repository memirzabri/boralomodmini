package net.mcreator.newzabri.procedure;

import net.minecraft.item.ItemStack;

import net.mcreator.newzabri.ElementsNewzabriMod;

import java.util.Random;
import java.util.Map;

@ElementsNewzabriMod.ModElement.Tag
public class ProcedurePDWToolInInventoryTick extends ElementsNewzabriMod.ModElement {
	public ProcedurePDWToolInInventoryTick(ElementsNewzabriMod instance) {
		super(instance, 72);
	}

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("itemstack") == null) {
			System.err.println("Failed to load dependency itemstack for procedure PDWToolInInventoryTick!");
			return;
		}
		ItemStack itemstack = (ItemStack) dependencies.get("itemstack");
		if (((((itemstack)).getItemDamage()) == 0)) {
			{
				ItemStack _ist = (itemstack);
				if (_ist.attemptDamageItem((int) 1, new Random(), null)) {
					_ist.shrink(1);
					_ist.setItemDamage(0);
				}
			}
		}
	}
}
