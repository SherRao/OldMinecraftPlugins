package tk.sherrao.bukkit.customranks.kits.grazer.agriculturalist;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.customranks.CustomRanks;
import tk.sherrao.bukkit.customranks.kits.Kit;
import tk.sherrao.bukkit.utils.ItemBuilder;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class FinalKit extends Kit {
    
    
    public FinalKit( SherPlugin pl ) {
        super( pl, -1 );
        
        add( new ItemBuilder( Material.MOB_SPAWNER, 3 )
                .setName( pl.getCustomConfig().getString( "display.spawner.blaze" ) )
                .setDurability( (short) 61 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.MOB_SPAWNER, 1 )
                .setName( pl.getCustomConfig().getString( "display.spawner.iron-golem" ) )
                .setDurability( (short) 99 )
                .toItemStack() );
        
        add( new ItemBuilder( Material.MOB_SPAWNER, 3 )
                .setName( pl.getCustomConfig().getString( "display.spawner.skeleton" ) )
                .setDurability( (short) 51 )
                .toItemStack() );
        
        add( new ItemStack( Material.BEACON ) );
        
        add( new ItemStack( Material.DIAMOND_BLOCK, 10 ) );
        
        add( new ItemStack( Material.GOLD_BLOCK, 10 ) );
        
    }
    
    @Override
    public void giveItemsTo( Player player ) {
        super.giveItemsTo( player );
        ((CustomRanks) pl).getMoneyNodeItem().giveTo( player );
        
    }        
    
}