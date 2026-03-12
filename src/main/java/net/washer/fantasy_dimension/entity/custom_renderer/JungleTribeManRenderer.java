package net.washer.fantasy_dimension.entity.custom_renderer;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.Identifier;
import net.washer.fantasy_dimension.FantasyDimension;
import net.washer.fantasy_dimension.entity.custom_entity.JungleTribeManEntity;
import net.washer.fantasy_dimension.entity.custom_entity.PumpkinManEntity;
import net.washer.fantasy_dimension.entity.custom_model.JungleTribeManModel;
import net.washer.fantasy_dimension.entity.custom_model.PumpkinManModel;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class JungleTribeManRenderer extends HumanoidMobRenderer<JungleTribeManEntity, HumanoidRenderState, JungleTribeManModel> {

    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(
            FantasyDimension.MOD_ID, "textures/entity/jungle_tribe_man.png");

    public JungleTribeManRenderer(EntityRendererProvider.Context context) {
        super(context, new JungleTribeManModel(context.bakeLayer(JungleTribeManModel.LAYER_LOCATION)), 0.5f);
        //this.addLayer(new ItemInHandLayer<>(this));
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
    protected boolean shouldShowName(JungleTribeManEntity entity, double p_365448_) {
        return entity.hasCustomName();
    }
}
