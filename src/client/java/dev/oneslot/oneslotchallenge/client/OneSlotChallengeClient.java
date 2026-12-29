package dev.oneslot.oneslotchallenge.client;

import dev.oneslot.oneslotchallenge.OneSlotChallenge;
import dev.oneslot.oneslotchallenge.SlotRules;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;

public final class OneSlotChallengeClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudElementRegistry.attachElementAfter(
                VanillaHudElements.HOTBAR,
                Identifier.fromNamespaceAndPath(OneSlotChallenge.MOD_ID, "locked_hotbar"),
                (graphics, deltaTracker) -> drawHotbarLocks(graphics));
    }

    /** Darkens hotbar slots 2-9 on the in-game HUD. */
    private static void drawHotbarLocks(GuiGraphicsExtractor graphics) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null || !SlotRules.appliesTo(player)) {
            return;
        }

        int left = graphics.guiWidth() / 2 - 91;
        int y = graphics.guiHeight() - 19;
        for (int slot = 1; slot < 9; slot++) {
            LockOverlay.draw(graphics, left + 3 + slot * 20, y);
        }
    }
}
