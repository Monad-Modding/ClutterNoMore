package dev.tazer.clutternomore.mixin.client;

import dev.tazer.clutternomore.client.ClutterNoMoreClient;
import dev.tazer.clutternomore.shape.ShapeMap;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//? if >=26.4 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.components.Tooltip;
*///?}

import java.util.List;

@Mixin(CreativeModeInventoryScreen.class)
public class CreativeModeInventoryScreenMixin {

    //? if >=26.4 {
    /*@WrapOperation(method = "lambda$new$4", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/Tooltip;createForItem(Ljava/util/List;Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/client/gui/components/Tooltip;"))
    private Tooltip cnm$insertHint(List<Component> tooltip, ItemStack stack, Operation<Tooltip> original) {
        if (!ClutterNoMoreClient.CONFIG.detailedTooltips.value() || !ShapeMap.contains(stack.getItem())) return original.call(tooltip, stack);
        if (tooltip != null && !tooltip.isEmpty()) {
            tooltip.add(1, ClutterNoMoreClient.getHint());
        }
        return original.call(tooltip, stack);
    }
    *///?} else {
    @Inject(method = "getTooltipFromContainerItem", at = @At("RETURN"))
    private void cnm$insertHint(ItemStack stack, CallbackInfoReturnable<List<Component>> cir) {
        if (!ClutterNoMoreClient.CONFIG.detailedTooltips.value() || !ShapeMap.contains(stack.getItem())) return;
        List<Component> tooltip = cir.getReturnValue();
        if (tooltip != null && !tooltip.isEmpty()) {
            tooltip.add(1, ClutterNoMoreClient.getHint());
        }
    }
    //?}
}
