package net.sussyit.sussymod.entity.client.ghasts;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.Ghast;
import net.sussyit.sussymod.SussyMod;
import net.sussyit.sussymod.entity.client.CarlModel;
import net.sussyit.sussymod.entity.custom.ghasts.DepressedGhastEntity;

public class DepressedGhastRenderer extends MobRenderer<DepressedGhastEntity, DepressedGhastModel<DepressedGhastEntity>> {

    public DepressedGhastRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new DepressedGhastModel<>(pContext.bakeLayer(DepressedGhastModel.LAYER_LOCATION)), 0.05f);
    }

    @Override
    public ResourceLocation getTextureLocation(DepressedGhastEntity pEntity) {
        return ResourceLocation.fromNamespaceAndPath(SussyMod.MOD_ID, "textures/entity/ghasts/depressedghast/depressed_ghast.png");
    }

    @Override
    protected void scale(DepressedGhastEntity pLivingEntity, PoseStack pPoseStack, float pPartialTickTime) {
        float f = 1.0F;
        float f1 = 4.5F;
        float f2 = 4.5F;
        pPoseStack.scale(4.5F, 4.5F, 4.5F);
    }


    @Override
    public void render(DepressedGhastEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack,
                       MultiBufferSource pBuffer, int pPackedLight) {
        if(pEntity.isBaby()) {
            pPoseStack.scale(0.5f, 0.5f, 0.5f);
        } else {
            pPoseStack.scale(1f, 1f, 1f);
        }

        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
