package tk.sherrao.bukkit.customranks.kits.grazer.agriculturalist;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;

public class Crop2Kit extends Kit {
    
    
    public Crop2Kit( ) {
        super( -1 );
        
        for( int i = 0; i < 20; i++ )
            add( new ItemStack( Material.CACTUS, 64 ) );
    
    }
    
}
