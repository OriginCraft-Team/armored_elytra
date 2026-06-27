package com.mrmelon54.ArmoredElytra.models;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mrmelon54.ArmoredElytra.ChestplateWithElytraItem;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.select.SelectItemModelProperty;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.Nullable;

/**
 * Custom item-model "select" property (1.21.4+ item model definition system) that reports which chestplate is
 * embedded in an armored elytra. The {@code assets/minecraft/items/*.json} definitions switch to the matching
 * {@code armored_elytra:item/*_armored_elytra} model based on the returned key.
 */
public class ArmoredElytraTypeProperty implements SelectItemModelProperty<String> {
    public static final Type<ArmoredElytraTypeProperty, String> TYPE =
            Type.create(MapCodec.unit(new ArmoredElytraTypeProperty()), Codec.STRING);

    @Nullable
    @Override
    public String get(ItemStack stack, @Nullable ClientLevel clientLevel, @Nullable LivingEntity livingEntity, int i, ItemDisplayContext itemDisplayContext) {
        if (stack == null || stack.isEmpty()) return null;
        ChestplateWithElytraItem item = ChestplateWithElytraItem.fromItemStack(stack);
        if (item == null || !item.isArmoredElytra()) return null;
        ItemStack chestplate = item.getChestplate();
        if (chestplate == null || chestplate.isEmpty()) return null;
        return keyFor(chestplate.getItem());
    }

    @Nullable
    private static String keyFor(Item chestplate) {
        if (chestplate == Items.NETHERITE_CHESTPLATE) return "netherite";
        if (chestplate == Items.DIAMOND_CHESTPLATE) return "diamond";
        if (chestplate == Items.GOLDEN_CHESTPLATE) return "golden";
        if (chestplate == Items.IRON_CHESTPLATE) return "iron";
        if (chestplate == Items.CHAINMAIL_CHESTPLATE) return "chainmail";
        if (chestplate == Items.LEATHER_CHESTPLATE) return "leather";
        return null;
    }

    @Override
    public Codec<String> valueCodec() {
        return Codec.STRING;
    }

    @Override
    public Type<ArmoredElytraTypeProperty, String> type() {
        return TYPE;
    }
}
