package me.carson.terrariaItems.armorFolder.armors.familiarSet;

import me.carson.terrariaItems.armorFolder.Armor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.Plugin;

public class FamiliarWig extends Armor {

    public FamiliarWig(Plugin plugin){
        super(plugin,"familiar_wig.name","#FFFFFF", Material.LEATHER_HELMET,"familiar_wig","familiar_set", EquipmentSlot.HEAD,"FamiliarWig","familiar_wig.lore","familiar_set");
    }

    @Override
    public void activateArmorEffect(Player player) {
    }

    @Override
    public void deactivateArmorEffect(Player player) {
    }

    public static ItemStack getItem(Plugin plugin) {
        ItemStack item=new FamiliarWig(plugin).createItem();
        ItemMeta meta=item.getItemMeta();
        meta.addAttributeModifier(Attribute.ARMOR,new AttributeModifier(new NamespacedKey(plugin,"familiar_wig_armor"),0.0, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.HEAD));
        item.setItemMeta(meta);
        return item;
    }

}
