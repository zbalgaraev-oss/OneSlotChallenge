package dev.oneslot.oneslotchallenge;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerPlayer;

public final class OneSlotChallenge implements ModInitializer {
    public static final String MOD_ID = "oneslotchallenge";

    @Override
    public void onInitialize() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                LockedSlotSweeper.sweep(player);
            }
        });
    }
}
