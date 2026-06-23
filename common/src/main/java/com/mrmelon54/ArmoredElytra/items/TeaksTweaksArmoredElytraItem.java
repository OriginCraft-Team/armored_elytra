package com.mrmelon54.ArmoredElytra.items;

import com.mrmelon54.ArmoredElytra.ChestplateWithElytraItem;
import com.mrmelon54.ArmoredElytra.NbtUtils;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtAccounter;
import net.minecraft.nbt.NbtIo;
import net.minecraft.world.item.ItemStack;

import java.io.ByteArrayInputStream;
import java.io.IOException;

public record TeaksTweaksArmoredElytraItem(ItemStack stack) implements ChestplateWithElytraItem {
    @Override
    public ItemStack getElytra() {
        return stack;
    }

    @Override
    public ItemStack getChestplate() {
        CompoundTag stackTag = NbtUtils.getCustomData(stack);
        if (stackTag == null) return null;
        CompoundTag pbv = stackTag.getCompoundOrEmpty("PublicBukkitValues");
        if (pbv.isEmpty()) return null;

        if (!pbv.contains("teakstweaks:armored_elytra")) return null;
        byte[] byteArray = pbv.getByteArray("teakstweaks:chestplate_storage").orElse(null);
        if (byteArray == null) return null;
        try {
            CompoundTag t = NbtIo.readCompressed(new ByteArrayInputStream(byteArray), NbtAccounter.unlimitedHeap());
            return NbtUtils.parseItemStack(t);
        } catch (IOException e) {
            return null;
        }
    }
}
