package net.sussyit.sussymod.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.sussyit.sussymod.SussyMod;
import net.sussyit.sussymod.entity.custom.TralaleroTralalaEntity;

public class TralaleroTralalaRenderer extends MobRenderer<TralaleroTralalaEntity, TralaleroTralalaModel<TralaleroTralalaEntity>> {

    public TralaleroTralalaRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new TralaleroTralalaModel<>(pContext.bakeLayer(TralaleroTralalaModel.LAYER_LOCATION)), 0.85f);
    }

    @Override
    public ResourceLocation getTextureLocation(TralaleroTralalaEntity pEntity) {
        return ResourceLocation.fromNamespaceAndPath(SussyMod.MOD_ID, "textures/entity/tralalerotralala/tralalerotralala.png");
    }

    @Override
    public void render(TralaleroTralalaEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack,
                       MultiBufferSource pBuffer, int pPackedLight) {
        if(pEntity.isBaby()) {
            pPoseStack.scale(0.5f, 0.5f, 0.5f);
        } else {
            pPoseStack.scale(1f, 1f, 1f);
        }

        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }

    @Override
    public void scale(TralaleroTralalaEntity entity, PoseStack poseStack, float partialTickTime) {
        super.scale(entity, poseStack, partialTickTime);

        // Scale the entity up (e.g. 2x size)
        float scale = 2.0f;  // Try values like 1.5f, 3.0f, etc.
        poseStack.scale(scale, scale, scale);
    }

}
