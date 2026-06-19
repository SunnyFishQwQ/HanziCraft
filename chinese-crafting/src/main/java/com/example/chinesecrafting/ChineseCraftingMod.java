package com.example.chinesecrafting;

import com.example.chinesecrafting.block.ModBlocks;
import com.example.chinesecrafting.item.ModItems;
import com.example.chinesecrafting.recipe.ModRecipes;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ChineseCraftingMod implements ModInitializer {
    public static final String MOD_ID = "chinese-crafting";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Chinese Crafting initialized!");
        ModBlocks.register();
        ModItems.register();
        ModRecipes.register();
    }
}
