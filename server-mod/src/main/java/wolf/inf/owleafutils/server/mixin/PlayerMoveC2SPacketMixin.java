package wolf.inf.owleafutils.server.mixin;

import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import wolf.inf.owleafutils.server.GrabManager;

@Mixin(ServerPlayNetworkHandler.class)
public abstract class PlayerMoveC2SPacketMixin {

    @Shadow
    public ServerPlayerEntity player;

    @Inject(method = "onPlayerMove", at = @At("HEAD"), cancellable = true)
    private void blockPlayerMove(PlayerMoveC2SPacket packet, CallbackInfo ci) {
        if (GrabManager.isGrabbed(player)) {
            ci.cancel();
            Vec3d grabPos = GrabManager.getGrabPosition(player);

            player.networkHandler.requestTeleport(
                    grabPos.x,
                    player.getY(),
                    grabPos.z,
                    player.getYaw(),
                    player.getPitch()
            );
        }
    }
}