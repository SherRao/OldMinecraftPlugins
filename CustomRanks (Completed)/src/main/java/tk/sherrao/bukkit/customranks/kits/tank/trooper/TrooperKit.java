package tk.sherrao.bukkit.customranks.kits.tank.trooper;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;
import tk.sherrao.bukkit.utils.ItemBuilder;

public class TrooperKit extends Kit {
    
    
    public TrooperKit() {
        super( 0 * 2 );
        
        add( new ItemBuilder( Material.DIAMOND_HELMET )
                .addUnsafeEnchantment( Enchantment.PROTECTION_ENVIRONMENTAL, 4 )
                .addUnsafeEnchantment( Enchantment.DURABILITY, 1 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_CHESTPLATE )
                .addUnsafeEnchantment( Enchantment.PROTECTION_ENVIRONMENTAL, 4 )
                .addUnsafeEnchantment( Enchantment.DURABILITY, 1 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_LEGGINGS )
                .addUnsafeEnchantment( Enchantment.PROTECTION_ENVIRONMENTAL, 4 )
                .addUnsafeEnchantment( Enchantment.DURABILITY, 1 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_BOOTS )
                .addUnsafeEnchantment( Enchantment.PROTECTION_ENVIRONMENTAL, 4 )
                .addUnsafeEnchantment( Enchantment.DURABILITY, 1 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_SWORD )
                .addUnsafeEnchantment( Enchantment.DAMAGE_ALL, 4 )
                .addUnsafeEnchantment( Enchantment.FIRE_ASPECT, 2 )
                .toItemStack() );
        
        add( new ItemStack( Material.GOLDEN_APPLE, 15 ) );
        
        add( new ItemStack( Material.GOLDEN_APPLE, 4, (short) 1 ) ); 
        
    }
    
}
