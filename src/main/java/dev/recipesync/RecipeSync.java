package dev.recipesync;

import net.minecraft.world.item.crafting.RecipeMap;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;

@Mod("recipesync")
public class RecipeSync {
    public static RecipeMap getMap() {
        if (FMLEnvironment.getDist().isDedicatedServer()) {
            return RecipeSyncServer.MAP;
        }
        return RecipeSyncClient.MAP;
    }
}
