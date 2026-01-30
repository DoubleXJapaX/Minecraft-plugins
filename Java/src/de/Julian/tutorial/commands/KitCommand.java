package de.Julian.tutorial.commands;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class KitCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
        if (commandSender instanceof Player) {
            Player player = (Player) commandSender;

            if (player.hasPermission("tutorial.kit")) {
                if (strings.length == 0) {

                    Inventory inventory = Bukkit.createInventory(null, 9 * 3, "§6§lKit-Inventar");
                    ItemStack item = new ItemStack(Material.CAKE);
                    ItemMeta itemMeta = item.getItemMeta();
                    itemMeta.setDisplayName("§5§lDer erste Kuchen");
                    itemMeta.addEnchant(Enchantment.ARROW_INFINITE, 0, false);

                    List<String> lore = new ArrayList<>();
                    lore.add("§7--------------------");
                    lore.add("§fGeschaffen am 28.01");

                    itemMeta.setLore(lore);
                    item.setItemMeta(itemMeta);

                    inventory.setItem(13, item);
                    player.openInventory(inventory);

                    player.sendMessage("§aDir wurde das Kit-Menü geöffnet!");

                } else {
                    player.sendMessage("§cBitte benutze §6/kit§c!");
                }
            } else {
                player.sendMessage("§cDazu hast du keine Rechte!");
            }
        }
        return true;
    }

}
