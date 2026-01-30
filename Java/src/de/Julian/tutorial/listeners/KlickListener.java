package de.Julian.tutorial.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerJoinEvent;

public class KlickListener implements Listener {

    @EventHandler
    public void handleClick(InventoryClickEvent event) {
        if (event.getInventory().getName().equals("§6§lKit-Inventar")) {
            event.setCancelled(true);
        }
    }
}
