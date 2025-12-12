package com.example.examplemod;

import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.items.ComponentItemHandler;
import net.neoforged.neoforge.items.ItemHandlerCopySlot;
import net.neoforged.neoforge.items.SlotItemHandler;
import net.neoforged.neoforge.items.wrapper.InvWrapper;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class ExampleMenu extends AbstractContainerMenu {
    
    protected ExampleMenu(int containerId, Inventory inventory, Player player) {
        super(ExampleMod.MENU.get(), containerId);
        
        ComponentItemHandler handler = (ComponentItemHandler) player.getItemInHand(InteractionHand.MAIN_HAND).getCapability(Capabilities.ItemHandler.ITEM);
        
        // Player Inventory
        for (int inv = 0; inv < 3; inv++) {
            for (int j1 = 0; j1 < 9; j1++) {
                this.addSlot(new SlotItemHandler(new InvWrapper(inventory), j1 + inv * 9 + 9, 8 + j1 * 18, 103 + inv * 18 + (-3 * 18)));
            }
        }
        
        // Hotbar
        for (int hotbar = 0; hotbar < 9; hotbar++) {
            this.addSlot(new SlotItemHandler(new InvWrapper(inventory), hotbar, 8 + hotbar * 18, 161 + (-3 * 18)));
        }
        
        // Inventory
        for (int k = 0; k < 9; k++) {
            this.addSlot(new ItemHandlerCopySlot(handler, k, 8 + k * 18, 18));
        }
    }
    
    /**
     * Copy of {@link ChestMenu#quickMoveStack(Player, int)}
     */
    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot.hasItem()) {
            ItemStack itemstack1 = slot.getItem();
            itemstack = itemstack1.copy();
            if (index < 9) {
                if (!this.moveItemStackTo(itemstack1, 9, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (!this.moveItemStackTo(itemstack1, 0, 9, false)) {
                return ItemStack.EMPTY;
            }
            
            if (itemstack1.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }
        
        return itemstack;
    }
    
    @Override
    public boolean stillValid(Player player) {
        return !player.isSpectator();
    }
}
