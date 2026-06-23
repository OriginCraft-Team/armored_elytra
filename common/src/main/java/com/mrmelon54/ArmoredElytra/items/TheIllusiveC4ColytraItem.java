package com.mrmelon54.ArmoredElytra.items;


import com.mrmelon54.ArmoredElytra.ChestplateWithElytraItem;
import com.mrmelon54.ArmoredElytra.NbtUtils;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

public record TheIllusiveC4ColytraItem(ItemStack stack) implements ChestplateWithElytraItem {
    private static final String COLYTRA_TAG = "colytra:ElytraUpgrade";

    public ItemStack getElytra() {
        CompoundTag elytraUpgrade = NbtUtils.getCustomSubTag(stack, COLYTRA_TAG);
        if (elytraUpgrade == null) return null;
        return NbtUtils.parseItemStack(elytraUpgrade);
    }

    public ItemStack getChestplate() {
        return stack;
    }
}
