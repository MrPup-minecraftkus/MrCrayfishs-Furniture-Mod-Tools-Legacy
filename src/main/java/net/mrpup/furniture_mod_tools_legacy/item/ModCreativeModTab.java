package net.mrpup.furniture_mod_tools_legacy.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.mrpup.furniture_mod_tools_legacy.MrCrayfishsFurnitureModToolsLegacy;

public class ModCreativeModTab {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MrCrayfishsFurnitureModToolsLegacy.MOD_ID);

    public static final RegistryObject<CreativeModeTab> FURNITURE_TAB_LEGACY = CREATIVE_MODE_TABS.register("furniture_mod_tools_legacy",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.ROTATION_TOOL.get()))
                    .title(Component.translatable("itemGroup.furniture_mod_tools_legacy"))
                    .displayItems((pParameters, pOutput) -> {

                        pOutput.accept(ModItems.ROTATION_TOOL.get());
                        pOutput.accept(ModItems.BREAK_TOOL.get());
                        pOutput.accept(ModItems.MULTI_TOOL.get());
                    })
                    .build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
