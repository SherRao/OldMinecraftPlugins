package tk.sherrao.bukkit.customranks.kits.wizard.necro;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;
import tk.sherrao.bukkit.utils.ItemBuilder;

public class NecromancerKit extends Kit {
    
    
    public NecromancerKit() {
        super( 0 );
        
        add( new ItemBuilder( Material.DIAMOND_HELMET )
                .addEnchant( Enchantment.DAMAGE_ALL, 4 )
                .addEnchant( Enchantment.DURABILITY, 2 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_CHESTPLATE )
                .addEnchant( Enchantment.DAMAGE_ALL, 4 )
                .addEnchant( Enchantment.DURABILITY, 2 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_LEGGINGS )
                .addEnchant( Enchantment.DAMAGE_ALL, 4 )
                .addEnchant( Enchantment.DURABILITY, 2 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_BOOTS )
                .addEnchant( Enchantment.DAMAGE_ALL, 4 )
                .addEnchant( Enchantment.DURABILITY, 2 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.DIAMOND_SWORD )
                .addEnchant( Enchantment.DAMAGE_ALL, 5 )
                .addEnchant( Enchantment.FIRE_ASPECT, 2 )
                .toItemStack() );
        
        add( new ItemStack( Material.GOLDEN_APPLE, 20 ) );
        
        add( new ItemStack( Material.GOLDEN_APPLE, 6, (short) 1 ) );
        
    }
    
}
