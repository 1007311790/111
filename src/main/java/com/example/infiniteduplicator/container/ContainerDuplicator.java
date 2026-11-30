package com.example.infiniteduplicator.container;

import com.example.infiniteduplicator.tile.TileEntityDuplicator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerDuplicator extends Container {
    private final TileEntityDuplicator tile;
    private final IInventory output = new InventoryBasic("Infinite output", false, 1);
    private static final int OUTPUT_SLOT = 1;

    public ContainerDuplicator(InventoryPlayer playerInventory, TileEntityDuplicator tile) {
        this.tile = tile;
        addSlotToContainer(new Slot(tile, 0, 44, 35));
        addSlotToContainer(new InfiniteOutputSlot(output, 0, 116, 35));

        for (int row = 0; row < 3; row++)
            for (int col = 0; col < 9; col++)
                addSlotToContainer(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
        for (int col = 0; col < 9; col++)
            addSlotToContainer(new Slot(playerInventory, col, 8 + col * 18, 142));
        refreshOutput();
    }

    private void refreshOutput() {
        ItemStack source = tile.getStackInSlot(0);
        if (source.isEmpty()) {
            output.setInventorySlotContents(0, ItemStack.EMPTY);
        } else {
            ItemStack generated = source.copy();
            generated.setCount(generated.getMaxStackSize());
            output.setInventorySlotContents(0, generated);
        }
    }

    @Override public void detectAndSendChanges() {
        refreshOutput();
        super.detectAndSendChanges();
    }

    @Override public boolean canInteractWith(EntityPlayer playerIn) { return tile.isUsableByPlayer(playerIn); }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer playerIn, int index) {
        if (index == OUTPUT_SLOT) {
            ItemStack source = tile.getStackInSlot(0);
            if (source.isEmpty()) return ItemStack.EMPTY;

            // A shift-click performs one transfer operation, capped at one full stack.
            ItemStack original = source.copy();
            ItemStack moving = source.copy();
            moving.setCount(source.getMaxStackSize());

            if (!mergeItemStack(moving, 2, 38, true)) return ItemStack.EMPTY;
            return original;
        }
        if (index == 0) {
            ItemStack inSlot = inventorySlots.get(index).getStack();
            if (inSlot.isEmpty()) return ItemStack.EMPTY;
            ItemStack copy = inSlot.copy();
            if (!mergeItemStack(inSlot, 2, 38, false)) return ItemStack.EMPTY;
            if (inSlot.isEmpty()) inventorySlots.get(index).putStack(ItemStack.EMPTY);
            else inventorySlots.get(index).onSlotChanged();
            return copy;
        }
        return ItemStack.EMPTY;
    }

    private static class InfiniteOutputSlot extends Slot {
        InfiniteOutputSlot(IInventory inventory, int index, int x, int y) { super(inventory, index, x, y); }
        @Override public boolean isItemValid(ItemStack stack) { return false; }
        @Override public ItemStack decrStackSize(int amount) {
            ItemStack stack = getStack();
            if (stack.isEmpty() || amount <= 0) return ItemStack.EMPTY;
            ItemStack copy = stack.copy();
            copy.setCount(Math.min(amount, stack.getMaxStackSize()));
            return copy;
        }
        @Override public void putStack(ItemStack stack) { }
        @Override public void onSlotChanged() { }
        @Override public ItemStack onTake(EntityPlayer player, ItemStack stack) { return stack; }
    }
}
