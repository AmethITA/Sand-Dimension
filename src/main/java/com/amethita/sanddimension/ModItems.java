package com.amethita.sanddimension;
import java.util.List;
import java.util.function.UnaryOperator;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SmithingTemplateItem;
import net.minecraft.world.item.equipment.ArmorType;
public final class ModItems {
 public static final Item SOLARITE_INGOT=register(ModItemIds.SOLARITE_INGOT);
 public static final Item SOLARITE_NUGGET=register(ModItemIds.SOLARITE_NUGGET);
 public static final Item SOLARITE_UPGRADE_SMITHING_TEMPLATE=registerTemplate();
 public static final Item SOLARITE_HELMET=register(ModItemIds.SOLARITE_HELMET,p->p.humanoidArmor(ModMaterials.SOLARITE_ARMOR,ArmorType.HELMET).fireResistant());
 public static final Item SOLARITE_CHESTPLATE=register(ModItemIds.SOLARITE_CHESTPLATE,p->p.humanoidArmor(ModMaterials.SOLARITE_ARMOR,ArmorType.CHESTPLATE).fireResistant());
 public static final Item SOLARITE_LEGGINGS=register(ModItemIds.SOLARITE_LEGGINGS,p->p.humanoidArmor(ModMaterials.SOLARITE_ARMOR,ArmorType.LEGGINGS).fireResistant());
 public static final Item SOLARITE_BOOTS=register(ModItemIds.SOLARITE_BOOTS,p->p.humanoidArmor(ModMaterials.SOLARITE_ARMOR,ArmorType.BOOTS).fireResistant());
 public static final Item SOLARITE_SWORD=register(ModItemIds.SOLARITE_SWORD,p->p.sword(ModMaterials.SOLARITE_TOOL,3.0f,-2.4f).fireResistant());
 public static final Item SOLARITE_PICKAXE=register(ModItemIds.SOLARITE_PICKAXE,p->p.pickaxe(ModMaterials.SOLARITE_TOOL,1.0f,-2.8f).fireResistant());
 public static final Item SOLARITE_AXE=register(ModItemIds.SOLARITE_AXE,p->p.axe(ModMaterials.SOLARITE_TOOL,5.0f,-3.0f).fireResistant());
 public static final Item SOLARITE_SHOVEL=register(ModItemIds.SOLARITE_SHOVEL,p->p.shovel(ModMaterials.SOLARITE_TOOL,1.5f,-3.0f).fireResistant());
 public static final Item SOLARITE_HOE=register(ModItemIds.SOLARITE_HOE,p->p.hoe(ModMaterials.SOLARITE_TOOL,-4.0f,0.0f).fireResistant());
 public static final Item SOLARITE_SPEAR=register(ModItemIds.SOLARITE_SPEAR,p->p.spear(ModMaterials.SOLARITE_TOOL,2.8f,0.3f,1.4f,1.1f,2.0f,1.1f,0.15f,0.25f,0.45f).fireResistant());
 private static Item register(ResourceKey<Item> id){return register(id,p->p);}
 private static Item register(ResourceKey<Item> id,UnaryOperator<Item.Properties> settings){Item item=new Item(settings.apply(new Item.Properties().setId(id)));Registry.register(BuiltInRegistries.ITEM,id,item);return item;}
 private static Item registerTemplate(){
  ResourceKey<Item> id=ModItemIds.SOLARITE_UPGRADE_SMITHING_TEMPLATE;
  Item item=new SmithingTemplateItem(
   Component.translatable("item.sand_dimension.solarite_upgrade_smithing_template.applies_to"),
   Component.translatable("item.sand_dimension.solarite_upgrade_smithing_template.ingredients"),
   Component.translatable("item.sand_dimension.solarite_upgrade_smithing_template.base_slot_description"),
   Component.translatable("item.sand_dimension.solarite_upgrade_smithing_template.additions_slot_description"),
   List.of(Identifier.withDefaultNamespace("container/slot/helmet"),Identifier.withDefaultNamespace("container/slot/sword"),Identifier.withDefaultNamespace("container/slot/chestplate"),Identifier.withDefaultNamespace("container/slot/pickaxe"),Identifier.withDefaultNamespace("container/slot/leggings"),Identifier.withDefaultNamespace("container/slot/axe"),Identifier.withDefaultNamespace("container/slot/boots"),Identifier.withDefaultNamespace("container/slot/hoe"),Identifier.withDefaultNamespace("container/slot/shovel"),Identifier.withDefaultNamespace("container/slot/spear")),
   List.of(Identifier.withDefaultNamespace("container/slot/ingot")),new Item.Properties().setId(id));
  Registry.register(BuiltInRegistries.ITEM,id,item);return item;
 }
 public static void initialize(){}
 private ModItems(){}
}
