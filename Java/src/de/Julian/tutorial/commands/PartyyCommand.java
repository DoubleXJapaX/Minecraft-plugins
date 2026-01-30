package de.Julian.tutorial.commands;

import de.Julian.tutorial.main.Main;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class PartyyCommand implements CommandExecutor {

    private int taskID;

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
        if (commandSender instanceof Player)
            taskID = Bukkit.getScheduler().scheduleSyncRepeatingTask(Main.getPlugin(), new Runnable() {
                int countdown = 60;

                @Override
                public void run() {
                    switch (countdown) {
                        case 60:
                        case 30:
                        case 15:
                        case 10:
                        case 5:
                        case 3:
                        case 2:
                            Bukkit.broadcastMessage("§7Die Party startet in §6" + countdown + " Sekunden");
                            break;
                        case 1:
                            Bukkit.broadcastMessage("§7Die Party startet in §61er Sekunde");
                            break;
                        case 0:
                            Bukkit.broadcastMessage("§6§lDie Party beginnt!");
                            Bukkit.getScheduler().cancelTask(taskID);
                            return;
                        default:
                            break;
                    }
                    countdown--;
                }
            }, 0, 20);

        return false;
    }
}
