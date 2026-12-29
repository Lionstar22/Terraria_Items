package me.carson.terrariaItems.weaponsFolder.weapons.meleeFolder.melee;

import me.carson.terrariaItems.projectilesFolder.boomerangProjectiles.EnchantedBoomerangProjectile;
import me.carson.terrariaItems.projectilesFolder.boomerangProjectiles.WoodenBoomerangProjectile;
import me.carson.terrariaItems.weaponsFolder.weapons.meleeFolder.Sword;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class EnchantedBoomerang extends Sword {

    EnchantedBoomerangProjectile enchantedBoomerangProjectile=new EnchantedBoomerangProjectile(plugin);

    public EnchantedBoomerang(Plugin plugin) {
        super(plugin,"enchanted_boomerang.name","#9696FF",Material.ECHO_SHARD,"enchanted_boomerang","EnchantedBoomerang",0,0,0,0,0,"enchanted_boomerang.lore");
    }

    public static ItemStack getItem(Plugin plugin) {
        return new EnchantedBoomerang(plugin).createItem();
    }

    @Override
    public void leftActivate(Player player) {
        if(enchantedBoomerangProjectile.createBoomerang(player)){
            player.getWorld().playSound(player.getLocation(), "terraria:sword_use", 1.0F, 1.0F);
        }
    }

    @Override
    public void rightActivate(Player player) {
        leftActivate(player);
    }
}
