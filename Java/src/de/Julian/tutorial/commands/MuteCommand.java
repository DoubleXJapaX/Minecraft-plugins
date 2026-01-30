package de.Julian.tutorial.commands;

import javafx.print.PageLayout;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import java.util.ArrayList;

public class MuteCommand implements CommandExecutor, Listener {

    private ArrayList<String> mutedPlayers = new ArrayList<>();

    @EventHandler
    public void handleMutedChat(AsyncPlayerChatEvent event) {
        Player player = event.getPlayer();
        if (mutedPlayers.contains(player.getName())) {
            player.sendMessage("§cDu bist aktuell gemutet und kannst daher nicht chatten!");
            event.setCancelled(true);
        }
    }

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
        if (commandSender instanceof Player) {
            Player player = (Player) commandSender;
            if (player.hasPermission("tutorial mute")) {
                if (strings.length == 1) {
                    Player target = Bukkit.getPlayer(strings[0]);
                    if (target != null) {

                        if (!mutedPlayers.contains(target.getName())) {
                            mutedPlayers.add(target.getName());
                            player.sendMessage("§aDer Spieler wurder gemutet!");
                            target.sendMessage("§cDu wurdest gemutet!");
                        } else {
                            mutedPlayers.remove(target.getName());
                            player.sendMessage("§aDer Spieler wurde entmutet");
                            target.sendMessage("§aDu wurdest entmutet!");
                        }
                    } else
                        player.sendMessage("§cDer Spieler §6" + strings[0] + " §cist nicht online!");
                } else
                    player.sendMessage("§cBitte benutze §6/mute <SPIELER>§c!");
            } else
                player.sendMessage("§cDazu hast du keine Rechte!");
        }
        return false;
    }
}
