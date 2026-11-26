package me.carson.terrariaItems.materialsFolder.materials;

import me.carson.terrariaItems.materialsFolder.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class MolluskHusk extends Material {

    public MolluskHusk(Plugin plugin) {
        super(plugin,"mollusk_husk.name","#FF96FF", org.bukkit.Material.BRICK,"mollusk_husk","MolluskHusk","mollusk_husk.lore");
    }

    public static ItemStack getItem(Plugin plugin) {
        return new MolluskHusk(plugin).createItem();
    }
}
