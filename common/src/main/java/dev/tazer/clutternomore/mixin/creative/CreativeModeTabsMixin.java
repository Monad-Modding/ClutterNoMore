package dev.tazer.clutternomore.mixin.creative;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.tazer.clutternomore.shape.ShapeMap;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

@Mixin(CreativeModeTabs.class)
public class CreativeModeTabsMixin {

    @WrapOperation(method = "*", at = @At(value = "INVOKE", target = "Ljava/util/Set;addAll(Ljava/util/Collection;)Z"))
    private static boolean cnm$skipShapesInSearch(Set<ItemStack> search, Collection<ItemStack> items, Operation<Boolean> original) {
        List<ItemStack> parents = new ArrayList<>(items);
        parents.removeIf(ShapeMap::isShape);
        return original.call(search, parents);
    }
}
