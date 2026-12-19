package com.schnurritv.sexmod.entity;

import net.minecraft.ChatFormatting;

/**
 * Port of old {@code EyeAndKoboldColor}: color palette used by kobolds and their eggs.
 */
public enum EyeAndKoboldColor {
    GREEN(69, 141, 113, 91, 167, 128, 9, ChatFormatting.DARK_GREEN),
    YELLOW(241, 177, 77, 255, 226, 170, 4, ChatFormatting.YELLOW),
    RED(230, 27, 57, 253, 232, 239, 14, ChatFormatting.RED),
    PURPLE(196, 148, 207, 246, 188, 96, 10, ChatFormatting.DARK_PURPLE),
    LIGHT_GREEN(170, 208, 47, 230, 214, 104, 5, ChatFormatting.GREEN),
    OLD_BLUE(173, 138, 128, 118, 151, 180, 2, ChatFormatting.LIGHT_PURPLE),
    DARK_GREY(92, 92, 110, 198, 193, 165, 7, ChatFormatting.DARK_GRAY),
    BROWN(200, 145, 112, 253, 228, 198, 12, ChatFormatting.GOLD),
    DARK_BLUE(65, 84, 116, 104, 137, 146, 11, ChatFormatting.DARK_BLUE),
    LIGHT_BLUE(100, 163, 206, 138, 235, 242, 3, ChatFormatting.DARK_AQUA),
    SILVER(136, 136, 134, 255, 255, 255, 0, ChatFormatting.GRAY);

    public static final EyeAndKoboldColor DEFAULT = PURPLE;

    private final int mainRed;
    private final int mainGreen;
    private final int mainBlue;
    private final int secondaryRed;
    private final int secondaryGreen;
    private final int secondaryBlue;
    private final int woolMeta;
    private final ChatFormatting textColor;

    EyeAndKoboldColor(int mainRed, int mainGreen, int mainBlue,
                      int secondaryRed, int secondaryGreen, int secondaryBlue,
                      int woolMeta, ChatFormatting textColor) {
        this.mainRed = mainRed;
        this.mainGreen = mainGreen;
        this.mainBlue = mainBlue;
        this.secondaryRed = secondaryRed;
        this.secondaryGreen = secondaryGreen;
        this.secondaryBlue = secondaryBlue;
        this.woolMeta = woolMeta;
        this.textColor = textColor;
    }

    public int[] mainColor() {
        return new int[]{this.mainRed, this.mainGreen, this.mainBlue};
    }

    public int[] secondaryColor() {
        return new int[]{this.secondaryRed, this.secondaryGreen, this.secondaryBlue};
    }

    public int woolMeta() {
        return this.woolMeta;
    }

    public ChatFormatting textColor() {
        return this.textColor;
    }

    public static EyeAndKoboldColor safeValueOf(String name) {
        try {
            return valueOf(name);
        } catch (IllegalArgumentException exception) {
            return DEFAULT;
        }
    }

    public static EyeAndKoboldColor byWoolMeta(int woolMeta) {
        for (EyeAndKoboldColor color : values()) {
            if (color.woolMeta == woolMeta) {
                return color;
            }
        }
        return DEFAULT;
    }
}
