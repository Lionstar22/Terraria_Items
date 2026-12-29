package me.carson.terrariaItems.projectilesFolder.boomerangProjectiles;

import me.carson.terrariaItems.projectilesFolder.BoomerangProjectile;
import org.bukkit.block.Block;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class WoodenBoomerangProjectile extends BoomerangProjectile {

    public WoodenBoomerangProjectile(Plugin plugin) {
        super(plugin, 4,  0.5, 20,0,1,0,"wooden_boomerang","WoodenBoomerangProjectile",null);
    }

    @Override
    public void hitEntityEffect(LivingEntity entity, Player player) {

    }

    @Override
    public void hitBlockEffect(Block block) {

    }
}
