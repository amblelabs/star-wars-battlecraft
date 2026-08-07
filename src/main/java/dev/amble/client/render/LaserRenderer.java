package dev.amble.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public class LaserRenderer {

    public static void renderLaser(PoseStack matrices, MultiBufferSource buffers, float tickDelta,
                                   Vec3 start, Vec3 end, float radius,
                                   float r, float g, float b, float alpha) {

        Vec3 cameraPos = Minecraft.getInstance().gameRenderer.getMainCamera().getPosition();

        matrices.pushPose();
        matrices.translate(start.x - cameraPos.x, start.y - cameraPos.y, start.z - cameraPos.z);

        Vec3 direction = end.subtract(start);
        float length = (float) direction.length();
        if (length < 0.01f) {
            matrices.popPose();
            return;
        }

        Matrix4f modelMatrix = matrices.last().pose();

        // 1. Outer Box (Translucent / Glowing Green Aura)
        VertexConsumer outerBuffer = buffers.getBuffer(RenderType.lightning());
        drawStretchedBox(modelMatrix, outerBuffer, direction, radius, r, g, b, alpha * 0.4f);

        // 2. Inner Box (Opaque Glowing White Core)
        float innerRadius = radius * 0.35f;
        VertexConsumer innerBuffer = buffers.getBuffer(RenderType.lightning());
        drawStretchedBox(modelMatrix, innerBuffer, direction, innerRadius, 1.0f, 1.0f, 1.0f, 1.0f);

        matrices.popPose();
    }

    private static void drawStretchedBox(Matrix4f matrix, VertexConsumer buffer, Vec3 direction,
                                         float radius, float r, float g, float b, float a) {
        Vec3 dirNorm = direction.normalize();

        // Compute an orthogonal basis (U, V) perpendicular to the direction vector
        Vec3 ref = Math.abs(dirNorm.y) > 0.99 ? new Vec3(1, 0, 0) : new Vec3(0, 1, 0);
        Vec3 u = dirNorm.cross(ref).normalize();
        Vec3 v = dirNorm.cross(u).normalize();

        Vec3 uRad = u.scale(radius);
        Vec3 vRad = v.scale(radius);

        // Calculate 8 corners of the box in local space
        // Base corners (Start)
        Vec3 c0 = uRad.reverse().subtract(vRad); // -U - V
        Vec3 c1 = uRad.subtract(vRad);           // +U - V
        Vec3 c2 = uRad.add(vRad);                // +U + V
        Vec3 c3 = uRad.reverse().add(vRad);      // -U + V

        // Tip corners (End)
        Vec3 c4 = c0.add(direction);
        Vec3 c5 = c1.add(direction);
        Vec3 c6 = c2.add(direction);
        Vec3 c7 = c3.add(direction);

        // Normals
        Vec3 nNegV = v.reverse();
        Vec3 nPosU = u;
        Vec3 nPosV = v;
        Vec3 nNegU = u.reverse();
        Vec3 nNegDir = dirNorm.reverse();
        Vec3 nPosDir = dirNorm;

        // Draw the 6 faces of the stretched cuboid
        drawQuad(matrix, buffer, c0, c4, c5, c1, nNegV, r, g, b, a); // Side -V
        drawQuad(matrix, buffer, c1, c5, c6, c2, nPosU, r, g, b, a); // Side +U
        drawQuad(matrix, buffer, c2, c6, c7, c3, nPosV, r, g, b, a); // Side +V
        drawQuad(matrix, buffer, c3, c7, c4, c0, nNegU, r, g, b, a); // Side -U
        drawQuad(matrix, buffer, c3, c2, c1, c0, nNegDir, r, g, b, a); // Bottom Cap (Start)
        drawQuad(matrix, buffer, c4, c5, c6, c7, nPosDir, r, g, b, a); // Top Cap (End)
    }

    private static void drawQuad(Matrix4f matrix, VertexConsumer buffer,
                                 Vec3 v1, Vec3 v2, Vec3 v3, Vec3 v4,
                                 Vec3 normal, float r, float g, float b, float a) {
        int fullLight = 15728880;
        float nx = (float) normal.x;
        float ny = (float) normal.y;
        float nz = (float) normal.z;

        addVertex(matrix, buffer, v1, r, g, b, a, 0.0f, 0.0f, fullLight, nx, ny, nz);
        addVertex(matrix, buffer, v2, r, g, b, a, 1.0f, 0.0f, fullLight, nx, ny, nz);
        addVertex(matrix, buffer, v3, r, g, b, a, 1.0f, 1.0f, fullLight, nx, ny, nz);
        addVertex(matrix, buffer, v4, r, g, b, a, 0.0f, 1.0f, fullLight, nx, ny, nz);
    }

    private static void addVertex(Matrix4f matrix, VertexConsumer buffer, Vec3 pos,
                                  float r, float g, float b, float a,
                                  float u, float v, int light,
                                  float nx, float ny, float nz) {
        buffer.addVertex(matrix, (float) pos.x, (float) pos.y, (float) pos.z)
                .setColor(r, g, b, a)
                .setUv(u, v)
                .setLight(light)
                .setNormal(nx, ny, nz);
    }

    public static void renderLocalLaser(PoseStack matrices, MultiBufferSource buffers,
                                        Vec3 start, Vec3 end, float radius,
                                        float r, float g, float b, float alpha) {
        matrices.pushPose();
        matrices.translate(start.x, start.y, start.z);

        Vec3 direction = end.subtract(start);
        float length = (float) direction.length();
        if (length < 0.01f) {
            matrices.popPose();
            return;
        }

        Matrix4f modelMatrix = matrices.last().pose();

        VertexConsumer outerBuffer = buffers.getBuffer(RenderType.lightning());
        drawStretchedBox(modelMatrix, outerBuffer, direction, radius, r, g, b, alpha * 0.4f);

        float innerRadius = radius * 0.35f;
        VertexConsumer innerBuffer = buffers.getBuffer(RenderType.lightning());
        drawStretchedBox(modelMatrix, innerBuffer, direction, innerRadius, 1.0f, 1.0f, 1.0f, 1.0f);

        matrices.popPose();
    }
}