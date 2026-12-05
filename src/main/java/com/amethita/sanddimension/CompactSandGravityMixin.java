package com.amethita.sanddimension;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.entity.item.FallingBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FallingBlockEntity.class)
public abstract class CompactSandGravityMixin {
    @ModifyExpressionValue(
            method = "tick",
            at = @At(value = "CONSTANT", args = "doubleValue=-0.04")
    )
    private double sandDimension$slightlyFasterGravity(double gravity) {
        FallingBlockEntity entity = (FallingBlockEntity) (Object) this;
        return entity.getBlockState().is(ModBlocks.SABBIA_COMPATTA) ? -0.045 : gravity;
    }
}
