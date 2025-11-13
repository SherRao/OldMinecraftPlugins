package tk.sherrao.bukkit.customranks.kits.grazer.harvester;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;

public class ExpKit extends Kit {
    
    
    public ExpKit() {
        super( 0 );
        
        for( int i = 0; i < 6; i++ )
            add( new ItemStack( Material.EXP_BOTTLE, 64 ) );
        
    }
    
}
