package electroblob.wizardry.client.animation;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.model.ModelRenderer;

//Memir Zabri Tarafýndan fikslenmiþtir.

public class ModelRendererExtended extends ModelRenderer {
  private ModelRenderer delegate;
  
  private float actualRotationX;
  
  private float actualRotationY;
  
  private float actualRotationZ;
  
  private float extraRotationX;
  
  private float extraRotationY;
  
  private float extraRotationZ;
  
  private ModelRendererExtended(ModelBase baseModel, ModelRenderer delegate) {
    super(baseModel, delegate.boxName);
    this.delegate = delegate;
    this.textureWidth = delegate.textureWidth;
    this.textureHeight = delegate.textureHeight;
    this.showModel = delegate.showModel;
    this.isHidden = delegate.isHidden;
    this.rotationPointX = delegate.rotationPointX;
    this.rotationPointY = delegate.rotationPointY;
    this.rotationPointZ = delegate.rotationPointZ;
    this.cubeList = delegate.cubeList;
    this.childModels = delegate.childModels;
    resetRotation();
  }
  
  public static boolean isWrapped(ModelBiped model) {
    boolean flag = true;
    if (model instanceof ModelPlayer) {
      flag = (flag && ((ModelPlayer)model).bipedBodyWear instanceof ModelRendererExtended);
      flag = (flag && ((ModelPlayer)model).bipedRightArmwear instanceof ModelRendererExtended);
      flag = (flag && ((ModelPlayer)model).bipedLeftArmwear instanceof ModelRendererExtended);
      flag = (flag && ((ModelPlayer)model).bipedRightLegwear instanceof ModelRendererExtended);
      flag = (flag && ((ModelPlayer)model).bipedLeftLegwear instanceof ModelRendererExtended);
    } 
    return (flag && model.bipedHead instanceof ModelRendererExtended && model.bipedBody instanceof ModelRendererExtended && model.bipedRightArm instanceof ModelRendererExtended && model.bipedLeftArm instanceof ModelRendererExtended && model.bipedRightLeg instanceof ModelRendererExtended && model.bipedLeftLeg instanceof ModelRendererExtended && model.bipedHeadwear instanceof ModelRendererExtended);
  }
  
  public void resetRotation() {
    this.actualRotationX = Float.NaN;
    this.actualRotationY = Float.NaN;
    this.actualRotationZ = Float.NaN;
    this.extraRotationX = 0.0F;
    this.extraRotationY = 0.0F;
    this.extraRotationZ = 0.0F;
  }
  
  public void setRotation(float x, float y, float z) {
    this.actualRotationX = x;
    this.actualRotationY = y;
    this.actualRotationZ = z;
  }
  
  public void addRotation(float x, float y, float z) {
    this.extraRotationX = x;
    this.extraRotationY = y;
    this.extraRotationZ = z;
  }
  
  public void setRotationTo(ModelRendererExtended box) {
    this.actualRotationX = box.actualRotationX;
    this.actualRotationY = box.actualRotationY;
    this.actualRotationZ = box.actualRotationZ;
    this.extraRotationX = box.extraRotationX;
    this.extraRotationY = box.extraRotationY;
    this.extraRotationZ = box.extraRotationZ;
  }
  
  public void render(float scale) {
    this.delegate.showModel = this.showModel;
    this.delegate.isHidden = this.isHidden;
    this.delegate.rotationPointX = this.rotationPointX;
    this.delegate.rotationPointY = this.rotationPointY;
    this.delegate.rotationPointZ = this.rotationPointZ;
    if (!Float.isNaN(this.actualRotationX) && !Float.isNaN(this.actualRotationY) && !Float.isNaN(this.actualRotationZ)) {
      this.delegate.rotateAngleX = this.actualRotationX;
      this.delegate.rotateAngleY = this.actualRotationY;
      this.delegate.rotateAngleZ = this.actualRotationZ;
    } else {
      this.delegate.rotateAngleX = this.rotateAngleX + this.extraRotationX;
      this.delegate.rotateAngleY = this.rotateAngleY + this.extraRotationY;
      this.delegate.rotateAngleZ = this.rotateAngleZ + this.extraRotationZ;
    } 
    this.delegate.render(scale);
  }
  
  public void addChild(ModelRenderer renderer) {
    this.delegate.addChild(renderer);
  }
  
  public void renderWithRotation(float scale) {
    this.delegate.renderWithRotation(scale);
  }
  
  public void postRender(float scale) {
    this.delegate.postRender(scale);
  }
}
