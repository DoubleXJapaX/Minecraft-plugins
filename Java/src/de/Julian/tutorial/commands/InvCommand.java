package de.Julian.tutorial.commands;

import org.bukkit.block.CommandBlock;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;

public class InvCommand implements CommandExecutor {

    private HashMap<String, ItemStack[]> inventorySave = new HashMap<>();

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
        if (commandSender instanceof Player) {
            Player player = (Player) commandSender;
            if (strings.length == 1) {

                if (strings[0].equalsIgnoreCase("save")) {

                    inventorySave.put(player.getName(), player.getInventory().getContents());
                    player.getInventory().clear();
                    player.sendMessage("§aDein Inventar wurde §6gespeichert§a.");

                } else if (strings[0].equalsIgnoreCase("get")) {
                    if (inventorySave.containsKey(player.getName())) {
                        player.getInventory().setContents(inventorySave.get(player.getName()));
                        inventorySave.remove(player.getName());
                        player.sendMessage("§aDein Inventar wurde §6geladen§a.");
                    } else
                        player.sendMessage("§cDu hast kein Inventar gespeichert!");
                } else
                    player.sendMessage("§cBitte benutze §6/inv save, /inv get§c!");

            } else
                player.sendMessage("§cBitte benutze §6/inv save, /inv get§c!");
        }
        return false;
    }
}
