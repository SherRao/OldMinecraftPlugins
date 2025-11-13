package tk.sherrao.bukkit.duelplus.listeners;

import org.bukkit.Bukkit;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.FoodLevelChangeEvent;

import tk.sherrao.bukkit.duelplus.DuelPlus;
import tk.sherrao.bukkit.duelplus.duels.ActiveDuel;
import tk.sherrao.bukkit.duelplus.managers.ActiveDuelManager;
import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class HungerLossListener extends SherEventListener {
    
    protected ActiveDuelManager duels;
    
    public HungerLossListener( SherPlugin pl ) {
        super(pl);
        
        this.duels = ((DuelPlus) pl).getADM();
    }
    
    @EventHandler( priority = EventPriority.HIGH ) 
    public void onPlayerHungerLoss( FoodLevelChangeEvent event ) {
        Bukkit.broadcastMessage( "HungerLossListener#onPlayerHungerLoss" );
    	if( event.getEntityType() != EntityType.PLAYER )
            return;
        
        Player player = (Player) event.getEntity();
        ActiveDuel duel = duels.searchDueler( player ) != null ? duels.searchDueler( player ) : duels.searchDuelee( player );
        if( duel != null ) {
        	Bukkit.broadcastMessage( "Duel found!" );
            if( !duel.options().hungerEnabled() )
                event.setCancelled( true );
                    
            else
                return;
                    
        } else
            return;
        
    }
    
}