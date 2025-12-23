package wolf.inf.owleafutils.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import wolf.inf.owleafutils.client.model.LeafGrabberModel;
import wolf.inf.owleafutils.client.render.LeafGrabberRenderer;
import wolf.inf.owleafutils.OwleafUtilsCommon;
import wolf.inf.owleafutils.common.registry.ModEntities;

public class OwleafUtilsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        OwleafUtilsCommon.LOGGER.info("Initializing Owleaf Utils Client");

        EntityModelLayerRegistry.registerModelLayer(LeafGrabberModel.MODEL_LAYER, LeafGrabberModel::getTexturedModelData);
        EntityRendererRegistry.register(ModEntities.LEAF_GRABBER, LeafGrabberRenderer::new);

        OwleafUtilsCommon.LOGGER.info("Owleaf Utils Client initialized successfully!");
    }
}