package com.amethita.sanddimension;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public final class ModItems {
    public static final Item SOLARITE_INGOT = register(ModItemIds.SOLARITE_INGOT);
    public static final Item SOLARITE_NUGGET = register(ModItemIds.SOLARITE_NUGGET);

    private static Item register(ResourceKey<Item> id) {
        Item item = new Item(new Item.Properties().setId(id));
        Registry.register(BuiltInRegistries.ITEM, id, item);
        return item;
    }

    public static void initialize() {}

    private ModItems() {}
}
