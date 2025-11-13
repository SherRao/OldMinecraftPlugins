package tk.sherrao.bukkit.customranks.kits.wizard.sorcerer;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.kits.Kit;
import tk.sherrao.bukkit.utils.ItemBuilder;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class FinalKit extends Kit {
    
    
    public FinalKit( SherPlugin pl ) {
        super( pl, -1 );
        
        add( new ItemBuilder( Material.MOB_SPAWNER )
                .setName( pl.getCustomConfig().getString( "display.spawner.iron-golem" ) )
                .setDurability( (short) 99 )
                .toItemStack() );  
        
        add( new ItemStack( Material.BEDROCK, 2) );
        
        add( new ItemBuilder( Material.MOB_SPAWNER, 2 )
                .setName( pl.getCustomConfig().getString( "display.spawner.blaze" ) )
                .setDurability( (short) 61 )
                .toItemStack() );    
        
    }
    
}
