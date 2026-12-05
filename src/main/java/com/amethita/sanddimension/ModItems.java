package com.amethita.sanddimension;

import java.util.List;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SmithingTemplateItem;

public final class ModItems {
    public static final Item SOLARITE_INGOT = register(ModItemIds.SOLARITE_INGOT);
    public static final Item SOLARITE_NUGGET = register(ModItemIds.SOLARITE_NUGGET);
    public static final Item SOLARITE_UPGRADE_SMITHING_TEMPLATE = registerTemplate();

    private static Item register(ResourceKey<Item> id) {
        Item item = new Item(new Item.Properties().setId(id));
        Registry.register(BuiltInRegistries.ITEM, id, item);
        return item;
    }

    private static Item registerTemplate() {
        ResourceKey<Item> id = ModItemIds.SOLARITE_UPGRADE_SMITHING_TEMPLATE;
        Item item = new SmithingTemplateItem(
                Component.translatable("item.sand_dimension.solarite_upgrade_smithing_template.applies_to"),
                Component.translatable("item.sand_dimension.solarite_upgrade_smithing_template.ingredients"),
                Component.translatable("item.sand_dimension.solarite_upgrade_smithing_template.base_slot_description"),
                Component.translatable("item.sand_dimension.solarite_upgrade_smithing_template.additions_slot_description"),
                List.of(
                        Identifier.withDefaultNamespace("container/slot/helmet"),
                        Identifier.withDefaultNamespace("container/slot/sword"),
                        Identifier.withDefaultNamespace("container/slot/chestplate"),
                        Identifier.withDefaultNamespace("container/slot/pickaxe"),
                        Identifier.withDefaultNamespace("container/slot/leggings"),
                        Identifier.withDefaultNamespace("container/slot/axe"),
                        Identifier.withDefaultNamespace("container/slot/boots"),
                        Identifier.withDefaultNamespace("container/slot/hoe"),
                        Identifier.withDefaultNamespace("container/slot/shovel"),
                        Identifier.withDefaultNamespace("container/slot/nautilus_armor"),
                        Identifier.withDefaultNamespace("container/slot/spear")
                ),
                List.of(Identifier.withDefaultNamespace("container/slot/ingot")),
                new Item.Properties().setId(id)
        );
        Registry.register(BuiltInRegistries.ITEM, id, item);
        return item;
    }

    public static void initialize() {}

    private ModItems() {}
}
