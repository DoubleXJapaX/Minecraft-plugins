package de.Julian.tutorial.util;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.ShapelessRecipe;
import org.bukkit.inventory.meta.ItemMeta;

import java.sql.BatchUpdateException;

public class RecipeLoader {

    public void registerRecipe() {
        ItemStack ramen = new ItemStack(Material.MUSHROOM_SOUP);
        ItemMeta ramenMeta = ramen.getItemMeta();
        ramenMeta.setDisplayName("§a§lRamen");
        ramen.setItemMeta(ramenMeta);
        ShapelessRecipe ramenRecipe = new ShapelessRecipe(ramen);
        ramenRecipe.addIngredient(Material.BOWL);
        ramenRecipe.addIngredient(Material.COOKED_BEEF);
        ramenRecipe.addIngredient(Material.EGG);
        ramenRecipe.addIngredient(Material.COOKED_FISH);

        ItemStack watch = new ItemStack(Material.COMPASS);
        ItemMeta watchMeta = watch.getItemMeta();
        watchMeta.setDisplayName("§c§lUhr");
        watch.setItemMeta(watchMeta);
        ShapedRecipe watchRecipe = new ShapedRecipe(watch);
        watchRecipe.shape("GGG", "GRG", "SSS");
        watchRecipe.setIngredient('G', Material.GLASS);
        watchRecipe.setIngredient('R', Material.REDSTONE);
        watchRecipe.setIngredient('S', Material.SLIME_BALL);

        Bukkit.addRecipe(ramenRecipe);
        Bukkit.addRecipe(watchRecipe);
    }

}
