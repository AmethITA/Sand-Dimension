package com.amethita.sanddimension;

import java.util.List;
import java.util.Set;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.Vec3;

/** Le regole: muori, fai il parkour; se lo completi torni a casa, se fallisci il mondo sparisce. */
public final class DeathTrial {
    public static final ResourceKey<Level> LIMBO =
            ResourceKey.create(Registries.DIMENSION, SandDimension.id("limbo"));

    // I tag vengono salvati insieme al giocatore, quindi uscire dal gioco non fa scappare dalla prova.
    public static final String TRIAL_TAG = "sand_dimension.trial";
    private static final String MODE_TAG = "sand_dimension.mode.";

    public static void initialize() {
        // alive == false significa che il respawn arriva da una morte (non dal portale dell'End).
        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> {
            if (!alive) {
                newPlayer.addTag(TRIAL_TAG);
            }
        });

        ServerLivingEntityEvents.AFTER_DEATH.register((entity, source) -> {
            if (entity instanceof ServerPlayer player && isInTrial(player)) {
                WorldDeletion.condemn(player.level().getServer());
            }
        });

        // Niente perle di ender, razzi o altri oggetti per saltare il percorso.
        UseItemCallback.EVENT.register((player, level, hand) ->
                level.dimension() == LIMBO && !player.isCreative()
                        ? InteractionResult.FAIL
                        : InteractionResult.PASS);

        ServerTickEvents.END_SERVER_TICK.register(DeathTrial::tick);
        WorldDeletion.initialize();
    }

    private static boolean isInTrial(ServerPlayer player) {
        return player.entityTags().contains(TRIAL_TAG);
    }

    private static void tick(MinecraftServer server) {
        if (WorldDeletion.tick(server)) {
            return;
        }
        // Copia della lista: il teletrasporto non deve modificarla mentre la scorriamo.
        for (ServerPlayer player : List.copyOf(server.getPlayerList().getPlayers())) {
            if (!isInTrial(player) || !player.isAlive()) {
                continue;
            }
            if (player.level().dimension() != LIMBO) {
                enter(server, player);
                continue;
            }
            player.getFoodData().setFoodLevel(20);
            if (player.isFallFlying()) {
                player.stopFallFlying();
            }
            if (player.getY() < Parkour.FALL_Y) {
                WorldDeletion.condemn(server);
                return;
            }
            if (Parkour.hasReachedFinish(player)) {
                complete(player);
            }
        }
    }

    private static void enter(MinecraftServer server, ServerPlayer player) {
        ServerLevel limbo = server.getLevel(LIMBO);
        if (limbo == null) {
            // Senza dimensione nessuno deve restare bloccato ne' perdere il mondo.
            SandDimension.LOGGER.error("Dimensione {} non trovata: prova annullata", LIMBO);
            player.removeTag(TRIAL_TAG);
            return;
        }
        rememberGameMode(player);
        Parkour.build(limbo);
        player.stopRiding();
        player.setGameMode(GameType.ADVENTURE);
        player.teleport(new TeleportTransition(limbo, Parkour.START, Vec3.ZERO, 0.0F, 0.0F,
                TeleportTransition.DO_NOTHING));
        player.resetFallDistance();
        player.connection.send(new ClientboundSetTitleTextPacket(
                Component.translatable("sand_dimension.trial.title")));
        player.sendSystemMessage(Component.translatable("sand_dimension.trial.warning"));
    }

    private static void complete(ServerPlayer player) {
        player.removeTag(TRIAL_TAG);
        player.setGameMode(forgetGameMode(player));
        // true = non consuma la carica dell'ancora di rigenerazione una seconda volta.
        player.teleport(player.findRespawnPositionAndUseSpawnBlock(true, TeleportTransition.DO_NOTHING));
        player.resetFallDistance();
        player.sendSystemMessage(Component.translatable("sand_dimension.trial.completed"));
    }

    private static void rememberGameMode(ServerPlayer player) {
        GameType mode = player.gameMode();
        // In Hardcore dopo la morte si e' spettatori: chi vince torna in sopravvivenza.
        if (mode == GameType.SPECTATOR) {
            mode = GameType.SURVIVAL;
        }
        player.addTag(MODE_TAG + mode.getName());
    }

    private static GameType forgetGameMode(ServerPlayer player) {
        GameType result = GameType.SURVIVAL;
        for (String tag : Set.copyOf(player.entityTags())) {
            if (tag.startsWith(MODE_TAG)) {
                result = GameType.byName(tag.substring(MODE_TAG.length()), GameType.SURVIVAL);
                player.removeTag(tag);
            }
        }
        return result;
    }

    private DeathTrial() {}
}
