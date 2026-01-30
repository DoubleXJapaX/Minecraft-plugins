package de.Julian.tutorial.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.entity.EntityType;

public class TNTListener implements Listener {

    @EventHandler
    public void onTntExplode(EntityExplodeEvent event) {
        if (event.getEntity().hasMetadata("noBlockDamage")) {
            event.blockList().clear();
        }
    }
}
