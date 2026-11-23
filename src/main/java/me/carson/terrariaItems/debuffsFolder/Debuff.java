package me.carson.terrariaItems.debuffsFolder;

import me.carson.terrariaItems.accesoryFolder.AccessoryManager;
import org.bukkit.Particle;
import org.bukkit.entity.LivingEntity;
import org.bukkit.plugin.Plugin;

public abstract class Debuff {

    public final Plugin plugin;
    public final AccessoryManager accessoryManager=AccessoryManager.getInstance();
    protected final Particle.DustOptions particle;

    public Debuff(Plugin plugin, Particle.DustOptions particle){
        this.plugin=plugin;
        this.particle = particle;
    }

    public abstract void applyDebuff(LivingEntity target, int duration);

    public abstract void applyDamagingDebuff(LivingEntity target, int duration);

    public void spawnParticles(LivingEntity entity){
        entity.getWorld().spawnParticle(Particle.DUST, entity.getEyeLocation(), 30, 0.5, 0.5, 0.5, 0,particle);
    }

}
