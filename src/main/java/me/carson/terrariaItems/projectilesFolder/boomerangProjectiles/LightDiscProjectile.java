package me.carson.terrariaItems.projectilesFolder.boomerangProjectiles;

import me.carson.terrariaItems.projectilesFolder.BoomerangProjectile;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.block.Block;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class LightDiscProjectile extends BoomerangProjectile {

    public LightDiscProjectile(Plugin plugin) {
        super(plugin, 12,  1.15, 20,4,6,0,"light_disc","LightDiscProjectile",new Particle.DustOptions(Color.fromRGB(92, 124, 236), 1f));
    }

    @Override
    public void hitEntityEffect(LivingEntity entity, Player player) {

    }

    @Override
    public void hitBlockEffect(Block block) {

    }
}
