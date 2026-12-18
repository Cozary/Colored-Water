package com.cozary.colored_water.mixin.compat.xaero.worldmap;

import com.cozary.colored_water.client.compat.xaero.ColoredWaterMapBlock;
import com.cozary.colored_water.client.compat.xaero.XaeroColorHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xaero.map.region.MapBlock;

/**
 * Stores per-column waterlogged colored water ARGB.
 */
@Mixin(value = MapBlock.class, remap = false)
public abstract class MapBlockMixin implements ColoredWaterMapBlock {

    @Unique
    private int coloredWater$waterloggedColor;

    @Override
    public int coloredWater$getWaterloggedColor() {
        return this.coloredWater$waterloggedColor;
    }

    @Override
    public void coloredWater$setWaterloggedColor(int argb) {
        this.coloredWater$waterloggedColor = argb;
    }

    @Inject(method = "prepareForWriting", at = @At("RETURN"), require = 0)
    private void coloredWater$resetColors(int height, CallbackInfo ci) {
        this.coloredWater$waterloggedColor = XaeroColorHelper.UNSET;
    }

    @Inject(method = "equalsSlopesExcluded", at = @At("RETURN"), cancellable = true, require = 0)
    private void coloredWater$compareColors(MapBlock other, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValue() || !((Object) other instanceof ColoredWaterMapBlock otherBlock)) {
            return;
        }
        if (this.coloredWater$waterloggedColor != otherBlock.coloredWater$getWaterloggedColor()) {
            cir.setReturnValue(false);
        }
    }
}
