package dev.oneslot.oneslotchallenge.mixin;

import dev.oneslot.oneslotchallenge.SlotRules;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Number keys and the swap-hands key over a slot write to the inventory without asking
 * mayPlace, so they have to be stopped here.
 */
@Mixin(AbstractContainerMenu.class)
public abstract class AbstractContainerMenuMixin {
    @Inject(method = "clicked", at = @At("HEAD"), cancellable = true)
    private void oneslot$blockLockedClicks(int slotIndex, int buttonNum, ContainerInput input,
                                           Player player, CallbackInfo ci) {
        if (!SlotRules.appliesTo(player)) {
            return;
        }

        // For SWAP, buttonNum is the inventory index: 0-8 for keys 1-9, 40 for offhand.
        if (input == ContainerInput.SWAP && SlotRules.isLockedIndex(buttonNum)) {
            ci.cancel();
            return;
        }

        AbstractContainerMenu menu = (AbstractContainerMenu) (Object) this;
        if (input != ContainerInput.QUICK_CRAFT
                && slotIndex >= 0 && slotIndex < menu.slots.size()
                && SlotRules.isLocked(menu.slots.get(slotIndex))) {
            ci.cancel();
        }
    }
}
