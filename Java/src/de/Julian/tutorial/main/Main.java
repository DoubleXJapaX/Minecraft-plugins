package de.Julian.tutorial.main;

import de.Julian.tutorial.commands.*;
import de.Julian.tutorial.listeners.JoinListener;
import de.Julian.tutorial.listeners.KlickListener;
import de.Julian.tutorial.listeners.TNTListener;
import de.Julian.tutorial.util.RecipeLoader;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandExecutor;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Recipe;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

    private static Main plugin;

    public void onEnable() {
        plugin = this;
        MuteCommand muteCommand = new MuteCommand();
        new RecipeLoader().registerRecipe();

        getCommand("heal").setExecutor(new HealCommand());
        getCommand("kit").setExecutor(new KitCommand());
        getCommand("setspawn").setExecutor(new Setspawn());
        getCommand("spawn").setExecutor(new Spawn());
        getCommand("doomsday").setExecutor(new PartyCommand());
        getCommand("cc").setExecutor(new ChatClearCommand());
        getCommand("mute").setExecutor(muteCommand);
        getCommand("party").setExecutor(new PartyyCommand());
        getCommand("inv").setExecutor(new InvCommand());
        getCommand("fly").setExecutor(new FlyCommand());

        PluginManager pluginManager = Bukkit.getPluginManager();
        pluginManager.registerEvents(new JoinListener(), this);
        pluginManager.registerEvents(new KlickListener(), this);
        pluginManager.registerEvents(new TNTListener(), this);
        pluginManager.registerEvents(muteCommand, this);

        for (Player current : Bukkit.getOnlinePlayers()) {
            current.sendMessage("§aWillkommen auf dem Server §6" + current.getName() + "§a!");
        }

        System.out.println("Plugin Tutorial v1.0 enabled");
    }

    public static Main getPlugin() {
        return plugin;
    }
}