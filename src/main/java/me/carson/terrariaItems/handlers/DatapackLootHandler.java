package me.carson.terrariaItems.handlers;

import me.carson.terrariaItems.accesoryFolder.accessories.*;
import me.carson.terrariaItems.miscFolder.fishingRods.FiberglassFishingPole;
import me.carson.terrariaItems.toolFolder.tools.MagicMirror;
import me.carson.terrariaItems.weaponsFolder.weapons.gunFolder.guns.Boomstick;
import me.carson.terrariaItems.weaponsFolder.weapons.meleeFolder.melee.Starfury;
import org.bukkit.Bukkit;
import org.bukkit.block.Container;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.world.LootGenerateEvent;
import org.bukkit.plugin.Plugin;

public class DatapackLootHandler implements Listener {

    private final Plugin plugin;

    public DatapackLootHandler(Plugin plugin){
        this.plugin=plugin;
        Bukkit.getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void onSkyIslandLoot(LootGenerateEvent e) {
        String table= String.valueOf(e.getLootTable().getKey());
        if (!(e.getInventoryHolder() instanceof Container c)) return;
        e.setCancelled(true);
        double rand=Math.random();

        switch (table){
            case "ti_pack:chests/sky_island" -> {
                if(rand<0.3333){
                    c.getInventory().setItem(13, Starfury.getItem(plugin));
                } else if (rand<0.666) {
                    c.getInventory().setItem(13, RedBalloon.getItem(plugin));
                }else {
                    c.getInventory().setItem(13, LuckyHorseshoe.getItem(plugin));
                }
            }
            case "ti_pack:chests/jungle_shrine" -> {
                if(rand<0.25){
                    c.getInventory().setItem(13, AnkletOfTheWind.getItem(plugin));
                } else if (rand<0.5) {
                    c.getInventory().setItem(13, Boomstick.getItem(plugin));
                } else if (rand<0.75) {
                    c.getInventory().setItem(13, FeralClaws.getItem(plugin));
                } else {
                    c.getInventory().setItem(13, FiberglassFishingPole.getItem(plugin));
                }
            }
            case "ti_pack:chests/underground_cabin" -> {
                if(rand<0.25){
                    c.getInventory().setItem(13, BandOfRegeneration.getItem(plugin));
                } else if (rand<0.5) {
                    c.getInventory().setItem(13, MagicMirror.getItem(plugin));
                } else if (rand<0.75) {
                    c.getInventory().setItem(13, CloudInABottle.getItem(plugin));
                } else {
                    c.getInventory().setItem(13, LavaCharm.getItem(plugin));
                }
            }
        }
    }

}
