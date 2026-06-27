package com.mrmelon54.ArmoredElytra.mixin;

import com.mrmelon54.ArmoredElytra.models.ArmoredElytraTypeProperty;
import net.minecraft.client.renderer.item.properties.select.SelectItemModelProperties;
import net.minecraft.client.renderer.item.properties.select.SelectItemModelProperty;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ExtraCodecs;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Registers our custom "armored_elytra:chestplate_type" select property into the vanilla item-model property
 * registry during its bootstrap, so the item model definitions can reference it.
 */
@Mixin(SelectItemModelProperties.class)
public class MixinSelectItemModelProperties {
    @Shadow
    @Final
    private static ExtraCodecs.LateBoundIdMapper<Identifier, SelectItemModelProperty.Type<?, ?>> ID_MAPPER;

    @Inject(method = "bootstrap", at = @At("TAIL"))
    private static void armored_elytra$registerType(CallbackInfo ci) {
        ID_MAPPER.put(Identifier.fromNamespaceAndPath("armored_elytra", "chestplate_type"), ArmoredElytraTypeProperty.TYPE);
    }
}
