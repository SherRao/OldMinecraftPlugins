package tk.sherrao.bukkit.customranks.kits.wizard.necro;

import org.bukkit.Material;

import tk.sherrao.bukkit.customranks.kits.Kit;
import tk.sherrao.bukkit.utils.ItemBuilder;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class BlazeKit extends Kit {
    
    
    public BlazeKit( SherPlugin pl ) {
        super( pl, -1 );
        
        add( new ItemBuilder( Material.MOB_SPAWNER, 2 )
                .setName( pl.getCustomConfig().getString( "display.spawner.blaze" ) )
                .setDurability( (short) 61 )
                .toItemStack() );
    }
    
}
