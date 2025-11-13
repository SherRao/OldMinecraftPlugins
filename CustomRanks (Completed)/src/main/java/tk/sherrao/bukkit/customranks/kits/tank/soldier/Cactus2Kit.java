package tk.sherrao.bukkit.customranks.kits.tank.soldier;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;

public class Cactus2Kit extends Kit {
    
    
    public Cactus2Kit() {
        super( 0 );
        
        for( int i = 0; i < 6; i++ )
            add( new ItemStack( Material.CACTUS, 64 ) );
        
    }
    
}
