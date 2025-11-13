package tk.sherrao.bukkit.customranks.kits.grazer.harvester;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;

public class BuildKit extends Kit {
    
    
    public BuildKit() {
        super( 0 );
        
        for( int i = 0; i < 5; i++ )
            add( new ItemStack( Material.SAND, 64 ) );
        
        for( int i = 0; i < 3; i++ )
            add( new ItemStack( Material.CACTUS, 64 ) );
        
    }
    
}
