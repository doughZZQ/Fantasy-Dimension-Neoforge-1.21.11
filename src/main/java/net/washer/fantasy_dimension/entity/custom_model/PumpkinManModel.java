package net.washer.fantasy_dimension.entity.custom_model;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.washer.fantasy_dimension.FantasyDimension;

public class PumpkinManModel extends HumanoidModel<HumanoidRenderState> {

    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(FantasyDimension.MOD_ID, "pumpkin_man"), "main");

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart left_leg;
    private final ModelPart left_leg_down;
    private final ModelPart right_leg;
    private final ModelPart right_leg_down;
    private final ModelPart left_arm;
    private final ModelPart left_arm_down;
    private final ModelPart right_arm;
    private final ModelPart right_arm_down;

    public PumpkinManModel(ModelPart root) {
        super(root.getChild("root"));
        this.root = root.getChild("root");
        this.head = this.root.getChild("head");
        this.body = this.root.getChild("body");
        this.left_leg = this.root.getChild("left_leg");
        this.left_leg_down = this.left_leg.getChild("left_leg_down");
        this.right_leg = this.root.getChild("right_leg");
        this.right_leg_down = this.right_leg.getChild("right_leg_down");
        this.left_arm = this.root.getChild("left_arm");
        this.left_arm_down = this.left_arm.getChild("left_arm_down");
        this.right_arm = this.root.getChild("right_arm");
        this.right_arm_down = this.right_arm.getChild("right_arm_down");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -3.0F, -4.0F, 7.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 7).addBox(-3.5F, -3.0F, 3.0F, 7.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 31).addBox(0.0F, -5.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(32, 0).addBox(-1.0F, -6.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -19.0F, 0.0F));

        PartDefinition hat = head.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);

        PartDefinition cube_r1 = head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(16, 14).addBox(-5.0F, -6.0F, -1.5F, 6.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, 3.0F, 2.0F, 0.0F, -1.5708F, 0.0F));

        PartDefinition cube_r2 = head.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(16, 7).addBox(-5.0F, -6.0F, -1.5F, 6.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 3.0F, 2.0F, 0.0F, -1.5708F, 0.0F));

        PartDefinition cube_r3 = head.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(16, 0).addBox(-5.5F, -6.0F, -1.0F, 7.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -3.0F, -3.0F, -1.5708F, 0.0F, 0.0F));

        PartDefinition cube_r4 = head.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 14).addBox(-5.5F, -6.0F, -1.0F, 7.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 4.0F, -3.0F, -1.5708F, 0.0F, 0.0F));

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 21).addBox(-2.0F, -2.5F, -1.0F, 4.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -12.5F, 0.0F));

        PartDefinition left_leg_up = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(12, 28).addBox(-0.5F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.5F, -9.0F, 0.0F));

        PartDefinition left_leg_down = left_leg_up.addOrReplaceChild("left_leg_down", CubeListBuilder.create().texOffs(28, 21).addBox(-0.5F, -0.5F, -1.75F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(36, 14).addBox(-0.5F, 4.5F, 0.25F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 3.5F, 0.75F));

        PartDefinition right_leg_up = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 29).addBox(-1.5F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(1.5F, -9.0F, 0.0F));

        PartDefinition right_leg_down = right_leg_up.addOrReplaceChild("right_leg_down", CubeListBuilder.create().texOffs(20, 28).addBox(-1.5F, -0.5F, -1.75F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(30, 14).addBox(-1.5F, 4.5F, 0.25F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 3.5F, 0.75F));

        PartDefinition left_arm_up = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(12, 21).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, -14.0F, 0.0F));

        PartDefinition left_arm_down = left_arm_up.addOrReplaceChild("left_arm_down", CubeListBuilder.create().texOffs(26, 29).addBox(-0.5F, -0.5F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(30, 16).addBox(-0.5F, 2.5F, 1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.5F, 3.5F, 0.0F));

        PartDefinition right_arm_up = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(20, 21).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, -14.0F, 0.0F));

        PartDefinition right_arm_down = right_arm_up.addOrReplaceChild("right_arm_down", CubeListBuilder.create().texOffs(30, 7).addBox(-1.5F, -0.5F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(30, 18).addBox(-1.5F, 2.5F, 1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 3.5F, 0.0F));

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

        this.head.yRot = -yRot * (float) (Math.PI / 180.0);
        this.head.xRot = -xRot * (float) (Math.PI / 180.0);
    }
}