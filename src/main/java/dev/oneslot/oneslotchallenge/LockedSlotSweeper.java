package dev.oneslot.oneslotchallenge;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;

/**
 * Safety net for everything that writes to the inventory directly (commands, old worlds,
 * dispensers, other mods). An item found in a locked slot is moved to the allowed slot,
 * and whatever does not fit is dropped. Nothing is deleted or copied.
 */
final class LockedSlotSweeper {
    private LockedSlotSweeper() {
    }

    static void sweep(ServerPlayer player) {
        if (!player.isAlive() || !SlotRules.appliesTo(player)) {
            return;
        }

        Inventory inventory = player.getInventory();
        if (inventory.getSelectedSlot() != SlotRules.ALLOWED_SLOT) {
            inventory.setSelectedSlot(SlotRules.ALLOWED_SLOT);
        }

        boolean changed = false;
        for (int index = 0; index <= Inventory.SLOT_OFFHAND; index++) {
            if (!SlotRules.isLockedIndex(index) || inventory.getItem(index).isEmpty()) {
                continue;
            }

            ItemStack stack = inventory.getItem(index);
            inventory.setItem(index, ItemStack.EMPTY);
            moveOrDrop(player, inventory, stack);
            changed = true;
        }

        if (changed) {
            // The offhand is not part of chest menus, so sync the inventory menu as well.
            player.inventoryMenu.broadcastChanges();
            player.containerMenu.broadcastChanges();
        }
    }

    private static void moveOrDrop(ServerPlayer player, Inventory inventory, ItemStack stack) {
        ItemStack allowed = inventory.getItem(SlotRules.ALLOWED_SLOT);
        if (allowed.isEmpty()) {
            inventory.setItem(SlotRules.ALLOWED_SLOT, stack);
            return;
        }

        if (SlotRules.canMerge(allowed, stack)) {
            int moved = Math.min(stack.getCount(), allowed.getMaxStackSize() - allowed.getCount());
            allowed.grow(moved);
            stack.shrink(moved);
        }

        if (!stack.isEmpty()) {
            ItemEntity dropped = player.drop(stack, false);
            if (dropped != null) {
                dropped.setUnlimitedLifetime();
            }
        }
    }
}
