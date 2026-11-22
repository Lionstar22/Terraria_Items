package me.carson.terrariaItems.handlers;

import me.carson.terrariaItems.accesoryFolder.Accessory;
import me.carson.terrariaItems.armorFolder.Armor;
import me.carson.terrariaItems.materialsFolder.Material;
import me.carson.terrariaItems.miscFolder.BasicItems.*;
import me.carson.terrariaItems.miscFolder.fishingRods.*;
import me.carson.terrariaItems.miscFolder.hats.*;
import me.carson.terrariaItems.toolFolder.Tool;
import me.carson.terrariaItems.weaponsFolder.Weapon;

import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;


import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

public class ItemRegistry {

    private final Plugin plugin;
    private static ItemRegistry instance;
    private final Collection<ItemStack> registry=new ArrayList<>();

    private ItemRegistry(Plugin plugin) {
        this.plugin=plugin;
    }

    public void addFromWeapon(Map<String, Weapon> map){
        for(Weapon item:map.values()){
            addItem(item.createItem());
        }
    }

    public void addFromTool(Map<String, Tool> map){
        for(Tool item:map.values()){
            addItem(item.createItem());
        }
    }

    public void addFromArmor(Map<String, Armor> map){
        for(Armor item:map.values()){
            addItem(item.createItem());
        }
    }

    public void addFromAccessory(Map<String, Accessory> map){
        for(Accessory item:map.values()){
            addItem(item.createItem());
        }
    }

    public void addFromMaterials(ArrayList<Material> list){
        for(Material item:list){
            addItem(item.createItem());
        }
    }

    public void addItem(ItemStack itemStack){
        if(itemStack==null){return;}
        registry.add(itemStack);
    }

    private void addOtherItems(){
        addItem(new BonePickaxe(plugin).createItem());
        addItem(new PickaxeAxe(plugin).createItem());
        addItem(new ChumCaster(plugin).createItem());
        addItem(new FiberglassFishingPole(plugin).createItem());
        addItem(new FisherOfSouls(plugin).createItem());
        addItem(new GoldenFishingRod(plugin).createItem());
        addItem(new MechanicsRod(plugin).createItem());
        addItem(new ScarabFishingRod(plugin).createItem());
        addItem(new SittingDucksFishingPole(plugin).createItem());
        addItem(new ArchaeologistsHat(plugin).createItem());
        addItem(new BloodZombieHat(plugin).createItem());
        addItem(new FireImpHat(plugin).createItem());
        addItem(new FrozenZombieHat(plugin).createItem());
        addItem(new GnomeHat(plugin).createItem());
        addItem(new GoldenCrown(plugin).createItem());
        addItem(new IceGolemHat(plugin).createItem());
        addItem(new IcyMermanHat(plugin).createItem());
        addItem(new RaincoatZombieHat(plugin).createItem());
        addItem(new RuneWizardHat(plugin).createItem());
        addItem(new SandElementalHat(plugin).createItem());
        addItem(new SkeletonArcherHat(plugin).createItem());
        addItem(new TopHat(plugin).createItem());
        addItem(new UndeadMinerHat(plugin).createItem());
        addItem(new WeddingVeil(plugin).createItem());
        addItem(new WerewolfHat(plugin).createItem());
        addItem(new ZombieMermanHat(plugin).createItem());
    }

    public Collection<ItemStack> getRegistry(){
        return registry;
    }

    public static void initialize(JavaPlugin plugin) {
        instance = new ItemRegistry(plugin);
        instance.addOtherItems();
    }

    public static ItemRegistry getInstance() {
        return instance;
    }
}
