package net.sussyit.sussymod.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.sussyit.sussymod.SussyMod;
import net.sussyit.sussymod.entity.custom.RedPandaEntity;

public class RedPandaModel<T extends RedPandaEntity> extends HierarchicalModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(SussyMod.MOD_ID, "red_panda"), "main");

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart ear_L;
    private final ModelPart ear_R;
    private final ModelPart eye_sleep;
    private final ModelPart legs;
    private final ModelPart frontRightLeg;
    private final ModelPart backRightLeg;
    private final ModelPart frontLeftLeg;
    private final ModelPart backLeftLeg;
    private final ModelPart tail;

    public RedPandaModel(ModelPart root) {
        this.root = root.getChild("root");
        this.body = this.root.getChild("body");
        this.head = this.body.getChild("head");
        this.ear_L = this.head.getChild("ear_L");
        this.ear_R = this.head.getChild("ear_R");
        this.eye_sleep = this.head.getChild("eye_sleep");
        this.legs = this.body.getChild("legs");
        this.frontRightLeg = this.legs.getChild("frontRightLeg");
        this.backRightLeg = this.legs.getChild("backRightLeg");
        this.frontLeftLeg = this.legs.getChild("frontLeftLeg");
        this.backLeftLeg = this.legs.getChild("backLeftLeg");
        this.tail = this.body.getChild("tail");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, -7.5F, -0.5F));

        PartDefinition stomach_r1 = body.addOrReplaceChild("stomach_r1", CubeListBuilder.create().texOffs(0, 15).addBox(-3.0F, -4.5F, -3.0F, 6.0F, 9.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));

        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -4.5F, -8.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(24, 30).addBox(-2.0F, -0.5F, -11.0F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.5F, -4.5F));

        PartDefinition ear_L = head.addOrReplaceChild("ear_L", CubeListBuilder.create(), PartPose.offset(-3.5F, -4.0F, -4.5F));

        PartDefinition ear2_r1 = ear_L.addOrReplaceChild("ear2_r1", CubeListBuilder.create().texOffs(24, 36).addBox(-1.5F, -1.5F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -1.0F, 0.0F, 0.0F, -0.3054F, -0.2618F));

        PartDefinition ear_R = head.addOrReplaceChild("ear_R", CubeListBuilder.create(), PartPose.offset(3.5F, -4.0F, -4.5F));

        PartDefinition ear_r1 = ear_R.addOrReplaceChild("ear_r1", CubeListBuilder.create().texOffs(32, 8).addBox(-1.5F, -1.5F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -1.0F, 0.0F, 0.0F, 0.3054F, 0.2182F));

        PartDefinition eye_sleep = head.addOrReplaceChild("eye_sleep", CubeListBuilder.create().texOffs(1, 41).addBox(1.0F, -8.5F, -14.01F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(1, 41).addBox(-3.0F, -8.5F, -14.01F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 7.0F, 6.0F));

        PartDefinition legs = body.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(0.0F, 7.5F, 0.5F));

        PartDefinition frontRightLeg = legs.addOrReplaceChild("frontRightLeg", CubeListBuilder.create().texOffs(16, 32).addBox(1.001F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, -4.0F));

        PartDefinition backRightLeg = legs.addOrReplaceChild("backRightLeg", CubeListBuilder.create().texOffs(32, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(2.001F, -6.0F, 3.0F));

        PartDefinition frontLeftLeg = legs.addOrReplaceChild("frontLeftLeg", CubeListBuilder.create().texOffs(8, 32).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.001F, -6.0F, -4.0F));

        PartDefinition backLeftLeg = legs.addOrReplaceChild("backLeftLeg", CubeListBuilder.create().texOffs(0, 32).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.001F, -6.0F, 3.0F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 43).addBox(-4.0F, -3.0F, 0.0F, 8.0F, 6.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 3.5F, 0.3491F, 0.0F, 0.0F));




        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(RedPandaEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.applyHeadRotation(netHeadYaw, headPitch);

        eye_sleep.visible = false;

        if (entity.isAsleep()) {
            eye_sleep.visible = true;
        }

        this.animateWalk(RedPandaAnimations.WALKING, limbSwing, limbSwingAmount, 12f, 2.5f);
        this.animate(entity.runningAnimationState, RedPandaAnimations.RUNNING, ageInTicks);
        this.animate(entity.idleAnimationState1, RedPandaAnimations.IDLE_1, ageInTicks);
        this.animate(entity.idleAnimationState2, RedPandaAnimations.IDLE_2, ageInTicks);
        this.animate(entity.sleepingAnimationState, RedPandaAnimations.SLEEPING, ageInTicks);
        this.animate(entity.sleepingIdleAnimationState, RedPandaAnimations.SLEEPING_IDLE, ageInTicks);
    }

    private void applyHeadRotation(float pNetHeadYaw, float pHeadPitch) {
        pNetHeadYaw = Mth.clamp(pNetHeadYaw, -30.0F,30.0F);
        pHeadPitch = Mth.clamp(pHeadPitch, -25.0F, 45.0F);

        this.head.yRot = pNetHeadYaw * ((float)Math.PI / 180F);
        this.head.xRot = pHeadPitch * ((float)Math.PI / 180F);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }

    @Override
    public ModelPart root() {
        return root;
    }

}

