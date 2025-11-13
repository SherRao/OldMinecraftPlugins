package tk.sherrao.bukkit.customranks.kits.tank.trooper;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;

public class Cactus4Kit extends Kit {
    
    
    public Cactus4Kit() {
        super( 0 );
        
        for( int i = 0; i < 10; i++ )
            add( new ItemStack( Material.CACTUS, 64 ) );
  
    }
    
}
