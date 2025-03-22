package net.sussyit.sussymod.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.sussyit.sussymod.SussyMod;
import net.sussyit.sussymod.entity.custom.CarlEntity;

public class CarlRenderer extends MobRenderer<CarlEntity, CarlModel<CarlEntity>> {

    public CarlRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new CarlModel<>(pContext.bakeLayer(CarlModel.LAYER_LOCATION)), 0.05f);
    }

    @Override
    public ResourceLocation getTextureLocation(CarlEntity pEntity) {
        return ResourceLocation.fromNamespaceAndPath(SussyMod.MOD_ID, "textures/entity/carl/carl.png");
    }

    @Override
    public void render(CarlEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack,
                       MultiBufferSource pBuffer, int pPackedLight) {
        if(pEntity.isBaby()) {
            pPoseStack.scale(0.5f, 0.5f, 0.5f);
        } else {
            pPoseStack.scale(1f, 1f, 1f);
        }

        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
