package dev.amble.client.render.entities;

import dev.amble.client.render.LaserRenderer;
import dev.amble.core.entities.LaserProjectileEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import com.mojang.blaze3d.vertex.PoseStack;

public class LaserProjectileRenderer extends EntityRenderer<LaserProjectileEntity> {

    public LaserProjectileRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(LaserProjectileEntity entity, float entityYaw, float tickDelta, PoseStack matrices, MultiBufferSource buffers, int light) {
        matrices.pushPose();

        // Get movement direction, with a safe fallback if stationary
        Vec3 motion = entity.getDeltaMovement();
        if (motion.lengthSqr() < 1.0E-7) {
            motion = entity.getLookAngle();
        }
        Vec3 direction = motion.normalize();

        // Define a short, fat bolt length (e.g., 1.0 block long) centered locally at (0,0,0)
        double boltLength = 1.0D;
        Vec3 startPoint = direction.scale(-boltLength * 0.5D);
        Vec3 endPoint = direction.scale(boltLength * 0.5D);

        // Use local laser rendering since the EntityRenderer's PoseStack is already positioned at the entity
        LaserRenderer.renderLocalLaser(
                matrices,
                buffers,
                startPoint,
                endPoint,
                0.15f,           // Radius (fat bolt)
                1.0f, 0.0f, 0.0f, // Red color
                1.0f             // Alpha
        );

        matrices.popPose();
        super.render(entity, entityYaw, tickDelta, matrices, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(LaserProjectileEntity entity) {
        return null;
    }
}