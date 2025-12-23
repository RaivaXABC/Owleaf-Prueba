package wolf.inf.owleafutils.server;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import java.util.HashMap;
import java.util.Map;

public class GrabManager {
    private static final Map<PlayerEntity, Vec3d> grabbedPlayers = new HashMap<>();

    public static void setGrabbed(PlayerEntity player, double x, double z) {
        grabbedPlayers.put(player, new Vec3d(x, 0, z));
    }

    public static void removeGrabbed(PlayerEntity player) {
        grabbedPlayers.remove(player);
    }

    public static boolean isGrabbed(PlayerEntity player) {
        return grabbedPlayers.containsKey(player);
    }

    public static Vec3d getGrabPosition(PlayerEntity player) {
        return grabbedPlayers.get(player);
    }
}