package tk.sherrao.spigot.tcs;

import org.bukkit.Sound;
import org.bukkit.entity.Player;

import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;

public class CensorToggleCommand extends SherCommand {

    private PlayerCensorTracker players;
    
    private String consoleMsg;
    private String toggleMsg;
    private String permMsg;
    private Sound toggleSound;
    private Sound permSound;
    
    public CensorToggleCommand( ToggleableChatCensor pl ) {
        super( "censortoggle", pl );
        
        this.players = pl.getPlayerCensorTracker();
            
        this.consoleMsg = config.getString( "messages.executor-is-console" );
        this.toggleMsg = config.getString( "messages.toggle" );
        this.permMsg = config.getString( "messages.no-perms" );
        this.toggleSound = config.getSound( "sounds.toggle" );
        this.permSound = config.getSound( "sounds.no-perms" );
        
    }

    @Override
    protected void onExecute( CommandBundle bundle ) {
        if( bundle.isPlayer() ) {
            Player player = (Player) bundle.sender;
            if( bundle.hasOpPermission( "tcs.toggle" ) ) {
                players.toggle( (Player) bundle.sender );
                bundle.messageSound( toggleMsg.replace( "[status]", players.getStatus( player ) ), toggleSound );
                
            } else
                bundle.messageSound( permMsg, permSound );
            
        } else 
            bundle.message( consoleMsg );        
        
    }

    
}
