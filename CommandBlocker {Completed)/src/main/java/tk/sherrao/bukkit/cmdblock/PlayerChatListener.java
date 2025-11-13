package tk.sherrao.bukkit.cmdblock;

import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class PlayerChatListener extends SherEventListener {

    protected List< String > blockedCommands, blockedOverrides;
    protected Map< String, String > messages;
    protected boolean blockCommands, blockOverrides;
    protected boolean playSound;
    protected Sound sound;
    
    public PlayerChatListener( SherPlugin pl ) {
        super( pl );
            
        this.blockedCommands = new ArrayList< String >();
        this.blockedOverrides = new ArrayList< String >();
        this.messages = new HashMap< String, String >();   
        this.blockCommands = config.getBoolean( "commands.enabled" );
        this.blockOverrides = config.getBoolean( "plugin-overrides.enabled" );
        this.playSound = config.getBoolean( "sounds.play-sound-on-cmd-block" );
        this.sound = Sound.valueOf( config.getString( "sounds.sound" ) );
        log.info( ChatColor.GOLD + "Command Blocking: " + blockCommands );
        log.info( ChatColor.GOLD + "Plugin-Overrides Blocking: " + blockOverrides );        
        config.getStringList( "commands.blocked" ).forEach( (cmd) -> {
            if( !cmd.startsWith( "/" ) ) cmd = "/".concat( cmd );
            
            blockedCommands.add( cmd );
            messages.put( cmd, config.getString( "commands.messages.".concat( cmd.replace( "/", "" ) ), config.getString( "messages.general-blocked-message" ) ));
            
        } );
        
        config.getStringList( "plugin-overrides.blocked" ).forEach( (ovr) -> {
            if( !ovr.startsWith( "/" ) ) ovr = "/".concat( ovr );
            if( !ovr.endsWith( ":" ) ) ovr = ovr.concat( ":" );
            
            blockedOverrides.add( ovr );
            
        } );
        
        StringJoiner sj = new StringJoiner( ", ", "[ ", " ]" );
        for( String cmd : blockedCommands ) 
            sj.add( cmd );
                
        log.info( ChatColor.GOLD + "loaded command blacklist with " + blockedCommands.size() + " entries: " );
        log.info( ChatColor.GRAY + "    ".concat( sj.toString() ));
        
    }
    
    @EventHandler( priority = EventPriority.HIGHEST )
    public void onPlayerCommandPreprocess( PlayerCommandPreprocessEvent event ) {
        Player player = event.getPlayer();
        String cmd = event.getMessage().split( "\\s+" )[0];
        String msg = messages.get( cmd );
        for( String ovr : blockedOverrides ) {
            if( cmd.startsWith( ovr ) ) msg = messages.get( cmd.replace( ovr, "/" ) ); 
        
        }
            
        if( this.validateCommandBlocked( cmd ) ) {
            if( !player.hasPermission( "cmdblock.bypass.all" ) ) {
                if( !player.hasPermission( "cmdblock.bypass.".concat( cmd.replace( "/", "" )) )) {
                    if( playSound ) player.playSound( player.getLocation(), sound, 1.0F, 1.0F );
                    player.sendMessage( msg );
                    
                    event.setCancelled( true );
                    
                }
            }
        }            
    }
    
    private boolean validateCommandBlocked( String cmd ) {
        if( blockCommands ) {
            if( blockedCommands.contains( cmd ) ) 
                return true;
        
        }
        
        if( blockOverrides) {
            for( String ovr : blockedOverrides ) {
                if( cmd.startsWith( ovr ) ) 
                    return true;
            
            }
        }
        
        return false;
        
    }
    
    public List< String > getBlockedCommands() {
        return blockedCommands;
        
    }
    
    public List< String > getBlockedOverrides() {
        return blockedOverrides;
        
    }
    
}