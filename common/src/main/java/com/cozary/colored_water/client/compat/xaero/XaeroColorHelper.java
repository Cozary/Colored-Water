package com.cozary.colored_water.client.compat.xaero;

import com.cozary.colored_water.block.ColoredWaterBlock;
import com.cozary.colored_water.block.entity.ColoredWaterBlockEntity;
import com.cozary.colored_water.block.entity.ColoredWaterCauldronBlockEntity;
import com.cozary.colored_water.util.ColoredWaterUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.chunk.LevelChunk;
import org.jetbrains.annotations.Nullable;

/**
 * Resolves and blends ARGB colored-water colors for Xaero's World Map and Minimap renderers.
 */
public final class XaeroColorHelper {

    public static final int UNSET = 0;

    private static final int MAX_COLUMN_SCAN_DEPTH = 32;
    private static final int DEFAULT_BASE_LUMA = 177;
    private static final float GLOW_TARGET_CHANNEL_SUM = 407.0F;

    private XaeroColorHelper() {
    }

    public static int normalizeArgb(int argb, boolean condensed) {
        if (ColoredWaterUtil.getAlpha(argb) != 0) {
            return argb;
        }
        int alpha = condensed ? ColoredWaterUtil.CONDENSED_ALPHA : ColoredWaterUtil.DEFAULT_ALPHA;
        return ColoredWaterUtil.withAlpha(argb, alpha);
    }

    public static int getBlockEntityArgb(@Nullable ColoredWaterBlockEntity blockEntity) {
        if (blockEntity == null || !blockEntity.hasCustomProperties()) {
            return UNSET;
        }
        return normalizeArgb(blockEntity.getColor(), blockEntity.isCondensed());
    }

    public static @Nullable BlockEntity getBlockEntitySafe(@Nullable LevelChunk chunk, @Nullable BlockPos pos) {
        if (chunk == null || pos == null || chunk.isOutsideBuildHeight(pos)) {
            return null;
        }
        try {
            return chunk.getBlockEntity(pos);
        } catch (RuntimeException exception) {
            return null;
        }
    }

    public static @Nullable BlockEntity getBlockEntitySafe(@Nullable Level level, @Nullable BlockPos pos) {
        if (level == null || pos == null || level.isOutsideBuildHeight(pos)) {
            return null;
        }
        LevelChunk chunk = getLoadedChunk(level, pos.getX(), pos.getZ());
        return getBlockEntitySafe(chunk, pos);
    }

    public static int getFluidBlockColorAt(@Nullable Level level, @Nullable BlockPos pos) {
        if (getBlockEntitySafe(level, pos) instanceof ColoredWaterBlockEntity coloredWaterBlockEntity) {
            int argb = getBlockEntityArgb(coloredWaterBlockEntity);
            if (argb != UNSET) {
                return argb;
            }
        }
        return ColoredWaterUtil.DEFAULT_ARGB_NORMAL;
    }

    public static int getWaterloggedColorAt(@Nullable Level level, @Nullable BlockPos pos) {
        if (level == null || pos == null || level.isOutsideBuildHeight(pos)) {
            return UNSET;
        }
        LevelChunk chunk = getLoadedChunk(level, pos.getX(), pos.getZ());
        if (chunk == null || chunk.getBlockState(pos).getBlock() instanceof ColoredWaterBlock) {
            return UNSET;
        }
        if (getBlockEntitySafe(chunk, pos) instanceof ColoredWaterBlockEntity coloredWaterBlockEntity) {
            return getBlockEntityArgb(coloredWaterBlockEntity);
        }
        return UNSET;
    }

    public static int getCauldronColorAt(@Nullable LevelChunk chunk, @Nullable BlockPos pos) {
        if (getBlockEntitySafe(chunk, pos) instanceof ColoredWaterCauldronBlockEntity cauldronBlockEntity) {
            int rgb = ColoredWaterUtil.getRgb(cauldronBlockEntity.getColor());
            return ColoredWaterUtil.withAlpha(rgb, ColoredWaterUtil.CONDENSED_ALPHA);
        }
        return UNSET;
    }

    public static int getCauldronColorAt(@Nullable Level level, @Nullable BlockPos pos) {
        if (level == null || pos == null || level.isOutsideBuildHeight(pos)) {
            return UNSET;
        }
        return getCauldronColorAt(getLoadedChunk(level, pos.getX(), pos.getZ()), pos);
    }

    public static void scanColumnColors(@Nullable LevelChunk chunk, int worldX, int topY, int bottomY, int worldZ, BlockPos.MutableBlockPos cursor, ColoredWaterMapBlock target, boolean scanFluid, boolean scanWaterlogged) {
        if (chunk == null || (!scanFluid && !scanWaterlogged)) {
            return;
        }

        int minY = chunk.getMinY();
        int maxY = chunk.getMaxY();
        int startY = Math.min(Math.max(topY, bottomY), maxY);
        int endY = Math.max(Math.max(Math.min(topY, bottomY), startY - MAX_COLUMN_SCAN_DEPTH), minY);
        if (startY < endY) {
            return;
        }

        int fluidColor = UNSET;
        int waterloggedColor = UNSET;
        boolean foundFluid = !scanFluid;
        boolean foundWaterlogged = !scanWaterlogged;
        boolean sawWaterBlock = false;

        cursor.set(worldX, startY, worldZ);
        for (int y = startY; y >= endY; y--) {
            cursor.setY(y);
            boolean isWaterBlock = chunk.getBlockState(cursor).getBlock() instanceof ColoredWaterBlock;
            BlockEntity blockEntity = getBlockEntitySafe(chunk, cursor);
            if (blockEntity instanceof ColoredWaterBlockEntity coloredWaterBlockEntity) {
                if (!foundFluid && isWaterBlock) {
                    int argb = getBlockEntityArgb(coloredWaterBlockEntity);
                    fluidColor = argb != UNSET ? argb : ColoredWaterUtil.DEFAULT_ARGB_NORMAL;
                    foundFluid = true;
                } else if (!foundWaterlogged && !isWaterBlock) {
                    int argb = getBlockEntityArgb(coloredWaterBlockEntity);
                    if (argb != UNSET) {
                        waterloggedColor = argb;
                        foundWaterlogged = true;
                    }
                }
            } else if (!foundFluid && isWaterBlock) {
                sawWaterBlock = true;
            }

            if (foundFluid && foundWaterlogged) {
                break;
            }
        }

        if (scanFluid) {
            if (fluidColor == UNSET && sawWaterBlock) {
                fluidColor = ColoredWaterUtil.DEFAULT_ARGB_NORMAL;
            }
            target.coloredWater$setFluidColor(fluidColor);
        }
        if (scanWaterlogged) {
            target.coloredWater$setWaterloggedColor(waterloggedColor);
        }
    }

    public static int scanColumnForFluidColor(@Nullable Level level, int worldX, int topY, int bottomY, int worldZ, BlockPos.MutableBlockPos cursor, boolean waterloggedOnly) {
        if (level == null || cursor == null) {
            return UNSET;
        }
        LevelChunk chunk = getLoadedChunk(level, worldX, worldZ);
        if (chunk == null) {
            return UNSET;
        }

        int minY = chunk.getMinY();
        int maxY = chunk.getMaxY();
        int startY = Math.min(Math.max(topY, bottomY), maxY);
        int endY = Math.max(Math.max(Math.min(topY, bottomY), startY - MAX_COLUMN_SCAN_DEPTH), minY);
        if (startY < endY) {
            return UNSET;
        }

        int savedX = cursor.getX();
        int savedY = cursor.getY();
        int savedZ = cursor.getZ();
        boolean sawWaterBlock = false;
        try {
            cursor.set(worldX, startY, worldZ);
            for (int y = startY; y >= endY; y--) {
                cursor.setY(y);
                boolean isWaterBlock = chunk.getBlockState(cursor).getBlock() instanceof ColoredWaterBlock;
                BlockEntity blockEntity = getBlockEntitySafe(chunk, cursor);
                if (blockEntity instanceof ColoredWaterBlockEntity coloredWaterBlockEntity) {
                    if (waterloggedOnly) {
                        if (!isWaterBlock) {
                            int argb = getBlockEntityArgb(coloredWaterBlockEntity);
                            if (argb != UNSET) {
                                return argb;
                            }
                        }
                    } else if (isWaterBlock) {
                        int argb = getBlockEntityArgb(coloredWaterBlockEntity);
                        return argb != UNSET ? argb : ColoredWaterUtil.DEFAULT_ARGB_NORMAL;
                    }
                } else if (!waterloggedOnly && isWaterBlock) {
                    sawWaterBlock = true;
                }
            }
            return sawWaterBlock ? ColoredWaterUtil.DEFAULT_ARGB_NORMAL : UNSET;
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

    public static int applyMinimapColor(int baseColor, int argb, boolean accurateMode, boolean isFluidOverlay) {
        int red = ColoredWaterUtil.getRed(argb);
        int green = ColoredWaterUtil.getGreen(argb);
        int blue = ColoredWaterUtil.getBlue(argb);
        int alpha = isFluidOverlay ? ColoredWaterUtil.getAlpha(argb) : ColoredWaterUtil.getAlpha(baseColor);
        if (isFluidOverlay && alpha == 0) {
            alpha = ColoredWaterUtil.DEFAULT_ALPHA;
        }

        if (accurateMode) {
            red = (red * ColoredWaterUtil.getRed(baseColor)) / 255;
            green = (green * ColoredWaterUtil.getGreen(baseColor)) / 255;
            blue = (blue * ColoredWaterUtil.getBlue(baseColor)) / 255;
        }

        return ColoredWaterUtil.packArgb(alpha, red, green, blue);
    }

    private static @Nullable LevelChunk getLoadedChunk(@Nullable Level level, int worldX, int worldZ) {
        if (level == null) {
            return null;
        }
        return level.getChunkSource().getChunkNow(worldX >> 4, worldZ >> 4);
    }
}
