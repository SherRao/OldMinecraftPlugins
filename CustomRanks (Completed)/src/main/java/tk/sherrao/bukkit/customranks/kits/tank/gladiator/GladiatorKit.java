package tk.sherrao.bukkit.customranks.kits.tank.gladiator;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;
import tk.sherrao.bukkit.utils.ItemBuilder;

public class GladiatorKit extends Kit {
    
    
    public GladiatorKit() {
        super(  0 * 2 );
        
        
        add( new ItemBuilder( Material.DIAMOND_HELMET )
                .addUnsafeEnchantment( Enchantment.PROTECTION_ENVIRONMENTAL, 4 )
                .addUnsafeEnchantment( Enchantment.DURABILITY, 2 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.BOW)
                .addEnchant( Enchantment.ARROW_DAMAGE, 5)
                .addEnchant( Enchantment.DURABILITY, 3 )
                .addEnchant( Enchantment.ARROW_FIRE, 1 )
                .addEnchant( Enchantment.ARROW_KNOCKBACK, 3 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_CHESTPLATE )
                .addUnsafeEnchantment( Enchantment.PROTECTION_ENVIRONMENTAL, 4 )
                .addUnsafeEnchantment( Enchantment.DURABILITY, 2 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_LEGGINGS )
                .addUnsafeEnchantment( Enchantment.PROTECTION_ENVIRONMENTAL, 4 )
                .addUnsafeEnchantment( Enchantment.DURABILITY, 2 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_BOOTS )
                .addUnsafeEnchantment( Enchantment.PROTECTION_ENVIRONMENTAL, 4 )
                .addUnsafeEnchantment( Enchantment.DURABILITY, 2 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_SWORD )
                .addUnsafeEnchantment( Enchantment.DAMAGE_ALL, 5 )
                .addUnsafeEnchantment( Enchantment.FIRE_ASPECT, 2 )
                .toItemStack() );
        
        add( new ItemStack( Material.GOLDEN_APPLE, 20 ) );
        
        add( new ItemStack( Material.GOLDEN_APPLE, 5, (short) 1 ) ); 
        
    }
    
}