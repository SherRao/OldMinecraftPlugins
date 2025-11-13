package tk.sherrao.bukkit.customranks.kits.grazer.cultivator;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;

public class Cultivator2Kit extends Kit {
    
    
    public Cultivator2Kit() {
        super( 0 * 2 );
        
        add( new ItemStack( Material.MONSTER_EGG, 2, (short) 50 ) );
        
        for( int i = 0; i < 6; i++ )
            add( new ItemStack( Material.EXP_BOTTLE ) );
        
    }
    
}
