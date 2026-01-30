package de.Julian.tutorial.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class FlyCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
        if (commandSender instanceof Player) {
            Player player = (Player) commandSender;

            if (player.hasPermission("tutorial.fly")) {
                if (strings.length == 0) {
                    if (player.getAllowFlight()) {
                        player.setFlying(false);
                        player.setAllowFlight(false);
                        player.sendMessage("§cDu kannst nun nicht mehr fliegen!");
                    } else {
                        player.setAllowFlight(true);
                        player.setFlying(true);
                        player.sendMessage("§aDu kannst jetzt fliegen!");
                    }
                } else
                    player.sendMessage("§cBitte benutze §6/fly§c!");
            } else
                player.sendMessage("§cDazu hast du keine Rechte!");
        }
        return false;
    }
}
