package net.yiran.toh;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

@SuppressWarnings("removal")
@Mod(TetraOverHoning.MODID)
public class TetraOverHoning {
    public static final String MODID = "tetra_over_honing";
    public static final String NBT_KEY = "over_honing";

    public TetraOverHoning() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        if(FMLEnvironment.dist == Dist.CLIENT){
            modEventBus.register(TetraOverHoningClientHandler.class);
        }
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

}
