package wolf.inf.owleafutils.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.model.EntityModelLayer; // AÑADIR ESTA IMPORTACIÓN
import wolf.inf.owleafutils.client.model.LeafGrabberModel;
import wolf.inf.owleafutils.client.render.LeafGrabberRenderer;
import wolf.inf.owleafutils.OwleafUtilsCommon;
import wolf.inf.owleafutils.common.registry.ModEntities;

public class OwleafUtilsClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        OwleafUtilsCommon.LOGGER.info("Initializing Owleaf Utils Client");

        // Registrar renderizador de la entidad
        EntityRendererRegistry.register(ModEntities.LEAF_GRABBER, LeafGrabberRenderer::new);

        // Registrar capa del modelo
        EntityModelLayerRegistry.registerModelLayer(LeafGrabberModel.MODEL_LAYER,
                LeafGrabberModel::getTexturedModelData);

        OwleafUtilsCommon.LOGGER.info("Owleaf Utils Client initialized successfully!");
    }
}