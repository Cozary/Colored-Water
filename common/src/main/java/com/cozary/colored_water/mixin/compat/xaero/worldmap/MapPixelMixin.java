package com.cozary.colored_water.mixin.compat.xaero.worldmap;

import com.cozary.colored_water.block.ColoredWaterBlock;
import com.cozary.colored_water.client.compat.xaero.ColoredWaterMapBlock;
import com.cozary.colored_water.client.compat.xaero.XaeroColorHelper;
import com.cozary.colored_water.util.ColoredWaterUtil;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.dimension.DimensionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xaero.lib.client.level.block.BlockTextureColorUtils;
import xaero.map.MapProcessor;
import xaero.map.biome.BlockTintProvider;
import xaero.map.cache.BlockStateShortShapeCache;
import xaero.map.region.*;
import xaero.map.world.MapDimension;

import java.util.ArrayList;

/**
 * Applies custom ARGB fluid and waterlogged block colors to World Map fluid overlays.
 */
@Mixin(value = MapPixel.class, remap = false)
public abstract class MapPixelMixin {

    @Shadow
    protected BlockState state;

    @Shadow
    protected boolean glowing;

    @Inject(method = "getPixelColours", at = @At("RETURN"), require = 0)
    private void coloredWater$applyOverlayColor(int[] result, BlockTextureColorUtils textureColorUtils, ClientLevel world, MapDimension dim, Registry<Block> blockRegistry, MapTileChunk tileChunk, MapTileChunk prevChunk, MapTileChunk prevChunkDiagonal, MapTileChunk prevChunkHorisontal, MapTile mapTile, int x, int z, MapBlock block, int height, int topHeight, int caveStart, int caveDepth, ArrayList<Overlay> overlays, BlockPos.MutableBlockPos mutableGlobalPos, Registry<Biome> biomeRegistry, Registry<DimensionType> dimensionTypes, float shadowR, float shadowG, float shadowB, BlockTintProvider blockTintProvider, MapProcessor mapProcessor, OverlayManager overlayManager, BlockStateShortShapeCache bsssc, MapUpdateFastConfig config, CallbackInfo ci) {
        if ((Object) this instanceof MapBlock || this.state == null || result == null || result.length < 4 || result[0] == -1 || config == null) {
            return;
        }

        boolean accurateMode = config.blockColors == 0;
        ColoredWaterMapBlock mapBlockData = (Object) block instanceof ColoredWaterMapBlock data ? data : null;
        if (this.state.getBlock() instanceof ColoredWaterBlock) {
            int argb = mapBlockData != null ? mapBlockData.coloredWater$getFluidColor() : XaeroColorHelper.UNSET;
            if (argb == XaeroColorHelper.UNSET && world != null && block != null && mutableGlobalPos != null) {
                argb = XaeroColorHelper.scanColumnForFluidColor(
                        world,
                        mutableGlobalPos.getX(),
                        Math.max(block.getTopHeight(), block.getHeight()),
                        Math.min(block.getTopHeight(), block.getHeight()),
                        mutableGlobalPos.getZ(),
                        mutableGlobalPos,
                        false);
            }
            if (argb == XaeroColorHelper.UNSET) {
                argb = ColoredWaterUtil.DEFAULT_ARGB_NORMAL;
            }
            int baseColor = accurateMode && textureColorUtils != null
                    ? textureColorUtils.getBlockTextureColor(this.state, true, world, blockRegistry, mutableGlobalPos)
                    : 0;
            XaeroColorHelper.applyOverlayColor(result, argb, baseColor, accurateMode, this.glowing);
        } else if (this.state.is(Blocks.WATER) && block != null) {
            int argb = mapBlockData != null ? mapBlockData.coloredWater$getWaterloggedColor() : XaeroColorHelper.UNSET;
            if (argb == XaeroColorHelper.UNSET && world != null && mutableGlobalPos != null) {
                argb = XaeroColorHelper.scanColumnForFluidColor(
                        world,
                        mutableGlobalPos.getX(),
                        Math.max(block.getTopHeight(), block.getHeight()),
                        Math.min(block.getTopHeight(), block.getHeight()),
                        mutableGlobalPos.getZ(),
                        mutableGlobalPos,
                        true);
            }
            if (argb != XaeroColorHelper.UNSET) {
                int baseColor = accurateMode && textureColorUtils != null
                        ? textureColorUtils.getBlockTextureColor(this.state, true, world, blockRegistry, mutableGlobalPos)
                        : 0;
                XaeroColorHelper.applyOverlayColor(result, argb, baseColor, accurateMode, this.glowing);
            }
        }
    }
}
