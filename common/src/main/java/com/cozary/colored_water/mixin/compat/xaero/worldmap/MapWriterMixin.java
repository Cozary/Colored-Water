package com.cozary.colored_water.mixin.compat.xaero.worldmap;

import com.cozary.colored_water.block.ColoredWaterBlock;
import com.cozary.colored_water.block.ColoredWaterCauldronBlock;
import com.cozary.colored_water.client.compat.xaero.ColoredWaterMapBlock;
import com.cozary.colored_water.client.compat.xaero.XaeroColorHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xaero.map.MapWriter;
import xaero.map.region.MapBlock;
import xaero.map.region.Overlay;

import java.util.List;

@Mixin(value = MapWriter.class, remap = false)
public abstract class MapWriterMixin {

    @Unique
    private final BlockPos.MutableBlockPos coloredWater$cursor = new BlockPos.MutableBlockPos();

    @Inject(method = "loadPixel", at = @At("RETURN"), require = 0)
    private void coloredWater$captureColumnColors(Level world, Registry<Block> blockRegistry, MapBlock pixel, MapBlock currentPixel, LevelChunk chunk, int insideX, int insideZ, int highY, int lowY, boolean cave, boolean fullCave, int mappedHeight, boolean canReuseBiomeColours, boolean ignoreHeightmaps, Registry<Biome> biomeRegistry, boolean flowers, int worldBottomY, BlockPos.MutableBlockPos mutableBlockPos3, CallbackInfo ci) {
        if (chunk == null || !((Object) pixel instanceof ColoredWaterMapBlock mapBlockData)) {
            return;
        }

        int worldX = (chunk.getPos().x() << 4) + insideX;
        int worldZ = (chunk.getPos().z() << 4) + insideZ;
        int topY = Math.max(pixel.getTopHeight(), pixel.getHeight());
        int bottomY = Math.min(pixel.getTopHeight(), pixel.getHeight());

        List<Overlay> overlays = pixel.getOverlays();
        if (overlays != null && !overlays.isEmpty()) {
            boolean hasColoredWater = false;
            boolean hasVanillaWater = false;
            for (Overlay overlay : overlays) {
                if (overlay.getState() == null) {
                    continue;
                }
                Block overlayBlock = overlay.getState().getBlock();
                if (overlayBlock instanceof ColoredWaterBlock) {
                    hasColoredWater = true;
                } else if (overlay.getState().is(Blocks.WATER)) {
                    hasVanillaWater = true;
                }
                if (hasColoredWater && hasVanillaWater) {
                    break;
                }
            }

            if (hasColoredWater || hasVanillaWater) {
                XaeroColorHelper.scanColumnColors(
                        chunk,
                        worldX,
                        topY,
                        bottomY,
                        worldZ,
                        this.coloredWater$cursor,
                        mapBlockData,
                        hasColoredWater,
                        hasVanillaWater);
            }
        }

        if (pixel.getState() != null && pixel.getState().getBlock() instanceof ColoredWaterCauldronBlock) {
            this.coloredWater$cursor.set(worldX, pixel.getHeight(), worldZ);
            mapBlockData.coloredWater$setBlockColor(
                    XaeroColorHelper.getCauldronColorAt(chunk, this.coloredWater$cursor));
        }
    }
}
