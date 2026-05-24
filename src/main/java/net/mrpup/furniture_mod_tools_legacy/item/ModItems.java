package net.mrpup.furniture_mod_tools_legacy.item;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.mrpup.furniture_mod_tools_legacy.MrCrayfishsFurnitureModToolsLegacy;
import net.mrpup.furniture_mod_tools_legacy.item.custom.BreakTool;
import net.mrpup.furniture_mod_tools_legacy.item.custom.MultiTool;
import net.mrpup.furniture_mod_tools_legacy.item.custom.RotationTool;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MrCrayfishsFurnitureModToolsLegacy.MOD_ID);

    public static final RegistryObject<Item> ROTATION_TOOL = ITEMS.register("rotation_tool",
            () -> new RotationTool(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> BREAK_TOOL = ITEMS.register("break_tool",
            ()  -> new BreakTool(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> MULTI_TOOL = ITEMS.register("multi_tool",
            ()  -> new MultiTool(new Item.Properties().stacksTo(1)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
