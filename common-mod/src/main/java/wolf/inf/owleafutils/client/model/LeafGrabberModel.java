package wolf.inf.owleafutils.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import wolf.inf.owleafutils.OwleafUtilsCommon;
import wolf.inf.owleafutils.common.entity.LeafGrabberEntity;

public class LeafGrabberModel extends SinglePartEntityModel<LeafGrabberEntity> {
    public static final EntityModelLayer MODEL_LAYER =
            new EntityModelLayer(OwleafUtilsCommon.id("leaf_grabber"), "main");

    private final ModelPart root;
    private final ModelPart rightArm;
    private final ModelPart head;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;
    private final ModelPart leftArm;

    public LeafGrabberModel(ModelPart root) {
        this.root = root;
        this.rightArm = root.getChild("right_arm");
        root.getChild("body");
        this.head = root.getChild("head");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
        this.leftArm = root.getChild("left_arm");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData root = modelData.getRoot();

        ModelPartData rightArm = root.addChild("right_arm",
                ModelPartBuilder.create(),
                ModelTransform.pivot(0.0F, 24.0F, 0.0F));
        rightArm.addChild("brazoderecho_r1",
                ModelPartBuilder.create()
                        .uv(36, 49)
                        .cuboid(-0.5F, -9.0F, -1.0F, 5.0F, 17.0F, 5.0F),
                ModelTransform.of(-12.0F, -16.0F, -3.0F, -0.3927F, 0.0F, 0.0F));

        root.addChild("body",
                ModelPartBuilder.create()
                        .uv(36, 17).cuboid(-5.5F, -13.0F, -1.0F, 11.0F, 4.0F, 6.0F)
                        .uv(0, 0).cuboid(-6.5F, -22.0F, -2.0F, 13.0F, 9.0F, 8.0F)
                        .uv(0, 34).cuboid(-7.501F, -22.001F, -3.001F, 9.002F, 7.002F, 9.002F)
                        .uv(56, 47).cuboid(-6.0F, -20.5F, -4.0F, 6.0F, 4.0F, 1.0F),
                ModelTransform.pivot(0.0F, 24.0F, 0.0F));

        ModelPartData head = root.addChild("head",
                ModelPartBuilder.create()
                        .uv(0, 17).cuboid(-2.5F, -8.0F, -2.0F, 10.0F, 8.0F, 8.0F)
                        .uv(24, 50).cuboid(5.5F, -3.5F, -4.0F, 2.0F, 3.0F, 2.0F)
                        .uv(24, 55).cuboid(-2.5F, -3.5F, -4.0F, 2.0F, 3.0F, 2.0F)
                        .uv(56, 52).cuboid(-0.5F, -5.0F, -3.0F, 6.0F, 4.0F, 1.0F)
                        .uv(56, 27).cuboid(0.499F, -9.001F, -2.001F, 4.002F, 2.002F, 8.002F),
                ModelTransform.pivot(-3.0F, 2.0F, 0.0F));

        head.addChild("orejaright_r1",
                ModelPartBuilder.create()
                        .uv(56, 42).cuboid(-6.0F, -0.5F, -2.0F, 6.0F, 1.0F, 4.0F),
                ModelTransform.of(-1.5F, -6.5F, 2.0F, 0.0F, 0.0F, -0.7854F));
        head.addChild("orejaleft_r1",
                ModelPartBuilder.create()
                        .uv(56, 37).cuboid(0.0F, -0.5F, -2.0F, 6.0F, 1.0F, 4.0F),
                ModelTransform.of(7.5F, -6.5F, 2.0F, 0.0F, 0.0F, 0.7854F));

        root.addChild("left_leg",
                ModelPartBuilder.create()
                        .uv(0, 50).cuboid(3.0F, -9.0F, -1.0F, 6.0F, 9.0F, 6.0F),
                ModelTransform.pivot(-2.0F, 24.0F, 0.0F));

        root.addChild("right_leg",
                ModelPartBuilder.create()
                        .uv(42, 0).cuboid(-5.0F, -9.0F, -1.0F, 6.0F, 9.0F, 6.0F),
                ModelTransform.pivot(-2.0F, 24.0F, 0.0F));

        ModelPartData leftArm = root.addChild("left_arm",
                ModelPartBuilder.create(),
                ModelTransform.pivot(0.0F, 24.0F, 0.0F));
        leftArm.addChild("brazoizquierdo_r1",
                ModelPartBuilder.create()
                        .uv(36, 27).cuboid(-4.5F, -9.0F, -1.0F, 5.0F, 17.0F, 5.0F),
                ModelTransform.of(12.0F, -16.0F, -3.0F, -0.3927F, 0.0F, 0.0F));

        return TexturedModelData.of(modelData, 128, 128);
    }

    @Override
    public ModelPart getPart() {
        return root;
    }

    @Override
    public void setAngles(LeafGrabberEntity entity, float limbAngle, float limbDistance,
                          float age, float headYaw, float headPitch) {
        this.head.yaw = headYaw * 0.017453292F;
        this.head.pitch = headPitch * 0.017453292F;

        this.rightLeg.pitch = MathHelper.cos(limbAngle * 0.6662F) * 1.4F * limbDistance;
        this.leftLeg.pitch = MathHelper.cos(limbAngle * 0.6662F + (float)Math.PI) * 1.4F * limbDistance;
        this.rightArm.pitch = MathHelper.cos(limbAngle * 0.6662F + (float)Math.PI) * 1.0F * limbDistance * 0.5F;
        this.leftArm.pitch = MathHelper.cos(limbAngle * 0.6662F) * 1.0F * limbDistance * 0.5F;
    }

}
