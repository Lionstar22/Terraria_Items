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

public class BrokenArmor extends Debuff{


    public BrokenArmor(Plugin plugin) {
        super(plugin,"BrokenArmor",new Particle.DustOptions(Color.fromRGB(157, 157, 186), 1f));
    }

    @Override
    public void applyDebuff(LivingEntity target, int duration) {
        if(target instanceof Player player){
            if(accessoryManager().hasAccessory(player,"ArmorPolish")){return;}
            if(accessoryManager().hasAccessory(player,"ArmorBracing")){return;}
            if(accessoryManager().hasAccessory(player,"AnkhCharm")){return;}
            if(accessoryManager().hasAccessory(player,"AnkhShield")){return;}
        }
        double halfArmor=target.getAttribute(Attribute.ARMOR).getValue()/2;
        if (getRecord(target, this) == null) {
            spawnParticles(target);
            target.getAttribute(Attribute.ARMOR).addModifier(new AttributeModifier(new NamespacedKey(plugin,"BrokenArmor"),-halfArmor, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.ANY));
        }
        BukkitTask[] task = new BukkitTask[1];
        task[0]= Bukkit.getScheduler().runTaskLater(plugin, () -> {
            cancelDebuff(target);
        }, duration);
        addDebuffList(target,this,task[0]);
    }

    @Override
    public void cancelDebuff(LivingEntity target) {
        target.getAttribute(Attribute.ARMOR).removeModifier(new AttributeModifier(new NamespacedKey(plugin,"BrokenArmor"),0, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.ANY));
        removeDebuff(target,this);
    }

}
