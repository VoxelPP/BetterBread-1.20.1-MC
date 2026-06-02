package com.voxel.bread;

import com.voxel.bread.block.ModBlocks;
import com.voxel.bread.item.ModItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BetterBread implements ModInitializer {
	public static final String MOD_ID = "betterbread";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
	}
}