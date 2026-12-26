package me.carson.terrariaItems.weaponsFolder.weapons.rougeFolder.rogue;

import me.carson.terrariaItems.projectilesFolder.rougeProjectiles.CrystallineProjectile;
import me.carson.terrariaItems.weaponsFolder.weapons.rougeFolder.Rogue;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class Crystalline extends Rogue {

    public Crystalline(Plugin plugin) {
        super(plugin,"crystalline.name","#96FF96", Material.NAUTILUS_SHELL,"crystalline","Crystalline",5,0.75f,3,0,40,"crystalline.lore");
    }

    public static ItemStack getItem(Plugin plugin) {
        return new Crystalline(plugin).createItem();
    }

    @Override
    public void leftActivate(Player player) {
        player.getWorld().playSound(player.getLocation(), "terraria:sword_use", 1.0F, 1.0F);
        new CrystallineProjectile(plugin).createCrystallineProj(player,stealthManager.getStealth(player.getUniqueId()),stealthManager.isStealthStrike(player));
        stealthManager.reduceStealth(player);
        stealthManager.startStealthRegenDelay(player);
    }

    @Override
    public void rightActivate(Player player) {
        leftActivate(player);
    }

    @Override
    public void stealthAttack(Player player) {

    }
}
