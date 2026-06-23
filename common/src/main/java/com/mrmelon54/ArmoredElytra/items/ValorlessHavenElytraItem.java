package com.mrmelon54.ArmoredElytra.items;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.mrmelon54.ArmoredElytra.ArmoredElytra;
import com.mrmelon54.ArmoredElytra.ChestplateWithElytraItem;
import com.mrmelon54.ArmoredElytra.NbtUtils;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.DyedItemColor;

import java.awt.*;

public record ValorlessHavenElytraItem(ItemStack stack) implements ChestplateWithElytraItem {
    public ItemStack getElytra() {
        return stack;
    }

    public ItemStack getChestplate() {
        CompoundTag elytraTag = NbtUtils.getCustomData(getElytra());
        if (elytraTag == null) return null;
        ItemStack chestplate = null;
        switch (elytraTag.getStringOr("elytra-chestplate-type", "")) {
            case "LEATHER_CHESTPLATE" -> {
                chestplate = Items.LEATHER_CHESTPLATE.getDefaultInstance();
                String meta = elytraTag.getStringOr("elytra-chestplate-meta", "");
                JsonObject chestplateData = meta.isEmpty() ? null : new Gson().fromJson(meta, JsonObject.class);
                // Chestplate has a saved color
                if (chestplateData != null && chestplateData.has("color")) {
                    int color = new Color(
                            chestplateData.get("color").getAsJsonObject().get("RED").getAsInt(),
                            chestplateData.get("color").getAsJsonObject().get("GREEN").getAsInt(),
                            chestplateData.get("color").getAsJsonObject().get("BLUE").getAsInt()
                    ).getRGB();
                    // Color is not the default color
                    if (color != ArmoredElytra.DEFAULT_LEATHER_COLOR) {
                        chestplate.set(DataComponents.DYED_COLOR, new DyedItemColor(color));
                    }
                }
            }
            case "CHAINMAIL_CHESTPLATE" -> chestplate = Items.CHAINMAIL_CHESTPLATE.getDefaultInstance();
            case "IRON_CHESTPLATE" -> chestplate = Items.IRON_CHESTPLATE.getDefaultInstance();
            case "GOLDEN_CHESTPLATE" -> chestplate = Items.GOLDEN_CHESTPLATE.getDefaultInstance();
            case "DIAMOND_CHESTPLATE" -> chestplate = Items.DIAMOND_CHESTPLATE.getDefaultInstance();
            case "NETHERITE_CHESTPLATE" -> chestplate = Items.NETHERITE_CHESTPLATE.getDefaultInstance();
        }
        return chestplate;
    }
}
