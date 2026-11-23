package me.carson.terrariaItems.debuffsFolder.Debuffs;

import me.carson.terrariaItems.debuffsFolder.Debuff;
import org.bukkit.*;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.damage.DamageSource;
import org.bukkit.damage.DamageType;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

public class AcidVenom extends Debuff{


    public AcidVenom(Plugin plugin) {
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
        spawnParticles(target);
        final int[] tick = {0};
        Bukkit.getScheduler().runTaskTimer(plugin, task -> {
            tick[0]++;
            if(tick[0]%5==0){
                int temp= target.getMaximumNoDamageTicks();
                target.setMaximumNoDamageTicks(0);
                DamageSource source = DamageSource.builder(DamageType.MAGIC).build();
                target.damage(1,source);
                target.setMaximumNoDamageTicks(temp);
            }
            if (tick[0] >= duration) {
                task.cancel();
            }
        }, 0, 1);
    }
}
