package com.amethita.sanddimension;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public final class ModItemIds {
    public static final ResourceKey<Item> SOLARITE_INGOT = create("solarite_ingot");
    public static final ResourceKey<Item> SOLARITE_NUGGET = create("solarite_nugget");
    public static final ResourceKey<Item> SOLARITE_UPGRADE_SMITHING_TEMPLATE = create("solarite_upgrade_smithing_template");

    private static ResourceKey<Item> create(String name) {
        return ResourceKey.create(Registries.ITEM, SandDimension.id(name));
    }

    private ModItemIds() {}
}
