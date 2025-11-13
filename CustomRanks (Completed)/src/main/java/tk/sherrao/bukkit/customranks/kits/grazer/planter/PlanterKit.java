package tk.sherrao.bukkit.customranks.kits.grazer.planter;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;
import tk.sherrao.bukkit.utils.ItemBuilder;

public class PlanterKit extends Kit {
    
    
    public PlanterKit() {
        super( 0 * 2 );
        
        add( new ItemBuilder( Material.DIAMOND_HELMET )
                .addEnchant( Enchantment.PROTECTION_ENVIRONMENTAL, 2 )
                .addEnchant( Enchantment.DURABILITY, 3 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_CHESTPLATE )
                .addEnchant( Enchantment.PROTECTION_ENVIRONMENTAL, 2 )
                .addEnchant( Enchantment.DURABILITY, 3 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_LEGGINGS )
                .addEnchant( Enchantment.PROTECTION_ENVIRONMENTAL, 2 )
                .addEnchant( Enchantment.DURABILITY, 3 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_BOOTS )
                .addEnchant( Enchantment.PROTECTION_ENVIRONMENTAL, 2 )
                .addEnchant( Enchantment.DURABILITY, 3 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_SWORD )
                .addEnchant( Enchantment.DAMAGE_ALL, 2 )
                .addEnchant( Enchantment.FIRE_ASPECT, 2 )
                .toItemStack() );
        
        for( int i = 0; i < 3; i++ )
            add( new ItemStack( Material.EXP_BOTTLE, 64 ) );
        
    }
    
}
