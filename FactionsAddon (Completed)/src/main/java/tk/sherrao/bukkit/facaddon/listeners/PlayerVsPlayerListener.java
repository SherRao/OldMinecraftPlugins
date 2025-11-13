package tk.sherrao.bukkit.facaddon.listeners;

import com.massivecraft.factions.entity.MPlayer;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

@Deprecated
public class PlayerVsPlayerListener extends SherEventListener {
    
    
    public PlayerVsPlayerListener( SherPlugin pl ) {
        super( pl );
        
    }
    
    @EventHandler( priority = EventPriority.HIGHEST )
    public void onPlayerHitPlayer( EntityDamageByEntityEvent event ) {
        if( !(event.getDamager() instanceof Player) || !(event.getEntity() instanceof Player) )
            return;
        
        MPlayer attacker = MPlayer.get( (Player) event.getDamager() );
        MPlayer victim = MPlayer.get( (Player) event.getEntity() ); 
        if( attacker.getFaction() == victim.getFaction() ) 
            event.setCancelled( true );
        
    }
    
}
