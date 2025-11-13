package tk.sherrao.bukkit.customranks.kits.tank.soldier;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;
import tk.sherrao.bukkit.utils.ItemBuilder;

public class SoldierKit extends Kit {
    
    
    public SoldierKit() {
        super( 0 + (0 / 2) );
    
        add( new ItemBuilder( Material.DIAMOND_HELMET )
                .addUnsafeEnchantment( Enchantment.PROTECTION_ENVIRONMENTAL, 2 )
                .addUnsafeEnchantment( Enchantment.DURABILITY, 3 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_CHESTPLATE )
                .addUnsafeEnchantment( Enchantment.PROTECTION_ENVIRONMENTAL, 2 )
                .addUnsafeEnchantment( Enchantment.DURABILITY, 3 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_LEGGINGS )
                .addUnsafeEnchantment( Enchantment.PROTECTION_ENVIRONMENTAL, 2 )
                .addUnsafeEnchantment( Enchantment.DURABILITY, 3 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_BOOTS )
                .addUnsafeEnchantment( Enchantment.PROTECTION_ENVIRONMENTAL, 2 )
                .addUnsafeEnchantment( Enchantment.DURABILITY, 3 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_SWORD )
                .addUnsafeEnchantment( Enchantment.DAMAGE_ALL, 2 )
                .addUnsafeEnchantment( Enchantment.FIRE_ASPECT, 2 )
                .toItemStack() );
        
        add( new ItemStack( Material.GOLDEN_APPLE, 5 ) );
        
        add( new ItemStack( Material.GOLDEN_APPLE, 1, (short) 1 ) );
       
    }
    
}