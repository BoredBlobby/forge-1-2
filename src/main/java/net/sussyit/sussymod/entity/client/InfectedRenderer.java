package net.sussyit.sussymod.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.sussyit.sussymod.SussyMod;
import net.sussyit.sussymod.entity.custom.InfectedEntity;

public class InfectedRenderer extends MobRenderer<InfectedEntity, InfectedModel<InfectedEntity>> {

    public InfectedRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new InfectedModel<>(pContext.bakeLayer(InfectedModel.LAYER_LOCATION)), 0.05f);
    }

    @Override
    public ResourceLocation getTextureLocation(InfectedEntity pEntity) {
        return ResourceLocation.fromNamespaceAndPath(SussyMod.MOD_ID, "textures/entity/infected/infected.png");
    }

    @Override
    public void render(InfectedEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack,
                       MultiBufferSource pBuffer, int pPackedLight) {
        if(pEntity.isBaby()) {
            pPoseStack.scale(0.5f, 0.5f, 0.5f);
        } else {
            pPoseStack.scale(1f, 1f, 1f);
        }

        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
