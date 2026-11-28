package me.carson.terrariaItems.debuffsFolder.Debuffs;

import me.carson.terrariaItems.debuffsFolder.Debuff;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

public class Ichor extends Debuff{


    public Ichor(Plugin plugin) {
        super(plugin,"Ichor",new Particle.DustOptions(Color.fromRGB(254, 202, 80), 1f));
    }

    @Override
    public void applyDebuff(LivingEntity target, int duration) {
        if (getRecord(target, this) == null) {
            spawnParticles(target);
            target.getAttribute(Attribute.ARMOR).addModifier(new AttributeModifier(new NamespacedKey(plugin,"ichor"),-10, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.ANY));
        }
        BukkitTask[] task = new BukkitTask[1];
        task[0]= Bukkit.getScheduler().runTaskLater(plugin, () -> {
            cancelDebuff(target);
        }, duration);
        addDebuffList(target,this,task[0]);
    }

    @Override
    public void cancelDebuff(LivingEntity target) {
        target.getAttribute(Attribute.ARMOR).removeModifier(new AttributeModifier(new NamespacedKey(plugin,"ichor"),-10, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.ANY));
        removeDebuff(target,this);
    }

}
