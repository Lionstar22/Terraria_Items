package me.carson.terrariaItems.projectilesFolder.boomerangProjectiles;

import me.carson.terrariaItems.projectilesFolder.BoomerangProjectile;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.block.Block;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class EnchantedBoomerangProjectile extends BoomerangProjectile {

    public EnchantedBoomerangProjectile(Plugin plugin) {
        super(plugin, 6,  0.7, 20,0,1,0,"enchanted_boomerang","EnchantedBoomerangProjectile",new Particle.DustOptions(Color.fromRGB(121, 152, 239), 1f));
    }

    @Override
    public void hitEntityEffect(LivingEntity entity, Player player) {

    }

    @Override
    public void hitBlockEffect(Block block) {

    }
}
