package net.hyper.chiseled;

import eu.midnightdust.lib.config.MidnightConfig;
import net.fabricmc.api.ModInitializer;
import net.hyper.chiseled.registry.*;
import net.hyper.silliestlib.SilliestLib;
import net.minecraft.resources.Identifier;

import org.slf4j.LoggerFactory;

public class Chiseled implements ModInitializer {
	public static final String MOD_ID = "chiseled";
	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		SilliestLib.init(MOD_ID);
		MidnightConfig.register(MOD_ID, ChiseledConfig.class);
		LoggerFactory.getLogger(MOD_ID).info("Chiseling Bricks");

		ChiseledBlocks.init();
		ChiseledItems.init();
		ChiseledCreativeModeTabs.init();
		ChiseledBlockTransformers.init();
	}
}
