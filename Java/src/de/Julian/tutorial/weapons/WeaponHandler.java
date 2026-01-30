package de.Julian.tutorial.weapons;

import de.Julian.tutorial.main.Main;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

import java.util.ArrayList;

public class WeaponHandler implements Listener {

    private ArrayList<Weapon> weapons;

    public WeaponHandler(Main plugin) {
        weapons = new ArrayList<>();
    }

    @EventHandler
    public void handleWeaponShot(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_AIR || event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        Weapon weapon = checkWeaponMaterial(event.getItem().getType());
        if (weapon != null);
        weapon.shoot(event.getPlayer());
    }

    private Weapon checkWeaponMaterial(Material material) {
        for (Weapon current : weapons) {
            if (current.getMaterial() == material)
                return current;
        }
        return null;
    }

}
