package me.carson.terrariaItems.accesoryFolder.accessories;

import me.carson.terrariaItems.accesoryFolder.Accessory;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityPotionEffectEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffectType;


public class MedicatedBandage extends Accessory  {

    public MedicatedBandage(Plugin plugin){
        super(plugin,"medicated_bandage.name","#FF96FF",Material.NETHER_BRICK,"medicated_bandage","MedicatedBandage","medicated_bandage.lore");
    }

    @Override
    public void activateEffect(Player player){
    }

    @Override
    public void deactivateEffect(Player player) {
    }

    @Override
    public void onPlayerHit(Player player, EntityDamageEvent event) {

    }

    @Override
    public void onPlayerEffect(Player player, EntityPotionEffectEvent event) {
        if(event.getNewEffect() == null){return;}
        if(event.getNewEffect().getType()== PotionEffectType.POISON){
            event.setCancelled(true);
        }
    }


    public static ItemStack getItem(Plugin plugin) {
        return new MedicatedBandage(plugin).createItem();
    }

}
