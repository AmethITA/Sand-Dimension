package com.amethita.sanddimension;
import java.util.Map;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
public final class ModMaterials {
 public static final TagKey<Item> REPAIRS_SOLARITE=TagKey.create(Registries.ITEM,SandDimension.id("repairs_solarite"));
 public static final ToolMaterial SOLARITE_TOOL=new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL,2031,9.0f,4.0f,15,REPAIRS_SOLARITE);
 public static final ResourceKey<EquipmentAsset> SOLARITE_ASSET=ResourceKey.create(EquipmentAssets.ROOT_ID,SandDimension.id("solarite"));
 public static final ArmorMaterial SOLARITE_ARMOR=new ArmorMaterial(37,Map.of(ArmorType.HELMET,3,ArmorType.CHESTPLATE,8,ArmorType.LEGGINGS,6,ArmorType.BOOTS,3,ArmorType.BODY,11),15,SoundEvents.ARMOR_EQUIP_NETHERITE,3.0f,0.1f,REPAIRS_SOLARITE,SOLARITE_ASSET);
 private ModMaterials(){}
}
