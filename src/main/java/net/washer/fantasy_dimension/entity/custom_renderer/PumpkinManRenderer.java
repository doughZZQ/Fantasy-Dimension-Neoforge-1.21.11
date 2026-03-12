package net.washer.fantasy_dimension.entity.custom_renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.Identifier;
import net.washer.fantasy_dimension.FantasyDimension;
import net.washer.fantasy_dimension.entity.custom_entity.PumpkinManEntity;
import net.washer.fantasy_dimension.entity.custom_layer.PumpkinManRenderLayer;
import net.washer.fantasy_dimension.entity.custom_model.PumpkinManModel;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class PumpkinManRenderer extends HumanoidMobRenderer<PumpkinManEntity, HumanoidRenderState, PumpkinManModel> {

    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(
            FantasyDimension.MOD_ID, "textures/entity/pumpkin_man.png");

    public PumpkinManRenderer(EntityRendererProvider.Context context) {
        super(context, new PumpkinManModel(context.bakeLayer(PumpkinManModel.LAYER_LOCATION)), 0.5f);
        this.layers.removeIf(layer -> layer instanceof ItemInHandLayer);
        this.addLayer(new PumpkinManRenderLayer(this));
    }

    @Override
    public Identifier getTextureLocation(HumanoidRenderState renderState) {
        return TEXTURE;
    }

    @Override
    public HumanoidRenderState createRenderState() {
        return new HumanoidRenderState();
    }

    @Override
    protected void scale(HumanoidRenderState renderState, PoseStack poseStack) {
        super.scale(renderState, poseStack);

        // 放大 1.5 倍
        poseStack.scale(1.5F, 1.5F, 1.5F);
        poseStack.mulPose(Axis.YP.rotationDegrees(180F));
    }

    @Override
    protected boolean shouldShowName(PumpkinManEntity entity, double p_365448_) {
        return entity.hasCustomName();
    }
}
