package tk.sherrao.bukkit.customranks.kits.wizard.necro;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;

public class GoldKit extends Kit {
    
    
    public GoldKit() {
        super( 0 * 2 );
        
        add( new ItemStack( Material.GOLD_BLOCK, 5 ) );
        
    }
    
}
