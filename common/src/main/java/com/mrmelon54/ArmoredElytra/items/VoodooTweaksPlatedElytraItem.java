package com.mrmelon54.ArmoredElytra.items;


import com.mrmelon54.ArmoredElytra.ChestplateWithElytraItem;
import com.mrmelon54.ArmoredElytra.NbtUtils;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public record VoodooTweaksPlatedElytraItem(ItemStack stack) implements ChestplateWithElytraItem {
    public ItemStack getElytra() {
        return stack.is(Items.ELYTRA) ? stack : null;
    }

    public ItemStack getChestplate() {
        CompoundTag armElyData = NbtUtils.getCustomData(stack);
        if (armElyData == null) return null;

        String plate = armElyData.getStringOr("Plate", "");
        Item chestplateType;
        switch (plate) {
            case "netherite" -> chestplateType = Items.NETHERITE_CHESTPLATE;
            case "diamond" -> chestplateType = Items.DIAMOND_CHESTPLATE;
            case "golden" -> chestplateType = Items.GOLDEN_CHESTPLATE;
            case "iron" -> chestplateType = Items.IRON_CHESTPLATE;
            case "chainmail" -> chestplateType = Items.CHAINMAIL_CHESTPLATE;
            case "leather" -> chestplateType = Items.LEATHER_CHESTPLATE;
            default -> {
                return null;
            }
        }

        // If the original chestplate is stored verbatim, restore it so enchantments / dye carry over.
        CompoundTag originalChestplate = armElyData.getCompoundOrEmpty("OriginalChestplate");
        if (!originalChestplate.isEmpty()) {
            ItemStack restored = NbtUtils.parseItemStack(originalChestplate);
            if (restored != null && !restored.isEmpty() && restored.is(chestplateType)) return restored;
        }
        return new ItemStack(chestplateType);
    }
}
