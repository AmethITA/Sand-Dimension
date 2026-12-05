package com.amethita.sanddimension;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

/** Il percorso: viene ricostruito ogni volta che un giocatore arriva. */
public final class Parkour {
    private static final int BASE_Y = 100;
    /** Sotto questa altezza il giocatore e' caduto. */
    public static final int FALL_Y = BASE_Y - 8;
    public static final Vec3 START = new Vec3(0.5, BASE_Y + 1, 0.5);

    /*
     * Ogni salto: {spostamento X, spostamento Y, spostamento Z} dal blocco precedente.
     * Per cambiare il percorso basta modificare questa lista. Limiti per restare
     * fattibile: in piano Z massimo 4; salendo di 1, Z massimo 3.
     */
    private static final int[][] JUMPS = {
            {0, 0, 3}, {0, 0, 3}, {1, 0, 3}, {-1, 0, 3},
            {0, 1, 2}, {0, 1, 2}, {1, 0, 3}, {1, 0, 3},
            {0, 0, 4}, {-1, 1, 2}, {-1, 0, 3}, {0, -1, 4},
            {0, 0, 4}, {1, 1, 3}, {-1, 1, 3}, {0, 0, 4},
    };

    /** Centro della piattaforma d'arrivo (3x3, blocchi d'oro). */
    public static BlockPos finish() {
        int x = 0, y = BASE_Y, z = 2;
        for (int[] jump : JUMPS) {
            x += jump[0];
            y += jump[1];
            z += jump[2];
        }
        return new BlockPos(x, y, z + 4);
    }

    public static boolean hasReachedFinish(Entity entity) {
        BlockPos finish = finish();
        return entity.onGround()
                && Math.abs(entity.getX() - (finish.getX() + 0.5)) <= 1.8
                && Math.abs(entity.getZ() - (finish.getZ() + 0.5)) <= 1.8
                && Math.abs(entity.getY() - (finish.getY() + 1)) < 0.2;
    }

    public static void build(ServerLevel level) {
        // Partenza 5x5: da z=-2 a z=2.
        platform(level, new BlockPos(0, BASE_Y, 0), 2, false);
        int x = 0, y = BASE_Y, z = 2;
        for (int i = 0; i < JUMPS.length; i++) {
            x += JUMPS[i][0];
            y += JUMPS[i][1];
            z += JUMPS[i][2];
            level.setBlockAndUpdate(new BlockPos(x, y, z), i % 2 == 0
                    ? Blocks.SANDSTONE.defaultBlockState()
                    : Blocks.CUT_SANDSTONE.defaultBlockState());
        }
        platform(level, finish(), 1, true);
    }

    private static void platform(ServerLevel level, BlockPos center, int radius, boolean gold) {
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                level.setBlockAndUpdate(center.offset(dx, 0, dz), gold
                        ? Blocks.GOLD_BLOCK.defaultBlockState()
                        : Blocks.SMOOTH_SANDSTONE.defaultBlockState());
            }
        }
    }

    private Parkour() {}
}
