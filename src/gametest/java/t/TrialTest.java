package t;

import java.nio.file.Files;
import java.nio.file.Path;
import com.amethita.sanddimension.DeathTrial;
import com.amethita.sanddimension.Parkour;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.LevelResource;

public class TrialTest implements FabricClientGameTest {
    private static void log(String s) { System.out.println("TRIALTEST " + s); }

    private static void dieAndRespawn(ClientGameTestContext c, TestSingleplayerContext w) {
        w.getServer().runCommand("kill @a");
        c.waitTicks(40);
        c.runOnClient(mc -> mc.player.respawn());
        c.waitFor(mc -> mc.player != null && mc.level != null && mc.level.dimension() == DeathTrial.LIMBO, 600);
        c.waitTicks(60);
    }

    @Override
    public void runTest(ClientGameTestContext c) {
        TestSingleplayerContext w = c.worldBuilder().create();
        c.waitTicks(60);
        dieAndRespawn(c, w);
        w.getServer().runOnServer(s -> {
            var p = s.getPlayerList().getPlayers().get(0);
            log("in limbo y=" + p.getY() + " mode=" + p.gameMode() + " ground=" + p.onGround() + " tags=" + p.entityTags());
        });
        var f = Parkour.finish();
        w.getServer().runCommand("execute in sand_dimension:limbo run tp @a " + (f.getX() + 0.5) + " " + (f.getY() + 1) + " " + (f.getZ() + 0.5));
        c.waitFor(mc -> mc.level != null && mc.level.dimension() == Level.OVERWORLD, 600);
        c.waitTicks(60);
        w.getServer().runOnServer(s -> {
            var p = s.getPlayerList().getPlayers().get(0);
            log("won mode=" + p.gameMode() + " tags=" + p.entityTags());
        });
        dieAndRespawn(c, w);
        Path world = w.getServer().computeOnServer(s -> s.getWorldPath(LevelResource.ROOT).toAbsolutePath().normalize());
        log("world exists before fail=" + Files.exists(world.resolve("level.dat")) + " " + world);
        w.getServer().runCommand("execute in sand_dimension:limbo run tp @a 20.5 80 20.5");
        c.waitFor(mc -> !Files.exists(world), 1200);
        log("world deleted=" + !Files.exists(world));
        c.waitTicks(40);
        c.runOnClient(mc -> log("screen after fail=" + mc.gui.screen()));
    }
}
