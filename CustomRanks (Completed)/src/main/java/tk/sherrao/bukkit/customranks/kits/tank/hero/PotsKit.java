package tk.sherrao.bukkit.customranks.kits.tank.hero;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;

public class PotsKit extends Kit {
    
    //4strength1 4speed2 1regen2
    public PotsKit() {
        super( 0 );
        
        add( new ItemStack( Material.POTION, 4, (short) 8233 ) );
        
        add( new ItemStack( Material.POTION, 4, (short) 8226 ) );

        add( new ItemStack( Material.POTION, 1, (short) 8225 ) );

        
    }
    
}
