package net.washer.fantasy_dimension.entity.custom_layer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.washer.fantasy_dimension.entity.custom_model.PumpkinManModel;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class PumpkinManRenderLayer extends ItemInHandLayer<HumanoidRenderState, PumpkinManModel> {

    public PumpkinManRenderLayer(RenderLayerParent<HumanoidRenderState, PumpkinManModel> parent) {
        super(parent);
    }

    @Override
    protected void submitArmWithItem(HumanoidRenderState renderState, ItemStackRenderState itemStackRenderState, ItemStack item, HumanoidArm arm, PoseStack poseStack, SubmitNodeCollector nodeCollector, int packedLight) {

        poseStack.pushPose();

        // 抵消 Renderer 的变换
        poseStack.scale(1F / 1.5F, 1F / 1.5F, 1F / 1.5F);
        poseStack.mulPose(Axis.YP.rotationDegrees(-180));
        if (arm == HumanoidArm.RIGHT) {
            poseStack.translate(new Vec3(0.15, 0.42, 0));
        }
        else {
            poseStack.translate(new Vec3(-0.15, 0.42, 0));
        }

        super.submitArmWithItem(renderState, itemStackRenderState, item, arm, poseStack, nodeCollector, packedLight);

        poseStack.popPose();
    }
}
