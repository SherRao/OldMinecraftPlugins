package tk.sherrao.spigot.tcs;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import tk.sherrao.bukkit.utils.plugin.SherEventListener;

public class PlayerCensorTracker extends SherEventListener {

    private List<Player> disabledPlayers;
    private List<String> linkWhitelist;
    private List<String> swearBlacklist;
    private Pattern url;

    private String linkMsg;
    private Sound linkSound;
    
    public PlayerCensorTracker( ToggleableChatCensor pl ) {
        super( pl );
        
        this.disabledPlayers = new ArrayList<>();
        this.linkWhitelist = new ArrayList<>();
        this.swearBlacklist = new ArrayList<>();
        this.url = Pattern.compile( "^((https?|ftp)://|(www|ftp)\\.)?[a-z0-9-]+(\\.[a-z0-9-]+)+([/?].*)?$", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE );

        for( String str : config.getStringList( "link-whitelist" ) )
            linkWhitelist.add( str.toLowerCase() );
        
        for( String str : config.getStringList( "swear-blacklist" ) )
            swearBlacklist.add( str.toLowerCase() );
        
        this.linkMsg = config.getString( "messages.link-blocked" );
        this.linkSound = config.getSound( "sounds.link-blocked" );

    }
    
    @EventHandler( priority = EventPriority.HIGH )
    public void onAsyncChat( AsyncPlayerChatEvent event ) {
        Player player = event.getPlayer();
        String message = event.getMessage().toLowerCase();
        if( containsLinks( message ) ) {
            Bukkit.broadcastMessage( linkMsg.replace( "[player]", player.getName() ) );
            pl.playSound( player, linkSound );
            event.setCancelled( true );
            
        } else {
            for( String str : swearBlacklist ) {
                if( message.contains( str ) ) {
                    for( Player p : disabledPlayers )
                        p.sendMessage( message );
                    
                    event.setCancelled( true );
                    break;
                    
                } else continue;
                
            }
        }
    
    }
    
    private boolean containsLinks( String input ) {
        if( url.matcher( input ).find() ) {
            for( String link : linkWhitelist ) {
                if( input.contains( link ) )
                    return false;
                    
                else continue;
                
            }
            
            return true;
            
        } else 
            return false;
        
    }

    public void toggle( Player player ) {
        if( disabledPlayers.contains( player ) )
            disabledPlayers.remove( player );
        
        else disabledPlayers.add( player );
        
    }
    
    public String getStatus( Player player ) {
        return disabledPlayers.contains( player ) ? ChatColor.RED + "DISABLED" : ChatColor.GREEN + "ENABLED";
        
    }

}