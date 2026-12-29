package dev.oneslot.oneslotchallenge.mixin;

import dev.oneslot.oneslotchallenge.SlotRules;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Covers shift-click, dragging and placing with the mouse in every menu. */
@Mixin(Slot.class)
public abstract class SlotMixin {
    @Inject(method = "mayPlace", at = @At("HEAD"), cancellable = true)
    private void oneslot$noPlacing(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (SlotRules.isLocked((Slot) (Object) this)) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "mayPickup", at = @At("HEAD"), cancellable = true)
    private void oneslot$noTaking(Player player, CallbackInfoReturnable<Boolean> cir) {
        if (SlotRules.isLocked((Slot) (Object) this)) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "isHighlightable", at = @At("HEAD"), cancellable = true)
    private void oneslot$noHighlight(CallbackInfoReturnable<Boolean> cir) {
        if (SlotRules.isLocked((Slot) (Object) this)) {
            cir.setReturnValue(false);
        }
    }
}
