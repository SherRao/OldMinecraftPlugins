package tk.sherrao.bukkit.utils;

import org.bukkit.enchantments.Enchantment;
import org.bukkit.enchantments.EnchantmentTarget;
import org.bukkit.enchantments.EnchantmentWrapper;
import org.bukkit.inventory.ItemStack;

import java.lang.reflect.Field;

public class ItemGlowEnchantment extends EnchantmentWrapper {

    private static Enchantment glow;
    
    public ItemGlowEnchantment( int id ) {
        super(id);
        
    }
    
    @Override
    public boolean canEnchantItem( ItemStack item ) { return true; }
 
    @Override
    public boolean conflictsWith( Enchantment other ) { return false; }
 
    @Override
    public EnchantmentTarget getItemTarget() { return EnchantmentTarget.ALL; }
 
    @Override
    public int getMaxLevel() { return 1; }
 
    @Override
    public String getName() { return "Glow"; }
 
    @Override
    public int getStartLevel() { return 1; }
 
    public static Enchantment getGlow() {
        if ( glow != null )
            return glow;
 
        if( Enchantment.getByName( "Glow" ) != null )
            return Enchantment.getByName( "Glow" );
 
        try {
            Field f = Enchantment.class.getDeclaredField( "acceptingNew" );
            f.setAccessible( true );
            f.set( null, true );
        
        } catch( NoSuchFieldException | IllegalAccessException e ) { e.printStackTrace(); }
        
        glow = new ItemGlowEnchantment(255);
        Enchantment.registerEnchantment( glow );
        return glow;
        
    }
 
    public static ItemStack addGlow( ItemStack item ) {
        Enchantment glow = getGlow();
        if( !item.containsEnchantment( glow ) )
            item.addUnsafeEnchantment( glow, 1 );
       
        return item;
    
    }
 
    public static ItemStack removeGlow( ItemStack item ) {
        Enchantment glow = getGlow();
        if( item.containsEnchantment( glow ) )
            item.removeEnchantment( glow );
        
        return item;
    
    }

}