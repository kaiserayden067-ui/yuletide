package dev.yuletide;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;

/** Spawns client-side snowflake particles in a box around the camera (visual only, no gameplay effect). */
public final class WorldSnow {
    private WorldSnow() {}

    private static final int PER_TICK = 6;
    private static final int RADIUS = 14;
    private static final int HEIGHT = 10;

    public static void tick(MinecraftClient client) {
        ClientWorld world = client.world;
        if (world == null || client.player == null || client.isPaused()) return;

        Random r = world.getRandom();
        double px = client.player.getX();
        double py = client.player.getY();
        double pz = client.player.getZ();

        for (int i = 0; i < PER_TICK; i++) {
            double x = px + (r.nextDouble() * 2 - 1) * RADIUS;
            double z = pz + (r.nextDouble() * 2 - 1) * RADIUS;
            double y = py + 2 + r.nextDouble() * HEIGHT;

            // Don't spawn flakes indoors: require open sky above the spawn point.
            BlockPos pos = BlockPos.ofFloored(x, y, z);
            if (!world.isSkyVisible(pos)) continue;

            world.addParticleClient(ParticleTypes.SNOWFLAKE, x, y, z,
                    (r.nextDouble() - 0.5) * 0.02, -0.05 - r.nextDouble() * 0.03, (r.nextDouble() - 0.5) * 0.02);
        }
    }
}
