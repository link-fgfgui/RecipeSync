package dev.recipesync;

import net.minecraft.world.item.crafting.RecipeMap;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.RecipesReceivedEvent;

import javax.annotation.Nullable;

@EventBusSubscriber(modid = "recipesync")
public class RecipeSyncClient {
    public static @Nullable RecipeMap MAP = null;

    @SubscribeEvent
    public static void recipesReceived(RecipesReceivedEvent event) {
        MAP = event.getRecipeMap();
    }

    @SubscribeEvent
    public static void clientLogOut(ClientPlayerNetworkEvent.LoggingOut event) {
        MAP = null;
    }
}
