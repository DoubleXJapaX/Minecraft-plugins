package de.Julian.tutorial.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class HealCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
        if (commandSender instanceof Player) {
            Player player = (Player) commandSender;
            if (player.hasPermission("tutorial.heal")) {
                if (strings.length == 0) {
                    player.setHealth(20);
                    player.setFoodLevel(20);
                    player.sendMessage("§6Du §awurdest geheilt!");
                } else if (strings.length == 1) {
                    Player target = Bukkit.getPlayer(strings[0]);
                    if(target != null) {
                        target.setHealth(20);
                        player.setFoodLevel(20);
                        player.sendMessage("§6Du §awurdest geheilt!");
                        player.sendMessage("§aDu hast den Spieler §6" + target.getName() + " §ageheilt.");
                    } else
                        player.sendMessage("§cDer Spieler §6" + strings[0] + " §cist nicht auf dem Server.");
                } else
                    player.sendMessage("§cBitte benutze §6/heal <Spieler>§c!");
            } else
                player.sendMessage("§cDazu hast du keine Rechte!");
        } else
            commandSender.sendMessage("This command is only available as a Player");

        return false;
    }
}
