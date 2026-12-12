package me.carson.terrariaItems.handlers;

import me.carson.terrariaItems.accesoryFolder.accessories.*;
import me.carson.terrariaItems.miscFolder.fishingRods.FiberglassFishingPole;
import me.carson.terrariaItems.toolFolder.tools.MagicMirror;
import me.carson.terrariaItems.weaponsFolder.weapons.gunFolder.guns.Boomstick;
import me.carson.terrariaItems.weaponsFolder.weapons.meleeFolder.melee.Starfury;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.block.Container;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.world.LootGenerateEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

public class DatapackLootHandler implements Listener {

    private final Plugin plugin;
    private ArrayList<ItemStack> skyIslandPrimary=new ArrayList<>();
    private ArrayList<ItemStack> jungleShrinePrimary=new ArrayList<>();
    private ArrayList<ItemStack> cabinPrimary=new ArrayList<>();

    public DatapackLootHandler(Plugin plugin){
        this.plugin=plugin;

        skyIslandPrimary.addAll(Set.of(Starfury.getItem(plugin),RedBalloon.getItem(plugin),LuckyHorseshoe.getItem(plugin)));
        jungleShrinePrimary.addAll(Set.of(AnkletOfTheWind.getItem(plugin),Boomstick.getItem(plugin),FeralClaws.getItem(plugin),FiberglassFishingPole.getItem(plugin)));
        cabinPrimary.addAll(Set.of(BandOfRegeneration.getItem(plugin),MagicMirror.getItem(plugin),CloudInABottle.getItem(plugin),LavaCharm.getItem(plugin)));

        Bukkit.getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void onGenerateLoot(LootGenerateEvent e) {
        String table= String.valueOf(e.getLootTable().getKey());
        if (!(e.getInventoryHolder() instanceof Container c)) return;

        switch (table){
            case "ti_pack:chests/sky_island" -> {
                swapLoot(e.getLoot(),skyIslandPrimary);
            }
            case "ti_pack:chests/jungle_shrine" -> {
                swapLoot(e.getLoot(),jungleShrinePrimary);
            }
            case "ti_pack:chests/underground_cabin" -> {
                swapLoot(e.getLoot(),cabinPrimary);
            }
        }
    }

    private ItemStack getRandom(ArrayList<ItemStack> list) {
        int rand = ThreadLocalRandom.current().nextInt(list.size());
        return list.get(rand).clone();
    }

    private void swapLoot(List<ItemStack> loot, ArrayList<ItemStack> itemList) {
        for (int i = 0; i < loot.size(); i++) {
            ItemStack stack = loot.get(i);
            if (stack != null && stack.getType() == Material.GOLD_INGOT) {
                loot.set(i, getRandom(itemList));
            }
        }
    }

}
