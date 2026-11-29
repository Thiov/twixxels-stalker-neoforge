package com.thestalker.registry;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("stalker");

    public static final DeferredItem<Item> STALKER_SPAWN_EGG = ITEMS.registerItem("stalker_spawn_egg",
            properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.STALKER.get())));

    public static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            event.accept(STALKER_SPAWN_EGG);
        }
    }
}
