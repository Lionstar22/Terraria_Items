package me.carson.terrariaItems.weaponsFolder.weapons.meleeFolder.melee;

import me.carson.terrariaItems.projectilesFolder.boomerangProjectiles.FlamarangProjectile;
import me.carson.terrariaItems.projectilesFolder.boomerangProjectiles.WoodenBoomerangProjectile;
import me.carson.terrariaItems.projectilesFolder.projectiles.FlamingMaceProjectile;
import me.carson.terrariaItems.weaponsFolder.weapons.meleeFolder.Sword;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class Flamarang extends Sword {

    FlamarangProjectile flamarangProjectile=new FlamarangProjectile(plugin);

    public Flamarang(Plugin plugin) {
        super(plugin,"flamarang.name","#FFC896",Material.ECHO_SHARD,"flamarang","Flamarang",0,0,0,0,0,"flamarang.lore");
    }

    public static ItemStack getItem(Plugin plugin) {
        return new Flamarang(plugin).createItem();
    }

    @Override
    public void leftActivate(Player player) {
        if(flamarangProjectile.createBoomerang(player)){
            player.getWorld().playSound(player.getLocation(), "terraria:sword_use", 1.0F, 1.0F);
        }
    }

    @Override
    public void rightActivate(Player player) {
        leftActivate(player);
    }
}
