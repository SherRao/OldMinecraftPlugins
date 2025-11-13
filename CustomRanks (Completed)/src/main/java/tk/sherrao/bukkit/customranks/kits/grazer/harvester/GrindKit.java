package tk.sherrao.bukkit.customranks.kits.grazer.harvester;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;

import tk.sherrao.bukkit.customranks.kits.Kit;
import tk.sherrao.bukkit.utils.ItemBuilder;

public class GrindKit extends Kit {
    
    
    public GrindKit() {
        super( 0 );
        
        add( new ItemBuilder( Material.DIAMOND_SWORD )
                .addEnchant( Enchantment.DAMAGE_ALL, 5 )
                .addEnchant( Enchantment.DURABILITY, 3 )
                .addEnchant( Enchantment.DAMAGE_ARTHROPODS, 3 )
                .addEnchant( Enchantment.DAMAGE_UNDEAD, 3 )
                .addEnchant( Enchantment.FIRE_ASPECT, 2 )
                .addEnchant( Enchantment.LOOT_BONUS_MOBS, 3 )
                .toItemStack() );
        
        
    }
    
}
