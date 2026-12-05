package com.amethita.sanddimension;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
public final class ModItemIds {
 public static final ResourceKey<Item> SOLARITE_INGOT=create("solarite_ingot");
 public static final ResourceKey<Item> SOLARITE_NUGGET=create("solarite_nugget");
 public static final ResourceKey<Item> SOLARITE_UPGRADE_SMITHING_TEMPLATE=create("solarite_upgrade_smithing_template");
 public static final ResourceKey<Item> SOLARITE_HELMET=create("solarite_helmet");
 public static final ResourceKey<Item> SOLARITE_CHESTPLATE=create("solarite_chestplate");
 public static final ResourceKey<Item> SOLARITE_LEGGINGS=create("solarite_leggings");
 public static final ResourceKey<Item> SOLARITE_BOOTS=create("solarite_boots");
 public static final ResourceKey<Item> SOLARITE_SWORD=create("solarite_sword");
 public static final ResourceKey<Item> SOLARITE_PICKAXE=create("solarite_pickaxe");
 public static final ResourceKey<Item> SOLARITE_AXE=create("solarite_axe");
 public static final ResourceKey<Item> SOLARITE_SHOVEL=create("solarite_shovel");
 public static final ResourceKey<Item> SOLARITE_HOE=create("solarite_hoe");
 public static final ResourceKey<Item> SOLARITE_SPEAR=create("solarite_spear");
 private static ResourceKey<Item> create(String name){return ResourceKey.create(Registries.ITEM,SandDimension.id(name));}
 private ModItemIds(){}
}
