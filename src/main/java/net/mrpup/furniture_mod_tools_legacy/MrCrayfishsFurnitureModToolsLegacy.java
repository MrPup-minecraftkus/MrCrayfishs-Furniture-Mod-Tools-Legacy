package net.mrpup.furniture_mod_tools_legacy;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.mrpup.furniture_mod_tools_legacy.item.ModCreativeModTab;
import net.mrpup.furniture_mod_tools_legacy.item.ModItems;


@Mod(MrCrayfishsFurnitureModToolsLegacy.MOD_ID)
public class MrCrayfishsFurnitureModToolsLegacy {

    public static final String MOD_ID = "furniture_mod_tools_legacy";

    public MrCrayfishsFurnitureModToolsLegacy() {

        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        modEventBus.addListener(this::commonSetup);

        ModItems.register(modEventBus);
        ModCreativeModTab.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);
    }


    private void commonSetup(final FMLCommonSetupEvent event) {

    }

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {

        }
    }
}
