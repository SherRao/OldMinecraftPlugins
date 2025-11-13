package tk.sherrao.bukkit.customranks.kits.tank.champion;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;

public class CactusKit extends Kit {
    
    public CactusKit() {
        super( 0 * 2 );
    
        for( int i = 0; i < 4; i++ )
            add( new ItemStack( Material.CACTUS, 64 ) );
        
    }
    
}
