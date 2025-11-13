package tk.sherrao.bukkit.customranks.kits.tank.trooper;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;

public class Trooper2Kit extends Kit {
    
    
    public Trooper2Kit() {
        super( 0 + (0 / 2) );
       
        for( int i = 0; i < 5; i++ )
            add( new ItemStack( Material.EXP_BOTTLE, 64 ) );
        
        add( new ItemStack( Material.DIAMOND_BLOCK, 5 ) );
        
        add( new ItemStack( Material.GOLD_BLOCK, 5 ) );

    }
    
}
