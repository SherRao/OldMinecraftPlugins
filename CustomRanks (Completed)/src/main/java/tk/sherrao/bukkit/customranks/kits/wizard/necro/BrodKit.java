package tk.sherrao.bukkit.customranks.kits.wizard.necro;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;

public class BrodKit extends Kit {
    
    public BrodKit() {
        super( 0 * 2 );
    
        for( int i = 0; i < 15; i++ )
            add( new ItemStack( Material.BLAZE_ROD, 64 ) );
        
    }
    
}
