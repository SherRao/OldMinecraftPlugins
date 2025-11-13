package tk.sherrao.bukkit.customranks.kits.tank.hero;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;

public class Cactus3Kit extends Kit {
    
    
    public Cactus3Kit() {
        super( 0 );
        
        for( int i = 0; i < 8; i++ )
            add( new ItemStack( Material.CACTUS, 64 ) );
        
    }
    
}
