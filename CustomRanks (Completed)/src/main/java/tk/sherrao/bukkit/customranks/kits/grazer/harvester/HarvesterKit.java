package tk.sherrao.bukkit.customranks.kits.grazer.harvester;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;
import tk.sherrao.bukkit.utils.ItemBuilder;

public class HarvesterKit extends Kit {
    
    
    public HarvesterKit() {
        super( 0 * 2 );
        
        add( new ItemBuilder( Material.DIAMOND_HELMET )
                .addEnchant( Enchantment.PROTECTION_ENVIRONMENTAL, 4 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_CHESTPLATE )
                .addEnchant( Enchantment.PROTECTION_ENVIRONMENTAL, 4 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_LEGGINGS )
                .addEnchant( Enchantment.PROTECTION_ENVIRONMENTAL, 4 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_BOOTS )
                .addEnchant( Enchantment.PROTECTION_ENVIRONMENTAL, 4 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_SWORD )
                .addEnchant( Enchantment.DAMAGE_ALL, 3 )
                .addEnchant( Enchantment.FIRE_ASPECT, 2 )
                .toItemStack() );
        
        add( new ItemStack( Material.GOLDEN_APPLE, 10 ) );
        
        add( new ItemStack( Material.GOLDEN_APPLE, 2, (short) 1 ) );

    }
    
}
