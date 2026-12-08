package dev.tazer.clutternomore.mixin.screen;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;
@Mixin(AbstractContainerScreen.class)
public interface AbstractContainerScreenAccessor {

    //? if <26.4 {
    @Accessor("hoveredSlot")
    @Nullable
    Slot cnm$getHoveredSlot();
    //?} else {
    /*@Invoker("getHoveredSlot")
    @Nullable
	net.minecraft.client.gui.components.inventory.SlotWidget cnm$getHoveredSlot();
    *///?}


}
