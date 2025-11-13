package tk.sherrao.bukkit.customranks.kits.grazer.agriculturalist;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;
import tk.sherrao.bukkit.utils.ItemBuilder;

public class AgriculturalistKit extends Kit {
    
    public AgriculturalistKit() {
        super( 0 * 2 );
        
        add( new ItemBuilder( Material.DIAMOND_HELMET )
                .addEnchant( Enchantment.PROTECTION_ENVIRONMENTAL, 4 )
                .addEnchant( Enchantment.DURABILITY, 3 )
                .toItemStack() ); 
        
        add( new ItemBuilder( Material.BOW )
                .addEnchant( Enchantment.ARROW_DAMAGE, 5 )
                .addEnchant( Enchantment.ARROW_FIRE, 1 )
                .addEnchant( Enchantment.ARROW_KNOCKBACK, 2 )
                .addEnchant( Enchantment.DURABILITY, 3 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_CHESTPLATE )
                .addEnchant( Enchantment.PROTECTION_ENVIRONMENTAL, 4 )
                .addEnchant( Enchantment.DURABILITY, 3 )
                .toItemStack() ); 
        
        add( new ItemBuilder( Material.DIAMOND_LEGGINGS )
                .addEnchant( Enchantment.PROTECTION_ENVIRONMENTAL, 4 )
                .addEnchant( Enchantment.DURABILITY, 3 )
                .toItemStack() ); 
        
        add( new ItemBuilder( Material.DIAMOND_BOOTS )
                .addEnchant( Enchantment.PROTECTION_ENVIRONMENTAL, 4 )
                .addEnchant( Enchantment.DURABILITY, 3 )
                .toItemStack() ); 
    
        add( new ItemBuilder( Material.DIAMOND_SWORD )
                .addEnchant( Enchantment.DAMAGE_ALL, 5 )
                .addEnchant( Enchantment.FIRE_ASPECT, 1 )
                .toItemStack() );
        
        add( new ItemStack( Material.GOLDEN_APPLE, 15 ) );
        
        add( new ItemStack( Material.GOLDEN_APPLE, 6, (short) 1 ) );
        
        
    }
    
}
