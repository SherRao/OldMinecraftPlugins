package tk.sherrao.bukkit.customranks.kits.wizard.warlock;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;

public class Warlock2Kit extends Kit {
    
    public Warlock2Kit() {
        super( 0 + (0 / 2) );
 
        add( new ItemStack( Material.POTION, 3, (short) 8233 ) );        
             
        add( new ItemStack( Material.POTION, 3, (short) 8226 ) );        
                
        add( new ItemStack( Material.POTION, 5, (short) 8229 ) );        

    }
    
}