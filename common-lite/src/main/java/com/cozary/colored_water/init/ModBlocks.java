package com.cozary.colored_water.init;

import com.cozary.colored_water.ColoredWater;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.FlowingFluid;

import java.util.function.Supplier;

import static com.cozary.colored_water.init.ModFluids.*;

public class ModBlocks {
    public static final RegistrationProvider<Block> BLOCKS = RegistrationProvider.get(Registries.BLOCK, ColoredWater.MOD_ID);

    public static Supplier<Block> WHITE_WATER_BLOCK = registerWaterBlock("white_water_block", STILL_WHITE_WATER, DyeColor.WHITE, false);
    public static Supplier<Block> CONDENSE_WHITE_WATER_BLOCK = registerWaterBlock("condense_white_water_block", STILL_CONDENSE_WHITE_WATER, DyeColor.WHITE, false);
    public static Supplier<Block> LUMINOUS_WHITE_WATER_BLOCK = registerWaterBlock("luminous_white_water_block", STILL_LUMINOUS_WHITE_WATER, DyeColor.WHITE, true);
    public static Supplier<Block> LUMINOUS_CONDENSE_WHITE_WATER_BLOCK = registerWaterBlock("luminous_condense_white_water_block", STILL_LUMINOUS_CONDENSE_WHITE_WATER, DyeColor.WHITE, true);

    public static Supplier<Block> ORANGE_WATER_BLOCK = registerWaterBlock("orange_water_block", STILL_ORANGE_WATER, DyeColor.ORANGE, false);
    public static Supplier<Block> CONDENSE_ORANGE_WATER_BLOCK = registerWaterBlock("condense_orange_water_block", STILL_CONDENSE_ORANGE_WATER, DyeColor.ORANGE, false);
    public static Supplier<Block> LUMINOUS_ORANGE_WATER_BLOCK = registerWaterBlock("luminous_orange_water_block", STILL_LUMINOUS_ORANGE_WATER, DyeColor.ORANGE, true);
    public static Supplier<Block> LUMINOUS_CONDENSE_ORANGE_WATER_BLOCK = registerWaterBlock("luminous_condense_orange_water_block", STILL_LUMINOUS_CONDENSE_ORANGE_WATER, DyeColor.ORANGE, true);

    public static Supplier<Block> MAGENTA_WATER_BLOCK = registerWaterBlock("magenta_water_block", STILL_MAGENTA_WATER, DyeColor.MAGENTA, false);
    public static Supplier<Block> CONDENSE_MAGENTA_WATER_BLOCK = registerWaterBlock("condense_magenta_water_block", STILL_CONDENSE_MAGENTA_WATER, DyeColor.MAGENTA, false);
    public static Supplier<Block> LUMINOUS_MAGENTA_WATER_BLOCK = registerWaterBlock("luminous_magenta_water_block", STILL_LUMINOUS_MAGENTA_WATER, DyeColor.MAGENTA, true);
    public static Supplier<Block> LUMINOUS_CONDENSE_MAGENTA_WATER_BLOCK = registerWaterBlock("luminous_condense_magenta_water_block", STILL_LUMINOUS_CONDENSE_MAGENTA_WATER, DyeColor.MAGENTA, true);

    public static Supplier<Block> LIGHT_BLUE_WATER_BLOCK = registerWaterBlock("light_blue_water_block", STILL_LIGHT_BLUE_WATER, DyeColor.LIGHT_BLUE, false);
    public static Supplier<Block> CONDENSE_LIGHT_BLUE_WATER_BLOCK = registerWaterBlock("condense_light_blue_water_block", STILL_CONDENSE_LIGHT_BLUE_WATER, DyeColor.LIGHT_BLUE, false);
    public static Supplier<Block> LUMINOUS_LIGHT_BLUE_WATER_BLOCK = registerWaterBlock("luminous_light_blue_water_block", STILL_LUMINOUS_LIGHT_BLUE_WATER, DyeColor.LIGHT_BLUE, true);
    public static Supplier<Block> LUMINOUS_CONDENSE_LIGHT_BLUE_WATER_BLOCK = registerWaterBlock("luminous_condense_light_blue_water_block", STILL_LUMINOUS_CONDENSE_LIGHT_BLUE_WATER, DyeColor.LIGHT_BLUE, true);

    public static Supplier<Block> YELLOW_WATER_BLOCK = registerWaterBlock("yellow_water_block", STILL_YELLOW_WATER, DyeColor.YELLOW, false);
    public static Supplier<Block> CONDENSE_YELLOW_WATER_BLOCK = registerWaterBlock("condense_yellow_water_block", STILL_CONDENSE_YELLOW_WATER, DyeColor.YELLOW, false);
    public static Supplier<Block> LUMINOUS_YELLOW_WATER_BLOCK = registerWaterBlock("luminous_yellow_water_block", STILL_LUMINOUS_YELLOW_WATER, DyeColor.YELLOW, true);
    public static Supplier<Block> LUMINOUS_CONDENSE_YELLOW_WATER_BLOCK = registerWaterBlock("luminous_condense_yellow_water_block", STILL_LUMINOUS_CONDENSE_YELLOW_WATER, DyeColor.YELLOW, true);

    public static Supplier<Block> LIME_WATER_BLOCK = registerWaterBlock("lime_water_block", STILL_LIME_WATER, DyeColor.LIME, false);
    public static Supplier<Block> CONDENSE_LIME_WATER_BLOCK = registerWaterBlock("condense_lime_water_block", STILL_CONDENSE_LIME_WATER, DyeColor.LIME, false);
    public static Supplier<Block> LUMINOUS_LIME_WATER_BLOCK = registerWaterBlock("luminous_lime_water_block", STILL_LUMINOUS_LIME_WATER, DyeColor.LIME, true);
    public static Supplier<Block> LUMINOUS_CONDENSE_LIME_WATER_BLOCK = registerWaterBlock("luminous_condense_lime_water_block", STILL_LUMINOUS_CONDENSE_LIME_WATER, DyeColor.LIME, true);

    public static Supplier<Block> PINK_WATER_BLOCK = registerWaterBlock("pink_water_block", STILL_PINK_WATER, DyeColor.PINK, false);
    public static Supplier<Block> CONDENSE_PINK_WATER_BLOCK = registerWaterBlock("condense_pink_water_block", STILL_CONDENSE_PINK_WATER, DyeColor.PINK, false);
    public static Supplier<Block> LUMINOUS_PINK_WATER_BLOCK = registerWaterBlock("luminous_pink_water_block", STILL_LUMINOUS_PINK_WATER, DyeColor.PINK, true);
    public static Supplier<Block> LUMINOUS_CONDENSE_PINK_WATER_BLOCK = registerWaterBlock("luminous_condense_pink_water_block", STILL_LUMINOUS_CONDENSE_PINK_WATER, DyeColor.PINK, true);

    public static Supplier<Block> GRAY_WATER_BLOCK = registerWaterBlock("gray_water_block", STILL_GRAY_WATER, DyeColor.GRAY, false);
    public static Supplier<Block> CONDENSE_GRAY_WATER_BLOCK = registerWaterBlock("condense_gray_water_block", STILL_CONDENSE_GRAY_WATER, DyeColor.GRAY, false);
    public static Supplier<Block> LUMINOUS_GRAY_WATER_BLOCK = registerWaterBlock("luminous_gray_water_block", STILL_LUMINOUS_GRAY_WATER, DyeColor.GRAY, true);
    public static Supplier<Block> LUMINOUS_CONDENSE_GRAY_WATER_BLOCK = registerWaterBlock("luminous_condense_gray_water_block", STILL_LUMINOUS_CONDENSE_GRAY_WATER, DyeColor.GRAY, true);

    public static Supplier<Block> LIGHT_GRAY_WATER_BLOCK = registerWaterBlock("light_gray_water_block", STILL_LIGHT_GRAY_WATER, DyeColor.LIGHT_GRAY, false);
    public static Supplier<Block> CONDENSE_LIGHT_GRAY_WATER_BLOCK = registerWaterBlock("condense_light_gray_water_block", STILL_CONDENSE_LIGHT_GRAY_WATER, DyeColor.LIGHT_GRAY, false);
    public static Supplier<Block> LUMINOUS_LIGHT_GRAY_WATER_BLOCK = registerWaterBlock("luminous_light_gray_water_block", STILL_LUMINOUS_LIGHT_GRAY_WATER, DyeColor.LIGHT_GRAY, true);
    public static Supplier<Block> LUMINOUS_CONDENSE_LIGHT_GRAY_WATER_BLOCK = registerWaterBlock("luminous_condense_light_gray_water_block", STILL_LUMINOUS_CONDENSE_LIGHT_GRAY_WATER, DyeColor.LIGHT_GRAY, true);

    public static Supplier<Block> CYAN_WATER_BLOCK = registerWaterBlock("cyan_water_block", STILL_CYAN_WATER, DyeColor.CYAN, false);
    public static Supplier<Block> CONDENSE_CYAN_WATER_BLOCK = registerWaterBlock("condense_cyan_water_block", STILL_CONDENSE_CYAN_WATER, DyeColor.CYAN, false);
    public static Supplier<Block> LUMINOUS_CYAN_WATER_BLOCK = registerWaterBlock("luminous_cyan_water_block", STILL_LUMINOUS_CYAN_WATER, DyeColor.CYAN, true);
    public static Supplier<Block> LUMINOUS_CONDENSE_CYAN_WATER_BLOCK = registerWaterBlock("luminous_condense_cyan_water_block", STILL_LUMINOUS_CONDENSE_CYAN_WATER, DyeColor.CYAN, true);

    public static Supplier<Block> BLUE_WATER_BLOCK = registerWaterBlock("blue_water_block", STILL_BLUE_WATER, DyeColor.BLUE, false);
    public static Supplier<Block> CONDENSE_BLUE_WATER_BLOCK = registerWaterBlock("condense_blue_water_block", STILL_CONDENSE_BLUE_WATER, DyeColor.BLUE, false);
    public static Supplier<Block> LUMINOUS_BLUE_WATER_BLOCK = registerWaterBlock("luminous_blue_water_block", STILL_LUMINOUS_BLUE_WATER, DyeColor.BLUE, true);
    public static Supplier<Block> LUMINOUS_CONDENSE_BLUE_WATER_BLOCK = registerWaterBlock("luminous_condense_blue_water_block", STILL_LUMINOUS_CONDENSE_BLUE_WATER, DyeColor.BLUE, true);

    public static Supplier<Block> PURPLE_WATER_BLOCK = registerWaterBlock("purple_water_block", STILL_PURPLE_WATER, DyeColor.PURPLE, false);
    public static Supplier<Block> CONDENSE_PURPLE_WATER_BLOCK = registerWaterBlock("condense_purple_water_block", STILL_CONDENSE_PURPLE_WATER, DyeColor.PURPLE, false);
    public static Supplier<Block> LUMINOUS_PURPLE_WATER_BLOCK = registerWaterBlock("luminous_purple_water_block", STILL_LUMINOUS_PURPLE_WATER, DyeColor.PURPLE, true);
    public static Supplier<Block> LUMINOUS_CONDENSE_PURPLE_WATER_BLOCK = registerWaterBlock("luminous_condense_purple_water_block", STILL_LUMINOUS_CONDENSE_PURPLE_WATER, DyeColor.PURPLE, true);

    public static Supplier<Block> BLACK_WATER_BLOCK = registerWaterBlock("black_water_block", STILL_BLACK_WATER, DyeColor.BLACK, false);
    public static Supplier<Block> CONDENSE_BLACK_WATER_BLOCK = registerWaterBlock("condense_black_water_block", STILL_CONDENSE_BLACK_WATER, DyeColor.BLACK, false);
    public static Supplier<Block> LUMINOUS_BLACK_WATER_BLOCK = registerWaterBlock("luminous_black_water_block", STILL_LUMINOUS_BLACK_WATER, DyeColor.BLACK, true);
    public static Supplier<Block> LUMINOUS_CONDENSE_BLACK_WATER_BLOCK = registerWaterBlock("luminous_condense_black_water_block", STILL_LUMINOUS_CONDENSE_BLACK_WATER, DyeColor.BLACK, true);

    public static Supplier<Block> GREEN_WATER_BLOCK = registerWaterBlock("green_water_block", STILL_GREEN_WATER, DyeColor.GREEN, false);
    public static Supplier<Block> CONDENSE_GREEN_WATER_BLOCK = registerWaterBlock("condense_green_water_block", STILL_CONDENSE_GREEN_WATER, DyeColor.GREEN, false);
    public static Supplier<Block> LUMINOUS_GREEN_WATER_BLOCK = registerWaterBlock("luminous_green_water_block", STILL_LUMINOUS_GREEN_WATER, DyeColor.GREEN, true);
    public static Supplier<Block> LUMINOUS_CONDENSE_GREEN_WATER_BLOCK = registerWaterBlock("luminous_condense_green_water_block", STILL_LUMINOUS_CONDENSE_GREEN_WATER, DyeColor.GREEN, true);

    public static Supplier<Block> RED_WATER_BLOCK = registerWaterBlock("red_water_block", STILL_RED_WATER, DyeColor.RED, false);
    public static Supplier<Block> CONDENSE_RED_WATER_BLOCK = registerWaterBlock("condense_red_water_block", STILL_CONDENSE_RED_WATER, DyeColor.RED, false);
    public static Supplier<Block> LUMINOUS_RED_WATER_BLOCK = registerWaterBlock("luminous_red_water_block", STILL_LUMINOUS_RED_WATER, DyeColor.RED, true);
    public static Supplier<Block> LUMINOUS_CONDENSE_RED_WATER_BLOCK = registerWaterBlock("luminous_condense_red_water_block", STILL_LUMINOUS_CONDENSE_RED_WATER, DyeColor.RED, true);

    public static Supplier<Block> BROWN_WATER_BLOCK = registerWaterBlock("brown_water_block", STILL_BROWN_WATER, DyeColor.BROWN, false);
    public static Supplier<Block> CONDENSE_BROWN_WATER_BLOCK = registerWaterBlock("condense_brown_water_block", STILL_CONDENSE_BROWN_WATER, DyeColor.BROWN, false);
    public static Supplier<Block> LUMINOUS_BROWN_WATER_BLOCK = registerWaterBlock("luminous_brown_water_block", STILL_LUMINOUS_BROWN_WATER, DyeColor.BROWN, true);
    public static Supplier<Block> LUMINOUS_CONDENSE_BROWN_WATER_BLOCK = registerWaterBlock("luminous_condense_brown_water_block", STILL_LUMINOUS_CONDENSE_BROWN_WATER, DyeColor.BROWN, true);

    private static Supplier<Block> registerWaterBlock(String name, Supplier<? extends FlowingFluid> fluid, DyeColor dyeColor, boolean luminous) {
        return BLOCKS.register(name, () -> {
            BlockBehaviour.Properties properties = BlockBehaviour.Properties.ofFullCopy(Blocks.WATER)
                    .mapColor(dyeColor.getMapColor())
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(ColoredWater.MOD_ID, name)));
            if (luminous) {
                properties.lightLevel(state -> 15);
            }
            return new LiquidBlock(fluid.get(), properties);
        });
    }

    public static void loadClass() {
    }

}
