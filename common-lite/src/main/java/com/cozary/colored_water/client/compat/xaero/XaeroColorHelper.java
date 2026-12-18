package com.cozary.colored_water.client.compat.xaero;

import com.cozary.colored_water.block.entity.WaterloggedColorBlockEntity;
import com.cozary.colored_water.fluids.ColorWaterFluid;
import com.cozary.colored_water.util.ColoredWaterUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import org.jetbrains.annotations.Nullable;

/**
 * Resolves and blends ARGB colored-water colors for Xaero's World Map and Minimap renderers
 * in Colored Water Lite.
 */
public final class XaeroColorHelper {

    public static final int UNSET = 0;

    private static final int MAX_COLUMN_SCAN_DEPTH = 32;
    private static final int DEFAULT_BASE_LUMA = 177;
    private static final float GLOW_TARGET_CHANNEL_SUM = 407.0F;

    private XaeroColorHelper() {
    }

    public static boolean isWaterloggedColorable(@Nullable BlockState state) {
        return state != null
                && (state.is(Blocks.WATER) || state.is(Blocks.BUBBLE_COLUMN) || state.is(Blocks.FROSTED_ICE));
    }

    public static int getFluidArgb(ColorWaterFluid fluid) {
        int alpha = fluid.isCondensed() ? ColoredWaterUtil.CONDENSED_ALPHA : ColoredWaterUtil.DEFAULT_ALPHA;
        return ColoredWaterUtil.withAlpha(fluid.getTintColor(), alpha);
    }

    public static int getWaterloggedColorAt(@Nullable Level level, @Nullable BlockPos pos) {
        if (getBlockEntitySafe(level, pos) instanceof WaterloggedColorBlockEntity waterloggedBlockEntity
                && waterloggedBlockEntity.hasFluid()
                && waterloggedBlockEntity.getFluid() != null) {
            return getFluidArgb(waterloggedBlockEntity.getFluid());
        }
        return UNSET;
    }

    public static int scanColumnForWaterloggedColor(@Nullable LevelChunk chunk, int worldX, int topY, int bottomY, int worldZ, BlockPos.MutableBlockPos cursor) {
        if (chunk == null || cursor == null) {
            return UNSET;
        }
        int minY = chunk.getMinY();
        int maxY = chunk.getMaxY();
        int startY = Math.min(Math.max(topY, bottomY), maxY);
        int endY = Math.max(Math.max(Math.min(topY, bottomY), startY - MAX_COLUMN_SCAN_DEPTH), minY);
        if (startY < endY) {
            return UNSET;
        }

        cursor.set(worldX, startY, worldZ);
        for (int y = startY; y >= endY; y--) {
            cursor.setY(y);
            if (getBlockEntitySafe(chunk, cursor) instanceof WaterloggedColorBlockEntity waterloggedBlockEntity
                    && waterloggedBlockEntity.hasFluid()
                    && waterloggedBlockEntity.getFluid() != null) {
                return getFluidArgb(waterloggedBlockEntity.getFluid());
            }
        }
        return UNSET;
    }

    public static int scanColumnForWaterloggedColor(@Nullable Level level, int worldX, int topY, int bottomY, int worldZ, BlockPos.MutableBlockPos cursor) {
        if (level == null || cursor == null) {
            return UNSET;
        }
        LevelChunk chunk = getLoadedChunk(level, worldX, worldZ);
        if (chunk == null) {
            return UNSET;
        }

        int savedX = cursor.getX();
        int savedY = cursor.getY();
        int savedZ = cursor.getZ();
        try {
            return scanColumnForWaterloggedColor(chunk, worldX, topY, bottomY, worldZ, cursor);
        } finally {
            cursor.set(savedX, savedY, savedZ);
        }
    }

    public static void applyOverlayColor(int[] result, int argb, int baseColor, boolean accurateMode, boolean glowing) {
        int red = ColoredWaterUtil.getRed(argb);
        int green = ColoredWaterUtil.getGreen(argb);
        int blue = ColoredWaterUtil.getBlue(argb);
        int alpha = ColoredWaterUtil.getAlpha(argb);
        if (alpha == 0) {
            alpha = ColoredWaterUtil.DEFAULT_ALPHA;
        }

        if (accurateMode) {
            int baseRed = ColoredWaterUtil.getRed(baseColor);
            int baseGreen = ColoredWaterUtil.getGreen(baseColor);
            int baseBlue = ColoredWaterUtil.getBlue(baseColor);
            if (baseRed == 0 && baseGreen == 0 && baseBlue == 0) {
                baseRed = DEFAULT_BASE_LUMA;
                baseGreen = DEFAULT_BASE_LUMA;
                baseBlue = DEFAULT_BASE_LUMA;
            }
            red = (red * baseRed) / 255;
            green = (green * baseGreen) / 255;
            blue = (blue * baseBlue) / 255;
        }

        if (glowing) {
            int sum = red + green + blue;
            if (sum > 0) {
                float scale = Math.max(1.0F, GLOW_TARGET_CHANNEL_SUM / sum);
                red = Math.min(255, (int) (red * scale));
                green = Math.min(255, (int) (green * scale));
                blue = Math.min(255, (int) (blue * scale));
            }
        }

        result[0] = red;
        result[1] = green;
        result[2] = blue;
        result[3] = alpha;
    }

    public static int applyMinimapColor(int baseColor, int argb, boolean accurateMode) {
        int red = ColoredWaterUtil.getRed(argb);
        int green = ColoredWaterUtil.getGreen(argb);
        int blue = ColoredWaterUtil.getBlue(argb);
        int alpha = ColoredWaterUtil.getAlpha(argb);
        if (alpha == 0) {
            alpha = ColoredWaterUtil.DEFAULT_ALPHA;
        }

        if (accurateMode) {
            red = (red * ColoredWaterUtil.getRed(baseColor)) / 255;
            green = (green * ColoredWaterUtil.getGreen(baseColor)) / 255;
            blue = (blue * ColoredWaterUtil.getBlue(baseColor)) / 255;
        }

        return ColoredWaterUtil.packArgb(alpha, red, green, blue);
    }

    private static @Nullable BlockEntity getBlockEntitySafe(@Nullable LevelChunk chunk, @Nullable BlockPos pos) {
        if (chunk == null || pos == null || chunk.isOutsideBuildHeight(pos)) {
            return null;
        }
        try {
            return chunk.getBlockEntity(pos);
        } catch (RuntimeException exception) {
            return null;
        }
    }

    private static @Nullable BlockEntity getBlockEntitySafe(@Nullable Level level, @Nullable BlockPos pos) {
        if (level == null || pos == null || level.isOutsideBuildHeight(pos)) {
            return null;
        }
        return getBlockEntitySafe(getLoadedChunk(level, pos.getX(), pos.getZ()), pos);
    }

    private static @Nullable LevelChunk getLoadedChunk(@Nullable Level level, int worldX, int worldZ) {
        if (level == null) {
            return null;
        }
        return level.getChunkSource().getChunkNow(worldX >> 4, worldZ >> 4);
    }
}
