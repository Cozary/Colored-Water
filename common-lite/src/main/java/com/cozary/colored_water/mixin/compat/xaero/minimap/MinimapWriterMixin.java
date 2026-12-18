package com.cozary.colored_water.mixin.compat.xaero.minimap;

import com.cozary.colored_water.client.compat.xaero.XaeroColorHelper;
import com.cozary.colored_water.fluids.ColorWaterFluid;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xaero.common.minimap.write.MinimapWriter;

/**
 * Applies Colored Water Lite fluid and waterlogged ARGB colors to Xaero's Minimap writer.
 */
@Mixin(value = MinimapWriter.class, remap = false)
public abstract class MinimapWriterMixin {

    @Shadow
    private int loadingColours;

    @Inject(method = "addBlockColorMultipliers", at = @At("HEAD"), cancellable = true, require = 0)
    private void coloredWater$applyMinimapColor(int c, BlockState state, Level world, BlockPos pos, CallbackInfoReturnable<Integer> cir) {
        if (state == null) {
            return;
        }
        boolean accurateMode = this.loadingColours == 0;
        if (state.getFluidState().getType() instanceof ColorWaterFluid colorWaterFluid) {
            int argb = XaeroColorHelper.getFluidArgb(colorWaterFluid);
            cir.setReturnValue(XaeroColorHelper.applyMinimapColor(c, argb, accurateMode));
        } else if (XaeroColorHelper.isWaterloggedColorable(state)) {
            int argb = XaeroColorHelper.getWaterloggedColorAt(world, pos);
            if (argb != XaeroColorHelper.UNSET) {
                cir.setReturnValue(XaeroColorHelper.applyMinimapColor(c, argb, accurateMode));
            }
        }
    }
}
