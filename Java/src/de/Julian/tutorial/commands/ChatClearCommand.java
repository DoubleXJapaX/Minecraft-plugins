package de.Julian.tutorial.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ChatClearCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
        if (commandSender instanceof Player) {
            Player player = (Player) commandSender;
            if (player.hasPermission("tutorial.cc")) {
                if (strings.length == 0) {

                    for (int i = 0; i <= 200; i++)
                        Bukkit.broadcastMessage(" ");
                    Bukkit.broadcastMessage("§aDer Chat wurde von §6" + player.getName() + " §ageleert");

                } else
                    player.sendMessage("§cBitte benutze §6/cc§c!");
            } else
                player.sendMessage("§cDazu hast du keine Rechte!");
        }
        return false;
    }
}
