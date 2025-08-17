// by MemirZabri A.�? LTD. tarafından tüm hakları alınmıştır.

public static class ModelPlayerCoffin extends ModelBase {
	private final ModelRenderer Head;
	private final ModelRenderer HatLayer_r1;
	private final ModelRenderer Body;
	private final ModelRenderer BodyLayer_r1;
	private final ModelRenderer RightArm;
	private final ModelRenderer RightArmLayer_r1;
	private final ModelRenderer LeftArm;
	private final ModelRenderer LeftArmLayer_r1;
	private final ModelRenderer RightLeg;
	private final ModelRenderer RightLegLayer_r1;
	private final ModelRenderer LeftLeg;
	private final ModelRenderer LeftLegLayer_r1;

	public ModelPlayerCoffin() {
		textureWidth = 64;
		textureHeight = 64;

		Head = new ModelRenderer(this);
		Head.setRotationPoint(0.0F, 22.0F, 16.0F);
		setRotationAngle(Head, 0.0F, -0.4363F, 0.0F);

		HatLayer_r1 = new ModelRenderer(this);
		HatLayer_r1.setRotationPoint(0.0F, 0.0F, -24.0F);
		Head.addChild(HatLayer_r1);
		setRotationAngle(HatLayer_r1, -1.5708F, 0.0F, 0.0F);
		HatLayer_r1.cubeList.add(new ModelBox(HatLayer_r1, 32, 0, -4.0F, -32.0F, -4.0F, 8, 8, 8, 0.5F, false));
		HatLayer_r1.cubeList.add(new ModelBox(HatLayer_r1, 0, 0, -4.0F, -32.0F, -4.0F, 8, 8, 8, 0.0F, false));

		Body = new ModelRenderer(this);
		Body.setRotationPoint(0.0F, 0.0F, 0.0F);

		BodyLayer_r1 = new ModelRenderer(this);
		BodyLayer_r1.setRotationPoint(0.0F, 22.0F, -8.0F);
		Body.addChild(BodyLayer_r1);
		setRotationAngle(BodyLayer_r1, -1.5708F, 0.0F, 0.0F);
		BodyLayer_r1.cubeList.add(new ModelBox(BodyLayer_r1, 16, 32, -4.0F, -24.0F, -2.0F, 8, 12, 4, 0.25F, false));
		BodyLayer_r1.cubeList.add(new ModelBox(BodyLayer_r1, 16, 16, -4.0F, -24.0F, -2.0F, 8, 12, 4, 0.0F, false));

		RightArm = new ModelRenderer(this);
		RightArm.setRotationPoint(-5.0F, 2.0F, 0.0F);

		RightArmLayer_r1 = new ModelRenderer(this);
		RightArmLayer_r1.setRotationPoint(5.0F, 20.0F, -8.0F);
		RightArm.addChild(RightArmLayer_r1);
		setRotationAngle(RightArmLayer_r1, -1.5708F, 0.0F, 0.0F);
		RightArmLayer_r1.cubeList
				.add(new ModelBox(RightArmLayer_r1, 40, 32, -8.0F, -24.0F, -2.0F, 4, 12, 4, 0.25F, false));
		RightArmLayer_r1.cubeList
				.add(new ModelBox(RightArmLayer_r1, 40, 16, -8.0F, -24.0F, -2.0F, 4, 12, 4, 0.0F, false));

		LeftArm = new ModelRenderer(this);
		LeftArm.setRotationPoint(5.0F, 2.0F, 0.0F);

		LeftArmLayer_r1 = new ModelRenderer(this);
		LeftArmLayer_r1.setRotationPoint(-5.0F, 20.0F, -8.0F);
		LeftArm.addChild(LeftArmLayer_r1);
		setRotationAngle(LeftArmLayer_r1, -1.5708F, 0.0F, 0.0F);
		LeftArmLayer_r1.cubeList
				.add(new ModelBox(LeftArmLayer_r1, 48, 48, 4.0F, -24.0F, -2.0F, 4, 12, 4, 0.25F, false));
		LeftArmLayer_r1.cubeList.add(new ModelBox(LeftArmLayer_r1, 32, 48, 4.0F, -24.0F, -2.0F, 4, 12, 4, 0.0F, false));

		RightLeg = new ModelRenderer(this);
		RightLeg.setRotationPoint(-1.9F, 12.0F, 0.0F);

		RightLegLayer_r1 = new ModelRenderer(this);
		RightLegLayer_r1.setRotationPoint(1.9F, 10.0F, -8.0F);
		RightLeg.addChild(RightLegLayer_r1);
		setRotationAngle(RightLegLayer_r1, -1.5708F, 0.0F, 0.0F);
		RightLegLayer_r1.cubeList
				.add(new ModelBox(RightLegLayer_r1, 0, 32, -3.9F, -12.0F, -2.0F, 4, 12, 4, 0.25F, false));
		RightLegLayer_r1.cubeList
				.add(new ModelBox(RightLegLayer_r1, 0, 16, -3.9F, -12.0F, -2.0F, 4, 12, 4, 0.0F, false));

		LeftLeg = new ModelRenderer(this);
		LeftLeg.setRotationPoint(2.9F, 12.0F, 0.0F);
		setRotationAngle(LeftLeg, 0.0F, -0.4363F, 0.0F);

		LeftLegLayer_r1 = new ModelRenderer(this);
		LeftLegLayer_r1.setRotationPoint(-1.9F, 10.0F, -8.0F);
		LeftLeg.addChild(LeftLegLayer_r1);
		setRotationAngle(LeftLegLayer_r1, -1.5708F, 0.0F, 0.0F);
		LeftLegLayer_r1.cubeList
				.add(new ModelBox(LeftLegLayer_r1, 0, 48, -0.1F, -12.0F, -2.0F, 4, 12, 4, 0.25F, false));
		LeftLegLayer_r1.cubeList
				.add(new ModelBox(LeftLegLayer_r1, 16, 48, -0.1F, -12.0F, -2.0F, 4, 12, 4, 0.0F, false));
	}

	@Override
	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
		Head.render(f5);
		Body.render(f5);
		RightArm.render(f5);
		LeftArm.render(f5);
		RightLeg.render(f5);
		LeftLeg.render(f5);
	}

	public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
		modelRenderer.rotateAngleX = x;
		modelRenderer.rotateAngleY = y;
		modelRenderer.rotateAngleZ = z;
	}

	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity e) {
		super.setRotationAngles(f, f1, f2, f3, f4, f5, e);
		this.RightArm.rotateAngleX = MathHelper.cos(f * 0.6662F + (float) Math.PI) * f1;
		this.LeftLeg.rotateAngleX = MathHelper.cos(f * 1.0F) * -1.0F * f1;
		this.Head.rotateAngleY = f3 / (180F / (float) Math.PI);
		this.Head.rotateAngleX = f4 / (180F / (float) Math.PI);
		this.LeftArm.rotateAngleX = MathHelper.cos(f * 0.6662F + (float) Math.PI) * f1;
		this.RightLeg.rotateAngleX = MathHelper.cos(f * 1.0F) * 1.0F * f1;
	}
}