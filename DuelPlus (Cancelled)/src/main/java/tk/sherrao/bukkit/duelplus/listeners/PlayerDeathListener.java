package tk.sherrao.bukkit.duelplus.listeners;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.PlayerDeathEvent;

import tk.sherrao.bukkit.duelplus.DuelPlus;
import tk.sherrao.bukkit.duelplus.managers.ActiveDuelManager;
import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class PlayerDeathListener extends SherEventListener {
    
    protected ActiveDuelManager duels;
    
    public PlayerDeathListener( SherPlugin pl ) {
        super(pl);
        
        this.duels = ((DuelPlus) pl).getADM();
        
    }
 
    @EventHandler( priority = EventPriority.HIGHEST )
    public void onPlayerDeath( PlayerDeathEvent event ) {
    	if( !( event.getEntity().getKiller() instanceof Player && event.getEntity() instanceof Player ) ) 
    		return;

    	Player killer = event.getEntity().getKiller();
    	Player target = event.getEntity();
    	duels.endDuel( killer, target );
    	
    }
    
}