package tk.sherrao.bukkit.customranks.kits;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

import tk.sherrao.bukkit.customranks.ranks.RankType;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class Kit {
    
    protected SherPlugin pl;
    protected List<ItemStack> items;
    protected long cooldown;
    
    protected Kit( long cooldown ) {
        this( null, cooldown );
        
    }
    
    protected Kit( SherPlugin pl, long cooldown ) {
        this.pl = pl;
        this.items = new ArrayList<ItemStack>();
        this.cooldown = cooldown;
        
    }
    
    public void giveItemsTo( Player player ) {
        for( ItemStack item : items)
            player.getInventory().addItem( item );
        
    }
    
    protected final void add( ItemStack item ) {
        items.add( item );
        
    }
    
    public final long getCooldown() {
        return cooldown;
        
    }
    
    public final String getName() {
        return super.getClass().getSimpleName().replace( "Kit", "" ).toLowerCase();
        
    }
    
    public final List<ItemStack> getItems() {
        return items;
        
    }
    
    public final RankType getRequiredRank() {
        return RankType.matchRank( super.getClass().getPackage().getName()
                .replace( "tk.sherrao.bukkit.customranks.kits.", "" )
                .replace( "grazer.", "" )
                .replace( "tank.", "" )
                .replace( "wizard.", "" )
                .toUpperCase() );
        
    }
    
    
}