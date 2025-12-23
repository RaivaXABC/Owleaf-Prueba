package wolf.inf.owleafutils.client.render;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;
import wolf.inf.owleafutils.client.model.LeafGrabberModel;
import wolf.inf.owleafutils.OwleafUtilsCommon;
import wolf.inf.owleafutils.common.entity.LeafGrabberEntity;

public class LeafGrabberRenderer extends MobEntityRenderer<LeafGrabberEntity, LeafGrabberModel> {
    private static final Identifier TEXTURE = OwleafUtilsCommon.id("textures/entity/leaf_grabber.png");

    public LeafGrabberRenderer(EntityRendererFactory.Context context) {
        super(context, new LeafGrabberModel(context.getPart(LeafGrabberModel.MODEL_LAYER)), 0.5F);
    }

    @Override
    public Identifier getTexture(LeafGrabberEntity entity) {
        return TEXTURE;
    }
}