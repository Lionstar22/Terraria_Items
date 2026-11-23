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

public class Ichor extends Debuff{


    public Ichor(Plugin plugin) {
        super(plugin,new Particle.DustOptions(Color.fromRGB(254, 202, 80), 1f));
    }

    @Override
    public void applyDebuff(LivingEntity target, int duration) {
        spawnParticles(target);
        target.getAttribute(Attribute.ARMOR).addModifier(new AttributeModifier(new NamespacedKey(plugin,"ichor"),-6, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.ANY));
        Bukkit.getScheduler().runTaskLater(plugin, () -> {
            target.getAttribute(Attribute.ARMOR).removeModifier(new AttributeModifier(new NamespacedKey(plugin,"ichor"),-6, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.ANY));
        }, duration);
    }

    @Override
    public void applyDamagingDebuff(LivingEntity target, int duration) {

    }
}
