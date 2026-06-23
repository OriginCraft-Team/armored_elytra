package com.mrmelon54.ArmoredElytra;

import net.minecraft.client.Minecraft;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.RegistryOps;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import org.jetbrains.annotations.Nullable;

/**
 * Helpers for reading the custom NBT that the various armored-elytra implementations attach to their items.
 * <p>
 * Before Minecraft 1.20.5 this data lived directly on the item's NBT tag ({@code ItemStack#getTag()} /
 * {@code ItemStack#getTagElement(String)}). Since the data component rework all arbitrary NBT written by
 * datapacks, plugins and commands now lives under the {@code minecraft:custom_data} component, so we read
 * everything from there.
 */
public class NbtUtils {
    /**
     * The client side registry access, needed to deserialize stored {@link ItemStack}s with their components.
     */
    @Nullable
    public static RegistryAccess registryAccess() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.getConnection() != null) return mc.getConnection().registryAccess();
        if (mc.level != null) return mc.level.registryAccess();
        return null;
    }

    /**
     * @return a copy of the item's {@code minecraft:custom_data} compound, or {@code null} when the item has none.
     */
    @Nullable
    public static CompoundTag getCustomData(ItemStack stack) {
        if (stack == null) return null;
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null || data.isEmpty()) return null;
        return data.copyTag();
    }

    /**
     * Reads a named sub-compound out of the item's custom data. Replacement for the old
     * {@code ItemStack#getTagElement(String)}.
     */
    @Nullable
    public static CompoundTag getCustomSubTag(ItemStack stack, String key) {
        CompoundTag root = getCustomData(stack);
        if (root == null) return null;
        CompoundTag sub = root.getCompoundOrEmpty(key);
        return sub.isEmpty() ? null : sub;
    }

    /**
     * Deserializes a stored {@link ItemStack} from a compound, using the new component-aware codec.
     *
     * @return the parsed stack, or {@code null} when it could not be read.
     */
    @Nullable
    public static ItemStack parseItemStack(@Nullable CompoundTag tag) {
        if (tag == null || tag.isEmpty()) return null;
        RegistryAccess access = registryAccess();
        if (access == null) return null;
        RegistryOps<Tag> ops = access.createSerializationContext(NbtOps.INSTANCE);
        return ItemStack.CODEC.parse(ops, tag).result().orElse(null);
    }
}
