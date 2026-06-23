package com.mrmelon54.ArmoredElytra;

import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class ArmoredElytra {
    public static final String MOD_ID = "armored_elytra";
    public static final int DEFAULT_LEATHER_COLOR = 10511680;

    public static void init() {
        // When hovering an armored elytra, append the embedded chestplate's tooltip lines.
        ItemTooltipCallback.EVENT.register((stack, context, flag, lines) -> {
            ChestplateWithElytraItem item = ChestplateWithElytraItem.fromItemStack(stack);
            if (item == null || !item.isArmoredElytra()) return;

            ItemStack chestplateItemStack = item.getChestplate();
            if (chestplateItemStack == null || chestplateItemStack.isEmpty()) return;

            List<Component> tooltipLines = chestplateItemStack.getTooltipLines(context, Minecraft.getInstance().player, flag);
            // Drop the first line (the chestplate's own name) and append the rest.
            if (tooltipLines.size() > 1) lines.addAll(tooltipLines.subList(1, tooltipLines.size()));
        });
    }
}
