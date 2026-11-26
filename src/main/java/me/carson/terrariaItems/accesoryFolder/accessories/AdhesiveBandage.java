package me.carson.terrariaItems.accesoryFolder.accessories;

import me.carson.terrariaItems.accesoryFolder.Accessory;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityPotionEffectEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;


public class AdhesiveBandage extends Accessory  {

    public AdhesiveBandage(Plugin plugin){
        super(plugin,"adhesive_bandage.name","#FF9696",Material.NETHER_BRICK,"adhesive_bandage","AdhesiveBandage","adhesive_bandage.lore");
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

    }


    public static ItemStack getItem(Plugin plugin) {
        return new AdhesiveBandage(plugin).createItem();
    }

}
