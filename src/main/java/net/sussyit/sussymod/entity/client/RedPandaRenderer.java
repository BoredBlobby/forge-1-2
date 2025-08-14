package net.sussyit.sussymod.entity.client;


import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.sussyit.sussymod.SussyMod;
import net.sussyit.sussymod.entity.custom.RedPandaEntity;

public class RedPandaRenderer extends MobRenderer<RedPandaEntity, RedPandaModel<RedPandaEntity>> {

    public RedPandaRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new RedPandaModel<>(pContext.bakeLayer(RedPandaModel.LAYER_LOCATION)), 0.3f);
    }

    @Override
    public ResourceLocation getTextureLocation(RedPandaEntity pEntity) {
        return ResourceLocation.fromNamespaceAndPath(SussyMod.MOD_ID, "textures/entity/redpanda/redpanda.png");
    }

    @Override
    public void render(RedPandaEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack,
                       MultiBufferSource pBuffer, int pPackedLight) {
        if(pEntity.isBaby()) {
            pPoseStack.scale(0.5f, 0.5f, 0.5f);
        } else {
            pPoseStack.scale(1f, 1f, 1f);
        }

        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }

}

