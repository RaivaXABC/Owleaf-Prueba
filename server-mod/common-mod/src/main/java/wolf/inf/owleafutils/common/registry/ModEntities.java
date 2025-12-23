package wolf.inf.owleafutils.common.registry;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import wolf.inf.owleafutils.OwleafUtilsCommon;
import wolf.inf.owleafutils.common.entity.LeafGrabberEntity;

public class ModEntities {
    // Registro de la entidad
    public static final EntityType<LeafGrabberEntity> LEAF_GRABBER = Registry.register(
            Registries.ENTITY_TYPE,
            OwleafUtilsCommon.id("leaf_grabber"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, LeafGrabberEntity::new)
                    .dimensions(EntityDimensions.fixed(0.9f, 2.9f))
                    .fireImmune()
                    .trackRangeChunks(8)
                    .build()
    );

    public static void registerEntities() {
        OwleafUtilsCommon.LOGGER.info("Registering entities...");
    }

    public static void registerAttributes() {
        FabricDefaultAttributeRegistry.register(LEAF_GRABBER, LeafGrabberEntity.createLeafGrabberAttributes());
    }
}