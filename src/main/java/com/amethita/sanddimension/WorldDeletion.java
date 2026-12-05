package com.amethita.sanddimension;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.storage.LevelResource;

/**
 * Cancella PER SEMPRE la cartella del mondo di chi fallisce il parkour.
 * Prima il server si chiude (e salva), poi i file vengono eliminati.
 */
public final class WorldDeletion {
    /** Segnaposto scritto nel mondo: se il gioco si chiude a meta', la cancellazione riprende. */
    private static final String MARKER = "sand_dimension_condemned";

    // Un solo server alla volta per processo; azzerato quando il server si ferma.
    private static MinecraftServer condemned;
    private static boolean closing;

    static void initialize() {
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            if (Files.exists(worldFolder(server).resolve(MARKER))) {
                condemned = server;
            }
        });
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> {
            if (condemned == server) {
                delete(worldFolder(server));
            }
            condemned = null;
            closing = false;
        });
    }

    static void condemn(MinecraftServer server) {
        if (condemned == server) {
            return;
        }
        condemned = server;
        try {
            Files.createFile(worldFolder(server).resolve(MARKER));
        } catch (IOException e) {
            SandDimension.LOGGER.warn("Impossibile scrivere il segnaposto di cancellazione", e);
        }
    }

    /** Chiude il server a fine tick. Restituisce true se il mondo e' condannato. */
    static boolean tick(MinecraftServer server) {
        if (condemned != server) {
            return false;
        }
        if (!closing) {
            closing = true;
            for (ServerPlayer player : List.copyOf(server.getPlayerList().getPlayers())) {
                player.connection.disconnect(Component.translatable("sand_dimension.trial.failed"));
            }
            server.halt(false);
        }
        return true;
    }

    private static Path worldFolder(MinecraftServer server) {
        return server.getWorldPath(LevelResource.ROOT).toAbsolutePath().normalize();
    }

    private static void delete(Path world) {
        // Controllo di sicurezza: si cancella solo una cartella che e' davvero un mondo.
        if (!Files.isRegularFile(world.resolve("level.dat"))) {
            SandDimension.LOGGER.error("{} non sembra un mondo: non cancello nulla", world);
            return;
        }
        try {
            // walkFileTree non segue i collegamenti simbolici: non esce dalla cartella del mondo.
            Files.walkFileTree(world, new SimpleFileVisitor<>() {
                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attributes) throws IOException {
                    Files.delete(file);
                    return FileVisitResult.CONTINUE;
                }

                @Override
                public FileVisitResult postVisitDirectory(Path directory, IOException error) throws IOException {
                    if (error != null) {
                        throw error;
                    }
                    Files.delete(directory);
                    return FileVisitResult.CONTINUE;
                }
            });
            SandDimension.LOGGER.info("Parkour fallito: mondo cancellato {}", world);
        } catch (IOException e) {
            SandDimension.LOGGER.error("Cancellazione del mondo incompleta: {}", world, e);
        }
    }

    private WorldDeletion() {}
}
