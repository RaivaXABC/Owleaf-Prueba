package wolf.inf.owleafutils.common;

public interface LeafGrabberAccessor {
    double getGrabStartX();
    double getGrabStartZ();
    boolean isGrabbing();
    net.minecraft.entity.LivingEntity getGrabbedEntity();
}