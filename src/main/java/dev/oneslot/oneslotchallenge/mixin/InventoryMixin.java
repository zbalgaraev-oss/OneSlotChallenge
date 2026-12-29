package dev.oneslot.oneslotchallenge.mixin;

import dev.oneslot.oneslotchallenge.SlotRules;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Pickup, crafting returns and hotbar selection. */
@Mixin(Inventory.class)
public abstract class InventoryMixin {
    @Shadow
    @Final
    public Player player;

    @Inject(method = "getFreeSlot", at = @At("HEAD"), cancellable = true)
    private void oneslot$onlyFirstSlotIsFree(CallbackInfoReturnable<Integer> cir) {
        if (SlotRules.appliesTo(player)) {
            Inventory self = (Inventory) (Object) this;
            cir.setReturnValue(self.getItem(SlotRules.ALLOWED_SLOT).isEmpty() ? SlotRules.ALLOWED_SLOT : -1);
        }
    }

    @Inject(method = "getSlotWithRemainingSpace", at = @At("HEAD"), cancellable = true)
    private void oneslot$onlyFirstSlotStacks(ItemStack stack, CallbackInfoReturnable<Integer> cir) {
        if (SlotRules.appliesTo(player)) {
            Inventory self = (Inventory) (Object) this;
            boolean fits = SlotRules.canMerge(self.getItem(SlotRules.ALLOWED_SLOT), stack);
            cir.setReturnValue(fits ? SlotRules.ALLOWED_SLOT : -1);
        }
    }

    @Inject(method = "add(ILnet/minecraft/world/item/ItemStack;)Z", at = @At("HEAD"), cancellable = true)
    private void oneslot$rejectLockedTarget(int slot, ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (SlotRules.isLockedIndex(slot) && SlotRules.appliesTo(player)) {
            cir.setReturnValue(false);
        }
    }

    @ModifyVariable(method = "setSelectedSlot", at = @At("HEAD"), argsOnly = true)
    private int oneslot$keepFirstSlotSelected(int selected) {
        return SlotRules.appliesTo(player) ? SlotRules.ALLOWED_SLOT : selected;
    }
}
