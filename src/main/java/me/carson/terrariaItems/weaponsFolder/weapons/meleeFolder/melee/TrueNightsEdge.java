package me.carson.terrariaItems.weaponsFolder.weapons.meleeFolder.melee;

import me.carson.terrariaItems.weaponsFolder.weapons.meleeFolder.Sword;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.Plugin;

public class TrueNightsEdge extends Sword {

    public TrueNightsEdge(Plugin plugin) {
        super(plugin,"true_nights_edge.name","#FFC896", Material.NETHERITE_SWORD,"true_nights_edge","TrueNightsEdge",0,0,0,0,0,"true_nights_edge.lore");
    }

    public static ItemStack getItem(Plugin plugin) {
        ItemStack item=new TrueNightsEdge(plugin).createItem();
        ItemMeta meta= item.getItemMeta();
        meta.addEnchant(Enchantment.KNOCKBACK,1,true);
        meta.addEnchant(Enchantment.SWEEPING_EDGE,1,true);
        meta.setEnchantmentGlintOverride(false);
        meta.addAttributeModifier(Attribute.ENTITY_INTERACTION_RANGE, new AttributeModifier(new NamespacedKey(plugin,"range"),1.0, AttributeModifier.Operation.ADD_NUMBER,EquipmentSlotGroup.MAINHAND));
        meta.addAttributeModifier(Attribute.ATTACK_DAMAGE,new AttributeModifier(new NamespacedKey(plugin,"attack"),19, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.MAINHAND));
        item.setItemMeta(meta);
        return item;
    }

    @Override
    public void leftActivate(Player player) {
        player.getWorld().playSound(player.getLocation(), "terraria:sword_use", 1.0F, 1.0F);
    }

    @Override
    public void rightActivate(Player player) {

    }

}
