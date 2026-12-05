package com.amethita.sanddimension;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
public final class ModCreativeTabs {
 public static final ResourceKey<CreativeModeTab> SAND_DIMENSION_KEY=ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(),SandDimension.id("sand_dimension"));
 public static final CreativeModeTab SAND_DIMENSION=FabricCreativeModeTab.builder().title(Component.translatable("itemGroup.sand_dimension.sand_dimension")).icon(()->new ItemStack(ModBlocks.SABBIA_COMPATTA)).displayItems((params,output)->{
  output.accept(ModBlocks.SABBIA_COMPATTA);output.accept(ModBlocks.DESERT_STONE);output.accept(ModBlocks.YELLOW_DESERT_STONE);output.accept(ModBlocks.ORANGE_DESERT_STONE);
  output.accept(ModItems.SOLARITE_INGOT);output.accept(ModItems.SOLARITE_NUGGET);output.accept(ModItems.SOLARITE_UPGRADE_SMITHING_TEMPLATE);
  output.accept(ModItems.SOLARITE_HELMET);output.accept(ModItems.SOLARITE_CHESTPLATE);output.accept(ModItems.SOLARITE_LEGGINGS);output.accept(ModItems.SOLARITE_BOOTS);
  output.accept(ModItems.SOLARITE_SWORD);output.accept(ModItems.SOLARITE_PICKAXE);output.accept(ModItems.SOLARITE_AXE);output.accept(ModItems.SOLARITE_SHOVEL);output.accept(ModItems.SOLARITE_HOE);output.accept(ModItems.SOLARITE_SPEAR);
 }).build();
 public static void initialize(){Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,SAND_DIMENSION_KEY,SAND_DIMENSION);}
 private ModCreativeTabs(){}
}
