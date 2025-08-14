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
import net.sussyit.sussymod.entity.custom.TralaleroTralalaEntity;

public class TralaleroTralalaModel<T extends TralaleroTralalaEntity> extends HierarchicalModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(SussyMod.MOD_ID, "tralalero_tralala"), "main");
    private final ModelPart body;
    private final ModelPart tail;
    private final ModelPart tail_fin;
    private final ModelPart tail_fin2;
    private final ModelPart back_shoe;
    private final ModelPart right_fin;
    private final ModelPart right_shoe;
    private final ModelPart left_fin;
    private final ModelPart left_shoe;
    private final ModelPart back_fin;
    private final ModelPart head;

    public TralaleroTralalaModel(ModelPart root) {
        this.body = root.getChild("body");
        this.tail = this.body.getChild("tail");
        this.tail_fin = this.tail.getChild("tail_fin");
        this.tail_fin2 = this.tail_fin.getChild("tail_fin2");
        this.back_shoe = this.tail_fin2.getChild("back_shoe");
        this.right_fin = this.body.getChild("right_fin");
        this.right_shoe = this.right_fin.getChild("right_shoe");
        this.left_fin = this.body.getChild("left_fin");
        this.left_shoe = this.left_fin.getChild("left_shoe");
        this.back_fin = this.body.getChild("back_fin");
        this.head = this.back_fin.getChild("head");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -3.5F, -6.5F, 8.0F, 7.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 14.5F, 3.5F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, 2.0F, 7.0F));

        PartDefinition tail_r1 = tail.addOrReplaceChild("tail_r1", CubeListBuilder.create().texOffs(0, 20).addBox(-2.0F, -2.5F, -5.5F, 4.0F, 5.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, -0.1745F, 0.0F, 0.0F));

        PartDefinition tail_fin = tail.addOrReplaceChild("tail_fin", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition tail_fin_r1 = tail_fin.addOrReplaceChild("tail_fin_r1", CubeListBuilder.create().texOffs(28, 41).addBox(-3.0F, -0.5F, -3.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.8209F, 9.5196F, -0.6993F, 0.0004F, 0.0101F));

        PartDefinition tail_fin_r2 = tail_fin.addOrReplaceChild("tail_fin_r2", CubeListBuilder.create().texOffs(30, 20).addBox(-3.0F, -0.5F, -3.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.9079F, 11.1984F, 0.5672F, 0.0F, 0.0F));

        PartDefinition tail_fin2 = tail_fin.addOrReplaceChild("tail_fin2", CubeListBuilder.create(), PartPose.offset(-0.5062F, 3.9817F, 2.9816F));

        PartDefinition tail_fin_r3 = tail_fin2.addOrReplaceChild("tail_fin_r3", CubeListBuilder.create().texOffs(28, 55).addBox(-1.0F, -0.5F, -3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5062F, 0.8392F, 0.538F, -1.0047F, -0.0034F, -0.0095F));

        PartDefinition back_shoe = tail_fin2.addOrReplaceChild("back_shoe", CubeListBuilder.create().texOffs(0, 55).addBox(-2.0F, -2.0F, 11.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(52, 41).addBox(-2.0F, -1.0F, 10.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5062F, 3.5183F, -13.4816F));

        PartDefinition right_fin = body.addOrReplaceChild("right_fin", CubeListBuilder.create(), PartPose.offset(-4.5F, 1.5F, -2.0F));

        PartDefinition right_fin_r1 = right_fin.addOrReplaceChild("right_fin_r1", CubeListBuilder.create().texOffs(42, 7).addBox(-0.5F, -2.0F, -3.5F, 1.0F, 4.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, -1.5708F, 0.0F, 0.0F));

        PartDefinition right_shoe = right_fin.addOrReplaceChild("right_shoe", CubeListBuilder.create().texOffs(34, 48).addBox(-1.5F, 7.0F, -3.25F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(52, 48).addBox(-1.5F, 6.0F, -2.25F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -0.25F));

        PartDefinition left_fin = body.addOrReplaceChild("left_fin", CubeListBuilder.create(), PartPose.offset(4.5F, 1.5F, -2.0F));

        PartDefinition left_fin_r1 = left_fin.addOrReplaceChild("left_fin_r1", CubeListBuilder.create().texOffs(0, 44).addBox(-0.5F, -2.0F, -3.5F, 1.0F, 4.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, -1.5708F, 0.0F, 0.0F));

        PartDefinition left_shoe = left_fin.addOrReplaceChild("left_shoe", CubeListBuilder.create().texOffs(16, 48).addBox(-1.5F, 7.0F, -3.25F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(52, 54).addBox(-1.5F, 6.0F, -2.25F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -0.25F));

        PartDefinition back_fin = body.addOrReplaceChild("back_fin", CubeListBuilder.create().texOffs(16, 55).addBox(-0.5F, -2.0F, -2.5F, 1.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -5.5F, 2.0F));

        PartDefinition head = back_fin.addOrReplaceChild("head", CubeListBuilder.create().texOffs(31, 31).addBox(-3.0F, -3.7198F, -3.171F, 6.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 6.7198F, -11.329F));

        PartDefinition head_r1 = head.addOrReplaceChild("head_r1", CubeListBuilder.create().texOffs(1, 36).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.2802F, -0.171F, 0.0436F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(TralaleroTralalaEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.applyHeadRotation(netHeadYaw, headPitch);

        this.animate(entity.idleAnimationState, TralaleroTralalaAnimations.ANIM_TRALELERO_TRALALA_IDLE, ageInTicks, 1f);
    }

    private void applyHeadRotation(float pNetHeadYaw, float pHeadPitch) {
        pNetHeadYaw = Mth.clamp(pNetHeadYaw, -30.0F,30.0F);
        pHeadPitch = Mth.clamp(pHeadPitch, -25.0F, 45.0F);

        this.head.yRot = pNetHeadYaw * ((float)Math.PI / 180F);
        this.head.xRot = pHeadPitch * ((float)Math.PI / 180F);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        body.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }

    @Override
    public ModelPart root() {
        return body;
    }
}
