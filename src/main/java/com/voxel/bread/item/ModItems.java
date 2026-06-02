package com.voxel.bread.item;

import com.voxel.bread.BetterBread;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.food.FoodProperties;

public class ModItems {

    public static final Item BREAD = registerItem("bread", new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.7F).build())));
    public static final Item TOAST = registerItem("toast", new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(7).saturationModifier(0.9F).build())));

    private static void addItemsToFood_And_DrinksItemGroup(FabricItemGroupEntries entries) {
        entries.accept(BREAD);
        entries.accept(TOAST);
    }

    private static Item registerItem(String name, Item item) {
        return Registry.register(
                BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(BetterBread.MOD_ID, name),
                item
        );
    }

    public static void registerModItems() {
        BetterBread.LOGGER.info("Registering Mod Items for " + BetterBread.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(ModItems::addItemsToFood_And_DrinksItemGroup);
    }
}