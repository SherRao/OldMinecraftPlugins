package tk.sherrao.bukkit.customranks.kits.wizard.warlock;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;

public class Warlock3Kit extends Kit {
    
    public Warlock3Kit() {
        super( 0 * 2 );
    
        for( int i = 0; i < 12; i++ )
            add( new ItemStack( Material.BLAZE_ROD, 64 ) );
        
    }
    
}
