package wolf.inf.owleafutils.common.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class LeafGrabberEntity extends HostileEntity  {
    private boolean isGrabbing = false;
    @Nullable
    private LivingEntity grabbedEntity = null;
    private int grabCooldown = 0;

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
    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        nbt.putBoolean("IsGrabbing", isGrabbing);
        nbt.putInt("GrabCooldown", grabCooldown);
    }


    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        isGrabbing = nbt.getBoolean("IsGrabbing");
        grabCooldown = nbt.getInt("GrabCooldown");
    }

    // Getters y setters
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
    }

    public int getGrabCooldown() {
        return grabCooldown;
    }

    public void setGrabCooldown(int cooldown) {
        this.grabCooldown = cooldown;
    }

    // Método simplificado para el daño - la lógica completa estará en el servidor
    @Override
    public boolean damage(DamageSource source, float amount) {
        // Esta es solo una implementación básica
        // La lógica real de invulnerabilidad estará en el servidor
        return super.damage(source, amount);
    }
}