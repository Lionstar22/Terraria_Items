package me.carson.terrariaItems.weaponsFolder.weapons.meleeFolder.melee;

import me.carson.terrariaItems.projectilesFolder.boomerangProjectiles.WoodenBoomerangProjectile;
import me.carson.terrariaItems.projectilesFolder.projectiles.Leaf;
import me.carson.terrariaItems.weaponsFolder.weapons.meleeFolder.Sword;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.Plugin;

import java.util.HashMap;
import java.util.UUID;

public class WoodenBoomerang extends Sword {

    WoodenBoomerangProjectile woodenBoomerangProjectile=new WoodenBoomerangProjectile(plugin);

    public WoodenBoomerang(Plugin plugin) {
        super(plugin,"wooden_boomerang.name","#9696FF",Material.ECHO_SHARD,"wooden_boomerang","WoodenBoomerang",0,0,0,0,0,"wooden_boomerang.lore");
    }

    public static ItemStack getItem(Plugin plugin) {
        return new WoodenBoomerang(plugin).createItem();
    }

    @Override
    public void leftActivate(Player player) {
        if(woodenBoomerangProjectile.createBoomerang(player)){
            player.getWorld().playSound(player.getLocation(), "terraria:sword_use", 1.0F, 1.0F);
        }
    }

    @Override
    public void rightActivate(Player player) {
        leftActivate(player);
    }
}
