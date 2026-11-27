package me.carson.terrariaItems.projectilesFolder.projectiles;

import me.carson.terrariaItems.projectilesFolder.Projectile;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.block.Block;
import org.bukkit.damage.DamageType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class BeamSwordBeam extends Projectile {

    public BeamSwordBeam(Plugin plugin) {
        super(plugin, 0,  "beam_sword_beam", "BeamSwordBeam",1,3, DamageType.PLAYER_ATTACK,new Particle.DustOptions(Color.fromRGB(255, 201, 14), 0.5f),0);
    }

    @Override
    public void hitEntityEffect(LivingEntity entity, Player player) {

    }

    @Override
    public void hitBlockEffect(Block block) {

    }
}
