package com.amethita.sanddimension;

import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;

public final class ModBlockItemIds {
    public static final BlockItemId SABBIA_COMPATTA = create("sabbia_compatta");
    public static final BlockItemId DESERT_STONE = create("red_stone");
    public static final BlockItemId YELLOW_DESERT_STONE = create("yellow_desert_stone");
    public static final BlockItemId ORANGE_DESERT_STONE = create("orange_desert_stone");

    private static BlockItemId create(String name) {
        Identifier id = SandDimension.id(name);
        return BlockItemId.create(id, id);
    }

    private ModBlockItemIds() {}
}
