package tk.sherrao.bukkit.customranks.kits.grazer.farmer;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;

public class CropsKit extends Kit {
    
    
    public CropsKit() {
        super( 0 );
        
        for( int i = 0; i < 4; i++ ) 
            add( new ItemStack( Material.CACTUS, 64 ) );
        
        for( int i = 0; i < 4; i++ ) 
            add( new ItemStack( Material.SUGAR_CANE, 64 ) );
        
    }
    
}