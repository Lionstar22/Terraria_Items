package me.carson.terrariaItems.debuffsFolder;

import org.bukkit.entity.LivingEntity;
import org.bukkit.plugin.Plugin;

public abstract class Debuff {

    public final Plugin plugin;

    public Debuff(Plugin plugin){
        this.plugin=plugin;
    }

    public abstract void applyDebuff(LivingEntity target, int duration);

    public abstract void applyDamagingDebuff();

}
