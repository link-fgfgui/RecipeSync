package dev.recipesync;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeMap;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.OnDatapackSyncEvent;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

import javax.annotation.Nullable;

@EventBusSubscriber(modid = "recipesync")
public class RecipeSyncServer {
    public static @Nullable RecipeMap MAP = null;

    @SubscribeEvent
    public static void datapackSync(OnDatapackSyncEvent event) {
        MAP = ServerLifecycleHooks.getCurrentServer().getRecipeManager().recipeMap();
        for (RecipeType<?> type : BuiltInRegistries.RECIPE_TYPE) {
            event.sendRecipes(type);
        }
    }
}
