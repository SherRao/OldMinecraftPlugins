package tk.sherrao.bukkit.customranks.kits.wizard.shaman;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;


public class Shaman2Kit extends Kit {
    
    
    public Shaman2Kit( ) {
        super( 0 * 2 );
    
        for( int i = 0; i < 8; i++ )
            add( new ItemStack( Material.BLAZE_ROD, 64 ) );
    
    }
    
}
