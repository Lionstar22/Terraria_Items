package me.carson.terrariaItems.projectilesFolder.boomerangProjectiles;

import me.carson.terrariaItems.projectilesFolder.BoomerangProjectile;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.block.Block;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class FlamarangProjectile extends BoomerangProjectile {

    public FlamarangProjectile(Plugin plugin) {
        super(plugin, 9,  0.9, 20,0,1,0,"flamarang","FlamarangProjectile",new Particle.DustOptions(Color.fromRGB(252, 102, 25), 1f));
    }

    @Override
    public void hitEntityEffect(LivingEntity entity, Player player) {
        if(Math.random()<0.5){
            entity.setFireTicks(60);
        }
    }

    @Override
    public void hitBlockEffect(Block block) {

    }
}
