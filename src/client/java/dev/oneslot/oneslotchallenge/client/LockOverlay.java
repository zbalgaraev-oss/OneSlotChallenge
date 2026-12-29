package dev.oneslot.oneslotchallenge.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;

/** Darkened 16x16 slot with a small padlock. */
public final class LockOverlay {
    private static final int SHADE = 0xA0000000;
    private static final int LOCK = 0xFF8B8B8B;
    private static final int KEYHOLE = 0xFF373737;

    private LockOverlay() {
    }

    public static void draw(GuiGraphicsExtractor graphics, int x, int y) {
        graphics.fill(x, y, x + 16, y + 16, SHADE);
        // shackle
        graphics.fill(x + 6, y + 4, x + 10, y + 5, LOCK);
        graphics.fill(x + 5, y + 5, x + 6, y + 8, LOCK);
        graphics.fill(x + 10, y + 5, x + 11, y + 8, LOCK);
        // body and keyhole
        graphics.fill(x + 4, y + 8, x + 12, y + 13, LOCK);
        graphics.fill(x + 7, y + 9, x + 9, y + 12, KEYHOLE);
    }
}
