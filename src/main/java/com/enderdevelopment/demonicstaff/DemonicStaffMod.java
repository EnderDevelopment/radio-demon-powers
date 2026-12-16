package com.enderdevelopment.demonicstaff;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.world.item.Item;

@Mod("demonicstaff")
public final class DemonicStaffMod {
    public static final String MOD_ID = "demonicstaff";
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);
    public static final RegistryObject<Item> RADIO_MICROPHONE_STAFF = ITEMS.register("radio_microphone_staff", () -> new RadioMicrophoneStaff(new Item.Properties().stacksTo(1)));

    public DemonicStaffMod(FMLJavaModLoadingContext context) {
        IEventBus bus = context.getModEventBus();
        ITEMS.register(bus);
    }
}
