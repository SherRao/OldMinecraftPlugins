package tk.sherrao.bukkit.customranks.kits.tank.gladiator;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;

public class CactiKit extends Kit {
    
    
    public CactiKit() {
        super( 0 * 2 );
        
        for( int i = 0; i < 20; i++ )
            add( new ItemStack( Material.CACTUS, 64 ) );
    }
    
}
