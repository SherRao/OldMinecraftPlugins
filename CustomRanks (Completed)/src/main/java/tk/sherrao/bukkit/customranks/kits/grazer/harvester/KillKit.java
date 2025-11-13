package tk.sherrao.bukkit.customranks.kits.grazer.harvester;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;

import tk.sherrao.bukkit.customranks.kits.Kit;
import tk.sherrao.bukkit.utils.ItemBuilder;

public class KillKit extends Kit {
    
    
    public KillKit() {
        super( 0 + (0 / 2) );
        
        add( new ItemBuilder( Material.DIAMOND_SWORD )
                .addEnchant( Enchantment.DAMAGE_ALL, 5 )
                .addEnchant( Enchantment.FIRE_ASPECT, 2 )
                .addEnchant( Enchantment.DURABILITY, 3 )
                .toItemStack());        
        
    }
    
}