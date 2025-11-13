package tk.sherrao.bukkit.customranks.kits.tank.champion;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;

public class PotionsKit extends Kit {
    
    public PotionsKit() {
        super( 0 );
        
        add( new ItemStack( Material.POTION, 1, (short) 8233 ) );
    
        add( new ItemStack( Material.POTION, 1, (short) 8226 ) );

    }
    
}
