package tk.sherrao.bukkit.customranks.kits.tank.soldier;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;

public class GappleKit extends Kit {
    
    
    public GappleKit() {
        super( 0 * 2 );
        
        add( new ItemStack( Material.GOLDEN_APPLE, 2, (short) 1 ) );
        
    }
    
}
