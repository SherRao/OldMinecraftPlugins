package tk.sherrao.bukkit.customranks.kits.wizard.mage;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;
import tk.sherrao.bukkit.utils.ItemBuilder;

public class MageKit extends Kit {
    
    
    public MageKit() {
        super( 0 * 1L );
        
        add( new ItemBuilder( Material.DIAMOND_HELMET )
                .addEnchant( Enchantment.PROTECTION_ENVIRONMENTAL, 1 )
                .addEnchant( Enchantment.DURABILITY, 1 ) 
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_CHESTPLATE)
                .addEnchant( Enchantment.PROTECTION_ENVIRONMENTAL, 1 )
                .addEnchant( Enchantment.DURABILITY, 1 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_LEGGINGS )
                .addEnchant( Enchantment.PROTECTION_ENVIRONMENTAL, 1 )
                .addEnchant( Enchantment.DURABILITY, 1 ) 
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_BOOTS )
                .addEnchant( Enchantment.PROTECTION_ENVIRONMENTAL, 1 )
                .addEnchant( Enchantment.DURABILITY, 1 ) 
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_SWORD) 
                .addEnchant( Enchantment.DAMAGE_ALL, 2 )
                .addEnchant( Enchantment.FIRE_ASPECT, 1 )
                .toItemStack() );
        
        add( new ItemStack( Material.GOLDEN_APPLE, 5 ) );
        
    }
    
}
