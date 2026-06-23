package com.mrmelon54.ArmoredElytra.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mrmelon54.ArmoredElytra.ChestplateWithElytraItem;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Renders the embedded chestplate's armor model over the body whenever the player wears an "armored elytra"
 * produced by one of the supported datapacks / plugins.
 * <p>
 * Since the 1.21.9 rendering rework the armor layer pushes its work through {@link SubmitNodeCollector} via
 * {@code submit(...)} and reads the equipped items straight off the {@link HumanoidRenderState}. We hook the
 * tail of that method and submit one extra chest piece using the decoded chestplate stack.
 */
@Mixin(value = HumanoidArmorLayer.class, priority = 999)
public abstract class MixinHumanoidArmorLayer<S extends HumanoidRenderState, M extends HumanoidModel<S>, A extends HumanoidModel<S>> extends RenderLayer<S, M> {
    @Shadow
    protected abstract void renderArmorPiece(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, ItemStack itemStack, EquipmentSlot equipmentSlot, int i, S humanoidRenderState);

    public MixinHumanoidArmorLayer(RenderLayerParent<S, M> renderLayerParent) {
        super(renderLayerParent);
    }

    @Inject(method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/HumanoidRenderState;FF)V", at = @At("TAIL"))
    private void armored_elytra$renderFakeChestplate(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int light, S renderState, float f, float g, CallbackInfo ci) {
        ChestplateWithElytraItem item = ChestplateWithElytraItem.fromItemStack(renderState.chestEquipment);
        if (item == null || !item.isArmoredElytra()) return;

        ItemStack chestplate = item.getChestplate();
        if (chestplate == null || chestplate.isEmpty()) return;

        this.renderArmorPiece(poseStack, submitNodeCollector, chestplate, EquipmentSlot.CHEST, light, renderState);
    }
}
