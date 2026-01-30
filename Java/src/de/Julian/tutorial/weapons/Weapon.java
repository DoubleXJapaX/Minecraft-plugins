package de.Julian.tutorial.weapons;

import de.Julian.tutorial.main.Main;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.ArrayList;

public abstract class Weapon {

    private Main plugin;
    private Material material;
    private long reloadTime;
    private ArrayList<String> shotWeapon;

    public Weapon(Main plugin, Material material, long reloadTime) {
        this.plugin = plugin;
        this.material = material;
        this.reloadTime = reloadTime;
    }

    public void shoot(Player player) {
        if (!shotWeapon.contains(player.getName())) {
            shotWeapon.add(player.getName());
            shootEffects();
            Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, new Runnable() {
                @Override
                public void run() {
                    shotWeapon.remove(player.getName());
                }
            }, reloadTime);
        } else
            player.sendMessage("§cDie Waffe lädt gerade nach.");
    }

    public abstract void shootEffects();

    public Material getMaterial() {
        return material;
    }
}
