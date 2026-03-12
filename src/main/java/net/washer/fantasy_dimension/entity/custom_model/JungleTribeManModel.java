package net.washer.fantasy_dimension.entity.custom_model;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class JungleTribeManModel extends HumanoidModel<HumanoidRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath("fantasy_dimension", "jungle_tribe_man"), "main");
	private final ModelPart root;
	private final ModelPart head;
	private final ModelPart mask;
	private final ModelPart hair;
	private final ModelPart hair2;
	private final ModelPart hair3;
	private final ModelPart body;
	private final ModelPart left_leg;
	private final ModelPart right_leg;
	private final ModelPart left_arm;
	private final ModelPart right_arm;

	public JungleTribeManModel(ModelPart root) {
        super(root.getChild("root"));
        this.root = root.getChild("root");
		this.head = this.root.getChild("head");
		this.mask = this.head.getChild("mask");
		this.hair = this.head.getChild("hair");
		this.hair2 = this.head.getChild("hair2");
		this.hair3 = this.head.getChild("hair3");
		this.body = this.root.getChild("body");
		this.left_leg = this.root.getChild("left_leg");
		this.right_leg = this.root.getChild("right_leg");
		this.left_arm = this.root.getChild("left_arm");
		this.right_arm = this.root.getChild("right_arm");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -15.0F, 0.0F));

        PartDefinition hat = head.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);

		PartDefinition mask = head.addOrReplaceChild("mask", CubeListBuilder.create().texOffs(24, 15).addBox(-4.0F, -22.0F, -5.0F, 8.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(28, 39).addBox(-3.0F, -14.0F, -5.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 41).addBox(4.0F, -22.0F, -5.0F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(4, 41).addBox(-5.0F, -22.0F, -5.0F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 29).addBox(2.0F, -23.0F, -5.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 31).addBox(-4.0F, -23.0F, -5.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 14.0F, 0.0F));

		PartDefinition hair = head.addOrReplaceChild("hair", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -7.1977F, -0.8687F, 1.5708F, -0.4363F, -1.5708F));

		PartDefinition cube_r1 = hair.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(38, 27).addBox(-1.0F, -0.5F, -1.0F, 6.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4922F, 4.8761F, 0.0F, 0.0F, 0.0F, 2.4435F));

		PartDefinition cube_r2 = hair.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(32, 11).addBox(-2.0F, -1.1118F, -1.0F, 7.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4952F, -0.3905F, 0.0F, 0.0F, 0.0F, 1.2217F));

		PartDefinition hair2 = head.addOrReplaceChild("hair2", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0F, -7.0626F, -2.2526F, 1.8319F, -0.415F, -1.6842F));

		PartDefinition cube_r3 = hair2.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(38, 30).addBox(-1.0F, -0.5F, -1.0F, 6.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1994F, 6.0732F, 0.0F, 0.0F, 0.0F, 2.4871F));

		PartDefinition cube_r4 = hair2.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(28, 36).addBox(-2.0F, -1.1118F, -1.0F, 7.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2121F, 0.8066F, 0.0F, 0.0F, 0.0F, 1.2217F));

		PartDefinition hair3 = head.addOrReplaceChild("hair3", CubeListBuilder.create(), PartPose.offsetAndRotation(2.0F, -7.0626F, -2.2526F, 1.3097F, -0.415F, -1.4574F));

		PartDefinition cube_r5 = hair3.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(38, 33).addBox(-1.0F, -0.5F, -1.0F, 6.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1994F, 6.0732F, 0.0F, 0.0F, 0.0F, 2.4871F));

		PartDefinition cube_r6 = hair3.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(38, 24).addBox(-2.0F, -1.1118F, -1.0F, 7.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2121F, 0.8066F, 0.0F, 0.0F, 0.0F, 1.2217F));

		PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 15).addBox(-3.0F, -14.0F, -3.0F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 0.0F));

		PartDefinition left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(32, 0).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(1.5F, -7.0F, 0.0F));

		PartDefinition right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(14, 36).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.5F, -7.0F, 0.0F));

		PartDefinition left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(24, 24).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(4.5F, -15.0F, 0.0F));

		PartDefinition right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 29).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.5F, -15.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

    @Override
    public void setupAnim(HumanoidRenderState renderState) {
        super.setupAnim(renderState);
        applyHeadRotation(renderState.yRot, renderState.xRot);
    }

    private void applyHeadRotation(float yRot, float xRot) {
        yRot = Mth.clamp(yRot, -30.0F, 30.0F);
        xRot = Mth.clamp(xRot, -25.0F, 45.0F);

        this.head.yRot = yRot * (float) (Math.PI / 180.0);
        this.head.xRot = xRot * (float) (Math.PI / 180.0);
    }
}