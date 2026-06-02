package com.voxel.bread.item;

import com.voxel.bread.BetterBread;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.food.FoodProperties;

public class ModItems {

    public static final Item BREAD = registerItem("bread", new Item(new FabricItemSettings().food(new FoodProperties.Builder().nutrition(6).saturationMod(0.7F).build())));
    public static final Item TOAST = registerItem("toast", new Item(new FabricItemSettings().food(new FoodProperties.Builder().nutrition(7).saturationMod(0.9F).build())));

    private static void addItemsToFood_And_DrinksItemGroup(FabricItemGroupEntries entries) {
        entries.accept(BREAD);
        entries.accept(TOAST);
    }

    private static Item registerItem(String name, Item item) {
        return Registry.register(
                BuiltInRegistries.ITEM,
                new ResourceLocation(BetterBread.MOD_ID, name),
                item
        );
    }

    public static void registerModItems() {
        BetterBread.LOGGER.info("Registering Mod Items for " + BetterBread.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(ModItems::addItemsToFood_And_DrinksItemGroup);
    }
}