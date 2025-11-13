package tk.sherrao.bukkit.customranks.kits.grazer.harvester;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;

public class Harvester2Kit extends Kit {
    
    
    public Harvester2Kit() {
        super( 0 );
        
        for( int i = 0; i < 12; i++ )
            add( new ItemStack( Material.CACTUS, 64 ) );
        
        for( int i = 0; i < 12; i++ )
            add( new ItemStack( Material.SUGAR_CANE, 64 ) );
        
    }
    
}
