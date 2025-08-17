package electroblob.wizardry.client.animation;

import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumHandSide;

public abstract class Animation {

	private final String name;

	public Animation(String name){
		this.name = name;
	}

	public String getName(){
		return name;
	}

	public abstract boolean shouldDisplay(EntityPlayer player, boolean firstPerson);

	public abstract void setRotationAngles(EntityPlayer player, ModelBiped model, float partialTicks, boolean firstPerson);

	public boolean autoRotateSecondLayer(EntityPlayer player, boolean firstPerson){
		return true;
	}

	public static ModelRenderer getArmForSide(ModelBiped model, EnumHandSide side){
		return side == EnumHandSide.LEFT ? model.bipedLeftArm : model.bipedRightArm;
	}

}
