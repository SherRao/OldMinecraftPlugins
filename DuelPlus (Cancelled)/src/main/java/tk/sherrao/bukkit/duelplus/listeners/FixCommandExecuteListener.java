package tk.sherrao.bukkit.duelplus.listeners;

import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

import tk.sherrao.bukkit.duelplus.DuelPlus;
import tk.sherrao.bukkit.duelplus.duels.ActiveDuel;
import tk.sherrao.bukkit.duelplus.managers.ActiveDuelManager;
import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class FixCommandExecuteListener extends SherEventListener {
    
    protected ActiveDuelManager duels;
    protected String notAllowedMsg;
    protected Sound notAllowedSound;
    
    public FixCommandExecuteListener( SherPlugin pl ) {
        super(pl);
        
        this.duels = ((DuelPlus) pl).getADM();
        this.notAllowedMsg = ((DuelPlus) pl).getLangFile().getString( "duels.action-not-allowed" );
        this.notAllowedSound = ((DuelPlus) pl).getSoundFile().getSound( "actions.not-allowed" );
        
    }
    
    @EventHandler( priority = EventPriority.HIGH )
    public void onFixCommandExecute( PlayerCommandPreprocessEvent event ) {
        Bukkit.broadcastMessage( "FixCommandExecuteListener#onFixCommandExecute" );
    	if( event.getMessage().charAt(0) != '/' ) 
            return;
        
        if( !event.getMessage().startsWith( "/fix" ) )
            return;
        
        Player player = event.getPlayer();
        ActiveDuel duel = duels.searchDueler( player ) != null ? duels.searchDueler( player ) : duels.searchDuelee( player );
        if( duel != null ) {
        	Bukkit.broadcastMessage( "Duel found!" );
            if( !duel.options().commandFixAllowed() )
                notAllowed( event, player );
                    
            else
                return;
                    
        } else
            return;
                
        
    }
    
    private void notAllowed( Cancellable event, Player player ) {
        event.setCancelled( true );
        player.sendMessage( notAllowedMsg );
        player.playSound( player.getLocation(), notAllowedSound, 1F, 1F );
        Bukkit.broadcastMessage( "FixCommandExecuteListener#notAllowed" );

    }
    
}