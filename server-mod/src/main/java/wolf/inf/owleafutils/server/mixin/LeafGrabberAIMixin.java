package wolf.inf.owleafutils.server.mixin;

import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.mob.MobEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import wolf.inf.owleafutils.common.entity.LeafGrabberEntity;
import wolf.inf.owleafutils.server.ai.LeafGrabberGoal;

@Mixin(MobEntity.class)
public abstract class LeafGrabberAIMixin {

    @Shadow
    @Final
    protected GoalSelector goalSelector;

    @Shadow
    @Final
    protected GoalSelector targetSelector;

    @Inject(method = "initGoals", at = @At("TAIL"))
    private void injectLeafGrabberAdvancedAI(CallbackInfo ci) {
        MobEntity self = (MobEntity) (Object) this;

        if (!(self instanceof LeafGrabberEntity entity)) {
            return;
        }
        this.goalSelector.getGoals().clear();
        this.targetSelector.getGoals().clear();
        this.goalSelector.add(0, new LeafGrabberGoal(entity));
        this.goalSelector.add(1, new SwimGoal(entity));
        this.goalSelector.add(2, new MeleeAttackGoal(entity, 1.0, false));
        this.goalSelector.add(3, new WanderAroundFarGoal(entity, 0.8));
        this.goalSelector.add(4, new LookAtEntityGoal(entity,
                net.minecraft.entity.player.PlayerEntity.class, 8.0F));
        this.goalSelector.add(5, new LookAroundGoal(entity));
        this.targetSelector.add(1, new RevengeGoal(entity));
        this.targetSelector.add(2, new ActiveTargetGoal<>(entity,
                net.minecraft.entity.player.PlayerEntity.class, true));
    }
}