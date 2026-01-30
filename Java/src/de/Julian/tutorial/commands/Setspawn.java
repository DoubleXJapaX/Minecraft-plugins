package de.Julian.tutorial.commands;

import de.Julian.tutorial.main.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

public class Setspawn implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {

        if(commandSender instanceof Player) {
            Player player = (Player) commandSender;
            if (player.hasPermission("tutorial.setspawn")) {
                if (strings.length == 0) {

                    FileConfiguration config = Main.getPlugin().getConfig();
                    config.set("Spawn.World", player.getWorld().getName());
                    config.set("Spawn.X", player.getLocation().getX());
                    config.set("Spawn.Y", player.getLocation().getY());
                    config.set("Spawn.Z", player.getLocation().getZ());
                    config.set("Spawn.Yaw", player.getLocation().getYaw());
                    config.set("Spawn.Pitch", player.getLocation().getPitch());
                    Main.getPlugin().saveConfig();
                    player.sendMessage("§aDein Spawnpunkt wurde gespeichert!");
                } else
                    player.sendMessage("§cBitte benutze §6/setspawn§c!");

            } else
                player.sendMessage("§cDazu hast du keine Rechte!");
        }

        return false;
    }
}
