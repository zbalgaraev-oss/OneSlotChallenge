package dev.oneslot.oneslotchallenge.client.mixin;

import dev.oneslot.oneslotchallenge.SlotRules;
import dev.oneslot.oneslotchallenge.client.LockOverlay;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Darkens locked slots in the inventory and in every container screen. */
@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin {
    @Inject(method = "extractSlot", at = @At("TAIL"))
    private void oneslot$drawLock(GuiGraphicsExtractor graphics, Slot slot, int mouseX, int mouseY,
                                  CallbackInfo ci) {
        if (SlotRules.isLocked(slot)) {
            LockOverlay.draw(graphics, slot.x, slot.y);
        }
    }
}
