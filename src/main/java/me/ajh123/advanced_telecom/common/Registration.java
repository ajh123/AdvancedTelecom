package me.ajh123.advanced_telecom.common;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
//? if <1.19.4 {
/*import dev.architectury.registry.registries.Registry;*/
//?} else
import net.minecraft.core.registries.Registries;
//?}
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import static me.ajh123.advanced_telecom.common.AdvancedTelecomCommon.MOD_ID;

public class Registration {
    //? if <1.19.4 {
    /*
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(MOD_ID, Registry.ITEM_REGISTRY);
    */
    //?} else
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(MOD_ID, Registries.ITEM);
    //?}

    public static ResourceLocation modLoc(String path) {
        //? if <1.21 {
        /*return new ResourceLocation(MOD_ID, path);*/
        //?} else
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
        //?}
    }

    public static final RegistrySupplier<Item> exampleItem = ITEMS.register(modLoc("example_item"), () -> new Item(new Item.Properties()));

    public static void init() {
        ITEMS.register();
    }
}
