package me.carson.terrariaItems.debuffsFolder.Debuffs;

import me.carson.terrariaItems.debuffsFolder.Debuff;
import org.bukkit.*;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.entity.LivingEntity;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.plugin.Plugin;

public class Freezing extends Debuff{


    public Freezing(Plugin plugin) {
        super(plugin);
    }

    @Override
    public void applyDebuff(LivingEntity target, int duration) {
        double temp=target.getAttribute(Attribute.MOVEMENT_SPEED).getValue();
        target.getAttribute(Attribute.MOVEMENT_SPEED).addModifier(new AttributeModifier(new NamespacedKey(plugin,"freezing_move_speed"),-temp, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.ANY));
        Bukkit.getScheduler().runTaskLater(plugin, () -> {
            target.getAttribute(Attribute.MOVEMENT_SPEED).removeModifier(new AttributeModifier(new NamespacedKey(plugin,"freezing_move_speed"),-temp, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.ANY));
        }, duration);
    }

    @Override
    public void applyDamagingDebuff() {

    }
}
