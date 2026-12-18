package com.cozary.colored_water.mixin.compat.xaero.worldmap;

import com.cozary.colored_water.client.compat.xaero.ColoredWaterMapBlock;
import com.cozary.colored_water.client.compat.xaero.XaeroColorHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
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
    private void coloredWater$captureWaterloggedColor(Level world, Registry<Block> blockRegistry, MapBlock pixel, MapBlock currentPixel, LevelChunk chunk, int insideX, int insideZ, int highY, int lowY, boolean cave, boolean fullCave, int mappedHeight, boolean canReuseBiomeColours, boolean ignoreHeightmaps, Registry<Biome> biomeRegistry, boolean flowers, int worldBottomY, BlockPos.MutableBlockPos mutableBlockPos3, CallbackInfo ci) {
        if (chunk == null || !((Object) pixel instanceof ColoredWaterMapBlock mapBlockData)) {
            return;
        }

        List<Overlay> overlays = pixel.getOverlays();
        if (overlays == null || overlays.isEmpty()) {
            return;
        }

        boolean hasWaterloggedColorable = false;
        for (Overlay overlay : overlays) {
            if (XaeroColorHelper.isWaterloggedColorable(overlay.getState())) {
                hasWaterloggedColorable = true;
                break;
            }
        }
        if (!hasWaterloggedColorable) {
            return;
        }

        int worldX = (chunk.getPos().x() << 4) + insideX;
        int worldZ = (chunk.getPos().z() << 4) + insideZ;
        int topY = Math.max(pixel.getTopHeight(), pixel.getHeight());
        int bottomY = Math.min(pixel.getTopHeight(), pixel.getHeight());
        mapBlockData.coloredWater$setWaterloggedColor(
                XaeroColorHelper.scanColumnForWaterloggedColor(
                        chunk, worldX, topY, bottomY, worldZ, this.coloredWater$cursor));
    }
}
