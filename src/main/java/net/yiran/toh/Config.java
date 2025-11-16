package net.yiran.toh;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TetraOverHoning.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.ConfigValue<Double> Conversion;
    public static final ForgeConfigSpec.ConfigValue<Double> MaxConversion;

    static {
        Conversion = BUILDER
                .comment("过量打磨转换为打磨值的默认转换率")
                .comment("Default conversion rate for converting excess polish to polish value")
                .define("OverHoning default conversion rate", 0.7);
        MaxConversion = BUILDER
                .comment("过量打磨的最大转化率，可以通过添加\"over_honing:conversion\"的effect提高转化率")
                .comment("The maximum conversion rate of over-honing can be increased by adding the effect of \"over_honing:conversion\"")
                .define("OverHoning max conversion rate", 1d);
        SPEC = BUILDER.build();
    }

}
