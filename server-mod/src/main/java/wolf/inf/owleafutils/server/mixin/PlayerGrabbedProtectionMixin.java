package wolf.inf.owleafutils.server.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import wolf.inf.owleafutils.common.entity.LeafGrabberEntity;

@Mixin(PlayerEntity.class)
public abstract class PlayerGrabbedProtectionMixin {

    @Unique
    private double grabbedStartX;

    @Unique
    private double grabbedStartZ;

    @Unique
    private boolean wasGrabbed = false;

    @Inject(method = "tick", at = @At("HEAD"))
    private void onTickStart(CallbackInfo ci) {
        PlayerEntity player = (PlayerEntity) (Object) this;

        if (isBeingGrabbed(player)) {
            if (!wasGrabbed) {
                grabbedStartX = player.getX();
                grabbedStartZ = player.getZ();
                wasGrabbed = true;
            }

            player.setPosition(grabbedStartX, player.getY(), grabbedStartZ);
            player.setVelocity(0, Math.min(player.getVelocity().y, 0), 0);
        } else {
            wasGrabbed = false;
        }
    }

    @Inject(method = "travel", at = @At("HEAD"), cancellable = true)
    private void blockTravelWhenGrabbed(Vec3d movementInput, CallbackInfo ci) {
        PlayerEntity player = (PlayerEntity) (Object) this;

        if (isBeingGrabbed(player)) {
            ci.cancel();

            if (!player.isOnGround()) {
                Vec3d velocity = player.getVelocity();
                double newY = velocity.y - 0.08;
                newY *= 0.98;
                newY = Math.min(newY, 0.0);
                player.setVelocity(0, newY, 0);
            }
        }
    }

    @Inject(method = "jump", at = @At("HEAD"), cancellable = true)
    private void preventJumpWhenGrabbed(CallbackInfo ci) {
        PlayerEntity player = (PlayerEntity) (Object) this;

        if (isBeingGrabbed(player)) {
            ci.cancel();
            if (player.getVelocity().y > 0) {
                player.setVelocity(player.getVelocity().x, -0.1, player.getVelocity().z);
            }
        }
    }

    @Inject(method = "damage", at = @At("HEAD"), cancellable = true)
    private void preventDamageWhenGrabbed(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        PlayerEntity player = (PlayerEntity) (Object) this;

        if (isBeingGrabbed(player)) {
            cir.setReturnValue(false);
        }
    }

    @Unique
    private boolean isBeingGrabbed(PlayerEntity player) {
        for (LeafGrabberEntity leafGrabber : player.getWorld().getEntitiesByClass(
                LeafGrabberEntity.class,
                player.getBoundingBox().expand(5.0),
                entity -> entity.isAlive() && entity.isGrabbing() && entity.getGrabbedEntity() == player)) {
            return true;
        }
        return false;
    }
}

@Mixin(LivingEntity.class)
abstract class PreventTargetingGrabbedPlayerMixin {

    @Inject(method = "canTarget(Lnet/minecraft/entity/LivingEntity;)Z", at = @At("HEAD"), cancellable = true)
    private void preventTargetingGrabbedPlayer(LivingEntity target, CallbackInfoReturnable<Boolean> cir) {
        if (!(target instanceof PlayerEntity player)) {
            return;
        }

        for (LeafGrabberEntity leafGrabber : player.getWorld().getEntitiesByClass(
                LeafGrabberEntity.class,
                player.getBoundingBox().expand(10.0),
                entity -> entity.isAlive() && entity.isGrabbing() && entity.getGrabbedEntity() == player)) {
            cir.setReturnValue(false);
            return;
        }
    }
}