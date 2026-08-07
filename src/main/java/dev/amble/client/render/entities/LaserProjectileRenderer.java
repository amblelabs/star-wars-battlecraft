package dev.amble.client.render.entities;

import dev.amble.client.render.LaserRenderer;
import dev.amble.core.entities.LaserProjectileEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import com.mojang.blaze3d.vertex.PoseStack;

public class LaserProjectileRenderer extends EntityRenderer<LaserProjectileEntity> {

    public LaserProjectileRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(LaserProjectileEntity entity, float entityYaw, float tickDelta, PoseStack matrices, MultiBufferSource buffers, int light) {
        double currentX = Mth.lerp(tickDelta, entity.xo, entity.getX());
        double currentY = Mth.lerp(tickDelta, entity.yo, entity.getY());
        double currentZ = Mth.lerp(tickDelta, entity.zo, entity.getZ());
        Vec3 endPoint = new Vec3(currentX, currentY, currentZ);

        Vec3 motion = entity.getDeltaMovement();
        Vec3 startPoint = endPoint.subtract(motion.scale(2.0));

        LaserRenderer.renderLaser(matrices, buffers, tickDelta, startPoint, endPoint, 0.15f, 1.0f, 0.0f, 0.0f, 1.0f);

        super.render(entity, entityYaw, tickDelta, matrices, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(LaserProjectileEntity entity) {
        return null;
    }
}
