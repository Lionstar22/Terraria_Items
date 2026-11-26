package me.carson.terrariaItems.debuffsFolder.Debuffs;

import me.carson.terrariaItems.debuffsFolder.Debuff;
import org.bukkit.*;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

public class Freezing extends Debuff{


    public Freezing(Plugin plugin) {
        super(plugin,"Freezing",new Particle.DustOptions(Color.fromRGB(81, 236, 244), 1f));
    }

    @Override
    public void applyDebuff(LivingEntity target, int duration) {
        if(target instanceof Player player){
           if(accessoryManager().hasAccessory(player,"HandWarmer")){return;}
        }
        if (getRecord(target, this) == null) {
            spawnParticles(target);
            target.getAttribute(Attribute.MOVEMENT_SPEED).addModifier(new AttributeModifier(new NamespacedKey(plugin,"freezing_move_speed"),-99, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.ANY));
        }
        BukkitTask[] task = new BukkitTask[1];
        task[0]= Bukkit.getScheduler().runTaskLater(plugin, () -> {
            cancelDebuff(target);
        }, duration);
        addDebuffList(target,this,task[0]);
    }

    @Override
    public void cancelDebuff(LivingEntity target) {
        target.getAttribute(Attribute.MOVEMENT_SPEED).removeModifier(new AttributeModifier(new NamespacedKey(plugin,"freezing_move_speed"),0, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.ANY));
        removeDebuff(target,this);
    }
}
