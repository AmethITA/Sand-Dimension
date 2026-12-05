package com.amethita.sanddimension.mixin;

import com.amethita.sanddimension.ModBlocks;
import net.minecraft.world.entity.item.FallingBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(FallingBlockEntity.class)
public abstract class CompactSandGravityMixin {
    @ModifyConstant(method = "getDefaultGravity", constant = @Constant(doubleValue = 0.04))
    private double sandDimension$slightlyFasterGravity(double gravity) {
        FallingBlockEntity entity = (FallingBlockEntity) (Object) this;
        return entity.getBlockState().is(ModBlocks.SABBIA_COMPATTA) ? 0.045 : gravity;
    }
}