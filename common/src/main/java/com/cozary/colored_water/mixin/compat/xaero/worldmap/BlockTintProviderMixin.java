package com.cozary.colored_water.mixin.compat.xaero.worldmap;

import com.cozary.colored_water.client.compat.xaero.XaeroColorHelper;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xaero.map.MapProcessor;
import xaero.map.biome.BlockTintProvider;

/**
 * Exposes client level block entities to {@link BlockTintProvider} so dynamic
 * block tint sources (cauldrons and colored water) resolve custom colors in World Map.
 */
@Mixin(value = BlockTintProvider.class, remap = false)
public abstract class BlockTintProviderMixin {

    @Shadow
    private MapProcessor mapProcessor;

    @Inject(method = "getBlockEntity", at = @At("HEAD"), cancellable = true, require = 0)
    private void coloredWater$getBlockEntity(BlockPos pos, CallbackInfoReturnable<BlockEntity> cir) {
        if (this.mapProcessor == null || pos == null) {
            return;
        }
        ClientLevel level = this.mapProcessor.getWorld();
        BlockEntity blockEntity = XaeroColorHelper.getBlockEntitySafe(level, pos);
        if (blockEntity != null) {
            cir.setReturnValue(blockEntity);
        }
    }
}
