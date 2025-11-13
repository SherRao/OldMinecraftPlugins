package tk.sherrao.bukkit.customranks.kits.wizard.shaman;

import org.bukkit.Material;

import tk.sherrao.bukkit.customranks.kits.Kit;
import tk.sherrao.bukkit.utils.ItemBuilder;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;


public class Shaman3Kit extends Kit {
    
    public Shaman3Kit( SherPlugin pl ) {
        super( pl, -1L );
    
        add( new ItemBuilder( Material.MOB_SPAWNER )
                .setName( pl.getCustomConfig().getString( "display.spawner.blaze" ) )
                .setDurability( (short) 61 )
                .toItemStack() );
    
    }
    
}
