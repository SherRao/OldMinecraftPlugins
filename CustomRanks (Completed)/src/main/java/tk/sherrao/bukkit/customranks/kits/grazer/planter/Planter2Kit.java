package tk.sherrao.bukkit.customranks.kits.grazer.planter;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;

public class Planter2Kit extends Kit {
    
    
    public Planter2Kit() {
        super( 0 + (0 / 2) );
        
        for( int i = 0; i < 10; i++ ) 
            add( new ItemStack( Material.CACTUS, 64) );
        
        for( int i = 0; i < 10; i++ ) 
            add( new ItemStack( Material.SUGAR_CANE, 64) );
        
    }
    
}
