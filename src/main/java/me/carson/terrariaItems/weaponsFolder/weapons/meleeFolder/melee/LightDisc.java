package me.carson.terrariaItems.weaponsFolder.weapons.meleeFolder.melee;

import me.carson.terrariaItems.projectilesFolder.boomerangProjectiles.LightDiscProjectile;
import me.carson.terrariaItems.weaponsFolder.weapons.meleeFolder.Sword;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class LightDisc extends Sword {

    LightDiscProjectile lightDiscProjectile=new LightDiscProjectile(plugin);

    public LightDisc(Plugin plugin) {
        super(plugin,"light_disc.name","#FF96FF",Material.ECHO_SHARD,"light_disc","LightDisc",0,0,0,0,0,"light_disc.lore");
    }

    public static ItemStack getItem(Plugin plugin) {
        return new LightDisc(plugin).createItem();
    }

    @Override
    public void leftActivate(Player player) {
        if(lightDiscProjectile.createBoomerang(player)){
            player.getWorld().playSound(player.getLocation(), "terraria:sword_use", 1.0F, 1.0F);
        }
    }

    @Override
    public void rightActivate(Player player) {
        leftActivate(player);
    }
}
