package com.mrmelon54.ArmoredElytra;

import com.mrmelon54.ArmoredElytra.items.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.DyedItemColor;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.Function;

public interface ChestplateWithElytraItem {
    List<Function<ItemStack, @NotNull ChestplateWithElytraItem>> decodeItemStack = List.of(
            VanillaTweaksArmoredElytraItem::new,
            VoodooTweaksPlatedElytraItem::new,
            TheIllusiveC4ColytraItem::new,
            Pim16aap2SpigotArmoredElytraItem::new,
            ValorlessHavenElytraItem::new,
            TeaksTweaksArmoredElytraItem::new
    );

    static ChestplateWithElytraItem fromItemStack(ItemStack stack) {
        for (Function<ItemStack, @NotNull ChestplateWithElytraItem> i : decodeItemStack) {
            ChestplateWithElytraItem item = i.apply(stack);
            if (item.isArmoredElytra()) return item;
        }
        return null;
    }

    default boolean isArmoredElytra() {
        ItemStack elytra = getElytra();
        ItemStack chestplate = getChestplate();
        return elytra != null && !elytra.isEmpty() && elytra.is(Items.ELYTRA) && chestplate != null && !chestplate.isEmpty() && InternalArrays.isItemChestplate(chestplate.getItem());
    }

    default int getLeatherChestplateColor() {
        ItemStack leatherChestplate = getChestplate();
        if (leatherChestplate == null || leatherChestplate.getItem() != Items.LEATHER_CHESTPLATE) return -1;
        return DyedItemColor.getOrDefault(leatherChestplate, ArmoredElytra.DEFAULT_LEATHER_COLOR);
    }

    ItemStack getElytra();

    ItemStack getChestplate();
}
