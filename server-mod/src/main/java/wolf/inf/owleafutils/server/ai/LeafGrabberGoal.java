package wolf.inf.owleafutils.server.ai;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.player.PlayerEntity;
import wolf.inf.owleafutils.common.entity.LeafGrabberEntity;
import wolf.inf.owleafutils.server.GrabManager;
import wolf.inf.owleafutils.server.OwleafUtilsServer;

import java.util.EnumSet;

public class LeafGrabberGoal extends Goal {
    private final LeafGrabberEntity leafGrabber;
    private LivingEntity target;
    private int grabTicks = 0;
    private static final int MAX_GRAB_DURATION = 100;
    private double grabStartX = 0;
    private double grabStartZ = 0;

    public LeafGrabberGoal(LeafGrabberEntity leafGrabber) {
        this.leafGrabber = leafGrabber;
        this.setControls(EnumSet.of(Control.MOVE, Control.LOOK));
    }

    @Override
    public boolean canStart() {
        if (leafGrabber.getGrabCooldown() > 0 || leafGrabber.isGrabbing()) {
            return false;
        }

        this.target = leafGrabber.getTarget();
        if (target == null || !target.isAlive()) {
            return false;
        }

        double distance = leafGrabber.distanceTo(target);
        return distance <= OwleafUtilsServer.CONFIG.grabRange;
    }

    @Override
    public boolean shouldContinue() {
        if (!leafGrabber.isGrabbing() || target == null || !target.isAlive()) {
            return false;
        }

        double distance = leafGrabber.distanceTo(target);
        return distance <= OwleafUtilsServer.CONFIG.grabRange * 1.5 && grabTicks < MAX_GRAB_DURATION;
    }


    @Override
    public void start() {
        leafGrabber.setGrabbing(true);
        leafGrabber.setGrabbedEntity(target);
        grabTicks = 0;
        leafGrabber.getNavigation().stop();

        if (target instanceof PlayerEntity player) {
            GrabManager.setGrabbed(player, target.getX(), target.getZ());
        }
    }

    @Override
    public void tick() {
        if (!leafGrabber.isGrabbing() || target == null) {
            return;
        }

        grabTicks++;
        leafGrabber.getLookControl().lookAt(target, 30.0F, 30.0F);
        target.setPosition(grabStartX, target.getY(), grabStartZ);
        target.setVelocity(0, Math.min(target.getVelocity().y, 0), 0);
        target.velocityModified = true;
        if (OwleafUtilsServer.CONFIG.damagePerTick > 0 && grabTicks % 20 == 0) {
            target.damage(leafGrabber.getDamageSources().mobAttack(leafGrabber),
                    OwleafUtilsServer.CONFIG.damagePerTick);
        }
        leafGrabber.setVelocity(0, Math.min(leafGrabber.getVelocity().y, 0), 0);
        leafGrabber.velocityModified = true;
    }

    @Override
    public void stop() {
        leafGrabber.setGrabbing(false);
        if (target instanceof PlayerEntity player) {
            GrabManager.removeGrabbed(player);
        }
        leafGrabber.setGrabbedEntity(null);
        leafGrabber.setGrabCooldown(OwleafUtilsServer.CONFIG.grabCooldown);
        grabTicks = 0;
    }
}