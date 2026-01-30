package de.Julian.tutorial.commands;

import de.Julian.tutorial.main.Main;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.metadata.FixedMetadataValue;

import org.bukkit.plugin.java.JavaPlugin;

public class PartyCommand implements CommandExecutor {

    private int countdownTask;
    private int tntTask;

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!(sender instanceof Player)) return true;
        Player player = (Player) sender;

        countdownTask = Bukkit.getScheduler().scheduleSyncRepeatingTask(
                Main.getPlugin(),
                new Runnable() {

                    int countdown = 5;

                    @Override
                    public void run() {

                        if (countdown <= 0) {
                            Bukkit.broadcastMessage("§6§lDer Weltuntergang hat begonnen!");
                            Bukkit.getScheduler().cancelTask(countdownTask);
                            startTNT(player);
                            return;
                        }

                        Bukkit.broadcastMessage("§7Weltuntergang in: §f" + countdown + "§fs");
                        countdown--;
                    }
                },
                0L,
                20L
        );

        return true;
    }

    private void startTNT(Player player) {

        tntTask = Bukkit.getScheduler().scheduleSyncRepeatingTask(
                Main.getPlugin(),
                new Runnable() {

                    int i = 0;

                    @Override
                    public void run() {

                        if (i >= 100) {
                            Bukkit.getScheduler().cancelTask(tntTask);
                            return;
                        }

                        TNTPrimed tnt = player.getWorld().spawn(player.getLocation(), TNTPrimed.class);
                        tnt.setMetadata("noBlockDamage", new FixedMetadataValue(Main.getPlugin(), true));
                        tnt.setFuseTicks(20);

                        i++;
                    }
                },
                0L,
                0L
        );
    }
}
