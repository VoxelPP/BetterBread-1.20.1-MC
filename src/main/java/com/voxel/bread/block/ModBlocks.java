package com.voxel.bread.block;

import com.voxel.bread.BetterBread;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;

public class ModBlocks {


    public static final Block BREAD_BLOCK = registerBlock("bread_block",
            new Block(FabricBlockSettings.copyOf(Blocks.IRON_BLOCK).sounds(SoundType.GRASS).strength(2F,2F)));



    private static Item registerBlockItem(String name, Block block) {
        return Registry.register(
                BuiltInRegistries.ITEM,
                new ResourceLocation(BetterBread.MOD_ID, name),
                new BlockItem(block, new Item.Properties())
        );
    }

    private static Block registerBlock(String name, Block block){
        registerBlockItem(name, block);
        return Registry.register(
                BuiltInRegistries.BLOCK,
                new ResourceLocation(BetterBread.MOD_ID, name),
                block
        );
    }
    public static void registerModBlocks(){
        BetterBread.LOGGER.info("Registering ModBlocks for " + BetterBread.MOD_ID);
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS)
                .register(entries -> entries.accept(BREAD_BLOCK));
    }
}
