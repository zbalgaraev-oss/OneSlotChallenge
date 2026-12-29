package dev.oneslot.oneslotchallenge;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

/** The single place that decides which personal inventory slots are locked. */
public final class SlotRules {
    public static final int ALLOWED_SLOT = 0;
    private static final int MAIN_AND_HOTBAR_END = 36;

    private SlotRules() {
    }

    /** Creative and spectator players are not restricted. */
    public static boolean appliesTo(Player player) {
        return !player.isCreative() && !player.isSpectator();
    }

    /** Hotbar 2-9 (1..8), main inventory (9..35) and offhand (40). Armor stays usable. */
    public static boolean isLockedIndex(int index) {
        return (index > ALLOWED_SLOT && index < MAIN_AND_HOTBAR_END) || index == Inventory.SLOT_OFFHAND;
    }

    /** True only for slots backed by a restricted player's own inventory, never for containers or grids. */
    public static boolean isLocked(Slot slot) {
        return slot.container instanceof Inventory inventory
                && isLockedIndex(slot.getContainerSlot())
                && appliesTo(inventory.player);
    }

    public static boolean canMerge(ItemStack target, ItemStack source) {
        return !target.isEmpty()
                && target.isStackable()
                && target.getCount() < target.getMaxStackSize()
                && ItemStack.isSameItemSameComponents(target, source);
    }
}
