package tk.sherrao.bukkit.customranks.kits.wizard.mage;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;


public class Mage2Kit extends Kit {
    
    public Mage2Kit( ) {
        super( 0 * 2 );
        
        for( int i = 0; i < 3; i++ )
            add( new ItemStack( Material.BLAZE_ROD, 64 ) );

    }
    
}
