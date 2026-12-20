package net.hyper.chiseled;

import eu.midnightdust.lib.config.MidnightConfig;

public class ChiseledConfig extends MidnightConfig {
    @Entry public static boolean crackableBlocks = true;
    @Condition(requiredOption = "chiseled:crackableBlocks", visibleButLocked = true)
    @Entry public static boolean crackableBricks = true;
    @Condition(requiredOption = "chiseled:crackableBlocks", visibleButLocked = true)
    @Entry public static boolean crackableAmethyst = false;
    @Condition(requiredOption = "chiseled:crackableBlocks", visibleButLocked = true)
    @Entry public static boolean crackableIce = false;

    @Entry public static boolean improvedBlockConnections = true;
    @Condition(requiredOption = "chiseled:improvedBlockConnections", visibleButLocked = true)
    @Entry public static boolean improvedFenceConnections = true;
    @Condition(requiredOption = "chiseled:improvedBlockConnections", visibleButLocked = true)
    @Entry public static boolean improvedWallConnections = true;
    @Condition(requiredOption = "chiseled:improvedBlockConnections", visibleButLocked = true)
    @Entry public static boolean improvedBarConnections = true;
    @Condition(requiredOption = "chiseled:improvedBlockConnections", visibleButLocked = true)
    @Entry public static boolean improvedChainConnections = true;
    @Condition(requiredOption = "chiseled:improvedBlockConnections", visibleButLocked = true)
    @Entry public static boolean improvedRodConnections = true;
    @Condition(requiredOption = "chiseled:improvedBlockConnections", visibleButLocked = true)
    @Entry public static boolean improvedSignConnections = true;
}
