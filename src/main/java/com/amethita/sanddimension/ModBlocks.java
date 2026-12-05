package com.amethita.sanddimension;

import java.util.function.Function;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SandBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class ModBlocks {
    public static final Block SABBIA_COMPATTA = register(
            ModBlockItemIds.SABBIA_COMPATTA,
            properties -> new SandBlock(new ColorRGBA(0xFFD8C18A), properties),
            BlockBehaviour.Properties.of().strength(0.8F).sound(SoundType.SAND)
    );

    public static final Block DESERT_STONE = register(
            ModBlockItemIds.DESERT_STONE,
            Block::new,
            BlockBehaviour.Properties.of().strength(1.5F, 6.0F).sound(SoundType.STONE)
    );

    public static final Block YELLOW_DESERT_STONE = register(
            ModBlockItemIds.YELLOW_DESERT_STONE,
            Block::new,
            BlockBehaviour.Properties.of().strength(1.5F, 6.0F).sound(SoundType.STONE)
    );

    public static final Block ORANGE_DESERT_STONE = register(
            ModBlockItemIds.ORANGE_DESERT_STONE,
            Block::new,
            BlockBehaviour.Properties.of().strength(1.5F, 6.0F).sound(SoundType.STONE)
    );

    private static Block register(BlockItemId id,
            Function<BlockBehaviour.Properties, Block> blockFactory,
            BlockBehaviour.Properties properties) {
        Block block = blockFactory.apply(properties.setId(id.block()));
        Registry.register(BuiltInRegistries.BLOCK, id.block(), block);

        BlockItem item = new BlockItem(block,
                new Item.Properties().useBlockDescriptionPrefix().setId(id.item()));
        Registry.register(BuiltInRegistries.ITEM, id.item(), item);
        return block;
    }

    public static void initialize() {
        ModCreativeTabs.initialize();
    }

    private ModBlocks() {}
}
