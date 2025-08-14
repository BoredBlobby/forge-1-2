package net.sussyit.sussymod.events;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.animal.Dolphin;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.sussyit.sussymod.SussyMod;
import net.sussyit.sussymod.entity.ModEntities;
import net.sussyit.sussymod.entity.custom.TralaleroTralalaEntity;

@Mod.EventBusSubscriber(modid = SussyMod.MOD_ID) // Replace with your mod ID
public class MobDeathHandler {

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof Dolphin)) return;

        Level level = event.getEntity().level();
        if (level.isClientSide) return;

        Dolphin dolphin = (Dolphin) event.getEntity();

        // Check if dolphin is on land (not in water)
        BlockPos pos = dolphin.blockPosition();
        boolean inWater = dolphin.isInWater(); // Simple check

        if (!inWater) {
            TralaleroTralalaEntity newMob = new TralaleroTralalaEntity(ModEntities.TRALALERO_TRALALA.get(), level);
            newMob.moveTo(dolphin.getX(), dolphin.getY(), dolphin.getZ(), dolphin.getYRot(), 0);
            level.addFreshEntity(newMob);
        }
    }
}

