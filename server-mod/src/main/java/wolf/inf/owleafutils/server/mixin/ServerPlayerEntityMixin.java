package wolf.inf.owleafutils.server.mixin;

import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import wolf.inf.owleafutils.server.GrabManager;

@Mixin(ServerPlayerEntity.class)
public abstract class ServerPlayerEntityMixin {

    @Inject(method = "tick", at = @At("HEAD"))
    private void onServerTick(CallbackInfo ci) {
        ServerPlayerEntity player = (ServerPlayerEntity) (Object) this;

        if (GrabManager.isGrabbed(player)) {
            Vec3d grabPos = GrabManager.getGrabPosition(player);

            // 1. TELEPORTAR al jugador a la posición de agarre cada tick
            player.teleport(
                    player.getServerWorld(),
                    grabPos.x,
                    player.getY(),
                    grabPos.z,
                    player.getYaw(),
                    player.getPitch()
            );

            // 2. Bloquear TODA velocidad
            player.setVelocity(Vec3d.ZERO);
            player.velocityModified = true;
        }
    }


}