//? if >=26.4 {
/*package dev.tazer.clutternomore.mixin.client;

import com.llamalad7.mixinextras.sugar.Local;
import dev.tazer.clutternomore.client.ClutterNoMoreClient;
import dev.tazer.clutternomore.client.RenderHelper;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SlotWidget.class)
public class SlotWidgetMixin {

    @Shadow
    @Final
    private Slot slot;

    @Inject(method = "extractWidgetRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;itemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V"))
    private void cnm$shapeIndicator(GuiGraphics graphics, CallbackInfo ci, @Local(name = "itemX") int itemX, @Local(name = "itemY") int itemY) {
        if (ClutterNoMoreClient.isCreativeTabSlot(slot)) {
            RenderHelper.shapeBadge(graphics, slot.getItem(), itemX, itemY);
        }
    }
}
*///?}