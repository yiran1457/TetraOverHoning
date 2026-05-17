package net.yiran.toh.core.mixins;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.tetra.modify.wrapper.IModularItemWrapper;
import net.yiran.toh.OverHoningUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import se.mickelus.tetra.items.modular.IModularItem;

import java.util.List;

import static se.mickelus.tetra.items.modular.IModularItem.isHoneable;

@Mixin(value = IModularItemWrapper.class, remap = false)
public class IModularItemWrapperMixin {
    @Inject(method = "tickHoningProgression", at = @At(remap = true, value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getOrCreateTag()Lnet/minecraft/nbt/CompoundTag;"))
    private static void tickHoningProgression(LivingEntity entity, ItemStack itemStack, int multiplier, CallbackInfo ci) {
        if (isHoneable(itemStack)) {
            OverHoningUtil.addOverHoning(itemStack, multiplier);
        }
    }

    @Mixin(value = IModularItemWrapper.Client.class, remap = false)
    public static class Client {
        @Inject(method = "addHoningTooltip", at = @At("RETURN"))
        private static void addOverHoning(IModularItem item, ItemStack itemStack, List<Component> tooltip, CallbackInfo ci) {
            int amount = OverHoningUtil.getOverHoning(itemStack);
            double conversion = OverHoningUtil.getConversion(itemStack);
            int conversionAmount = (int) (amount * conversion);
            if (conversionAmount > 10) {
                tooltip.add(Component.literal(" > ").withStyle(isHoneable(itemStack) ? ChatFormatting.DARK_AQUA : ChatFormatting.AQUA)
                        .append(Component.translatable("tetra.hone.overHoning", amount, conversionAmount, (int) (conversion * 1000) / 10f).withStyle(ChatFormatting.GRAY)));
            }
        }
    }
}
