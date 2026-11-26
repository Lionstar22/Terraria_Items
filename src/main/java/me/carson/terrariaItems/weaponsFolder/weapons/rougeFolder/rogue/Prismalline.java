package me.carson.terrariaItems.weaponsFolder.weapons.rougeFolder.rogue;

import me.carson.terrariaItems.projectilesFolder.rougeProjectiles.CrystallineProjectile;
import me.carson.terrariaItems.projectilesFolder.rougeProjectiles.PrismallineProjectile;
import me.carson.terrariaItems.weaponsFolder.weapons.rougeFolder.Rogue;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class Prismalline extends Rogue {

    public Prismalline(Plugin plugin) {
        super(plugin,"prismalline.name","#FF96FF", Material.PRISMARINE,"prismalline","Prismalline",10,0.9f,8,0,40,"prismalline.lore");
    }

    public static ItemStack getItem(Plugin plugin) {
        return new Prismalline(plugin).createItem();
    }

    @Override
    public void leftActivate(Player player) {
        player.getWorld().playSound(player.getLocation(), "terraria:sword_use", 1.0F, 1.0F);
        new PrismallineProjectile(plugin).createPrismallineProj(player,stealthManager.getStealth(player.getUniqueId()),stealthManager.isStealthStrike(player));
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
