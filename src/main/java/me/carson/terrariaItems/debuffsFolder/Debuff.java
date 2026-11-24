package me.carson.terrariaItems.debuffsFolder;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import me.carson.terrariaItems.accesoryFolder.AccessoryManager;
import org.bukkit.Particle;
import org.bukkit.entity.LivingEntity;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

import java.util.Objects;

public abstract class Debuff {

    public final Plugin plugin;
    protected final String debuffID;
    public final AccessoryManager accessoryManager=AccessoryManager.getInstance();
    protected final Particle.DustOptions particle;
    private record debuffRecord(String debuff,BukkitTask task) {}
    private final Multimap<LivingEntity, debuffRecord> debuffList= ArrayListMultimap.create();

    public Debuff(Plugin plugin,String debuffID, Particle.DustOptions particle){
        this.plugin=plugin;
        this.debuffID=debuffID;
        this.particle = particle;
    }

    public abstract void applyDebuff(LivingEntity target, int duration);

    public void spawnParticles(LivingEntity entity){
        entity.getWorld().spawnParticle(Particle.DUST, entity.getEyeLocation(), 30, 0.5, 0.5, 0.5, 0,particle);
    }

    public debuffRecord getRecord(LivingEntity entity,String debuff){
        if(!debuffList.containsKey(entity)){
            return null;
        } else{
            for(debuffRecord record: debuffList.get(entity)){
                if(Objects.equals(record.debuff, debuff)){
                    return record;
                }
            }
        }
        return null;
    }

    public void addDebuffList(LivingEntity entity, String debuff, BukkitTask bukkitTask){
        debuffRecord record= getRecord(entity,debuff);
        if(record!=null){
            record.task.cancel();
            debuffList.remove(entity,record);
        }
        debuffList.put(entity,new debuffRecord(debuff,bukkitTask));
    }

    public void removeDebuff(LivingEntity entity, String debuff){
        debuffRecord record= getRecord(entity,debuff);
        if(record!=null){
            record.task.cancel();
            debuffList.remove(entity,record);
        }
    }

}
