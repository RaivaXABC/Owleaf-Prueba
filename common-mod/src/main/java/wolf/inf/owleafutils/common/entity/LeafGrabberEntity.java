package wolf.inf.owleafutils.common.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import wolf.inf.owleafutils.common.LeafGrabberAccessor;

public class LeafGrabberEntity extends HostileEntity implements LeafGrabberAccessor {
    private static final String NBT_IS_GRABBING = "IsGrabbing";
    private static final String NBT_GRAB_COOLDOWN = "GrabCooldown";
    private static final String NBT_GRAB_START_X = "GrabStartX";
    private static final String NBT_GRAB_START_Z = "GrabStartZ";

    private boolean isGrabbing = false;
    @Nullable
    private LivingEntity grabbedEntity = null;
    private int grabCooldown = 0;

    private double grabStartX = 0;
    private double grabStartZ = 0;

    public LeafGrabberEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
        this.experiencePoints = 15;
    }

    public static DefaultAttributeContainer.Builder createLeafGrabberAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 50.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 4.0)
                .add(EntityAttributes.GENERIC_ARMOR, 4.0)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 32.0);
    }

    @Override
    protected void initGoals() {
        super.initGoals();

        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.0, false));
        this.goalSelector.add(2, new WanderAroundFarGoal(this, 0.8));
        this.goalSelector.add(3, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.add(4, new LookAroundGoal(this));

        this.targetSelector.add(1, new RevengeGoal(this));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        nbt.putBoolean(NBT_IS_GRABBING, isGrabbing);
        nbt.putInt(NBT_GRAB_COOLDOWN, grabCooldown);
        nbt.putDouble(NBT_GRAB_START_X, grabStartX);
        nbt.putDouble(NBT_GRAB_START_Z, grabStartZ);
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        isGrabbing = nbt.getBoolean(NBT_IS_GRABBING);
        grabCooldown = nbt.getInt(NBT_GRAB_COOLDOWN);
        grabStartX = nbt.getDouble(NBT_GRAB_START_X);
        grabStartZ = nbt.getDouble(NBT_GRAB_START_Z);
    }

    @Override
    public void tick() {
        super.tick();

        if (grabCooldown > 0) {
            grabCooldown--;
        }

        if (isGrabbing() && grabbedEntity != null && grabbedEntity.isAlive()) {
            grabbedEntity.setPosition(grabStartX, grabbedEntity.getY(), grabStartZ);
            grabbedEntity.setVelocity(0, Math.min(grabbedEntity.getVelocity().y, 0), 0);
            grabbedEntity.velocityModified = true;

            this.setVelocity(0, Math.min(this.getVelocity().y, 0), 0);
            this.velocityModified = true;
        }
    }

    public boolean isGrabbing() {
        return isGrabbing;
    }

    public void setGrabbing(boolean grabbing) {
        this.isGrabbing = grabbing;
    }

    @Nullable
    public LivingEntity getGrabbedEntity() {
        return grabbedEntity;
    }
    public void setGrabbedEntity(@Nullable LivingEntity entity) {
        this.grabbedEntity = entity;
        if (entity != null) {
            this.grabStartX = entity.getX();
            this.grabStartZ = entity.getZ();
        }
    }


    public int getGrabCooldown() {
        return grabCooldown;
    }
    public void setGrabCooldown(int cooldown) {
        this.grabCooldown = cooldown;
    }
    public double getGrabStartX() {
        return grabStartX;
    }
    public double getGrabStartZ() {
        return grabStartZ;
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        if (isGrabbing && grabbedEntity != null && source.getAttacker() == grabbedEntity) {
            return false;
        }
        return super.damage(source, amount);
    }

    @Override
    public boolean isInvulnerableTo(DamageSource damageSource) {
        if (isGrabbing && grabbedEntity != null && damageSource.getAttacker() == grabbedEntity) {
            return true;
        }
        return super.isInvulnerableTo(damageSource);
    }
}