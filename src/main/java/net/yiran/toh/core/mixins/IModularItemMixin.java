package net.yiran.toh.core.mixins;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.yiran.toh.core.IIModularItem;
import org.spongepowered.asm.mixin.Mixin;
import se.mickelus.tetra.items.modular.IModularItem;

import javax.annotation.Nullable;
import java.util.List;

@Mixin(value = IModularItem.class, remap = false)
public interface IModularItemMixin extends IIModularItem {
    default void tickHoningProgression(LivingEntity entity, ItemStack itemStack, int multiplier) {
        tickHoningProgressionWrapper(entity, itemStack, multiplier);
    }
    @OnlyIn(Dist.CLIENT)
    default List<Component> getTooltip(ItemStack itemStack, @Nullable Level world, TooltipFlag advanced) {
        return getTooltipWrapper(itemStack, world, advanced);
    }
}
