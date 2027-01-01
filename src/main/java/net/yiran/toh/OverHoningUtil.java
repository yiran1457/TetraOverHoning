package net.yiran.toh;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import se.mickelus.tetra.effect.ItemEffect;
import se.mickelus.tetra.items.modular.IModularItem;

public class OverHoningUtil {
    public static ItemEffect Conversion = ItemEffect.get("over_honing:conversion");

    public static int getOverHoning(ItemStack itemStack) {
        return itemStack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getInt(TetraOverHoning.NBT_KEY);
    }

    public static void addOverHoning(ItemStack itemStack, int amount) {
        CustomData.update(DataComponents.CUSTOM_DATA, itemStack, tag ->
                tag.putInt(TetraOverHoning.NBT_KEY, tag.getInt(TetraOverHoning.NBT_KEY) + amount));
    }

    public static double getConversion(ItemStack itemStack) {
        double result = Config.Conversion.get();
        if (itemStack.getItem() instanceof IModularItem item) {
            result += item.getEffectLevel(itemStack, Conversion) / 100d;
        }
        return Math.min(Config.MaxConversion.get(), result);
    }
}
