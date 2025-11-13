package tk.sherrao.bukkit.customtags.commands;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

import java.util.List;

import tk.sherrao.bukkit.customtags.CustomTags;
import tk.sherrao.bukkit.customtags.DataWatcher;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class TagCommand extends SherCommand {
    
    protected DataWatcher data;
    
    protected List<String> helpMenu;
    protected int charLimit;
    
    public TagCommand( SherPlugin pl ) {
        super( "customtag", pl );
    
        this.data = ((CustomTags) pl).getDataWatcher();
        
        this.helpMenu = config.getStringList( "help-menu" );
        this.charLimit = config.getInt( "character-limit" );
        
    }
    
    @Override
    public void onExecute( CommandBundle bundle ) {
        if( bundle.isPlayer() ) {
            if( bundle.hasArgs() ) {
                switch( bundle.argAt(0).toLowerCase() ) {
                    case "set":
                        set( bundle );
                        break;
                        
                    case "on":
                    case "enable":
                        on( bundle );
                        break;
                        
                    case "off":
                    case "disable":
                        off( bundle );
                        break;
                        
                    case "help":
                        help( bundle );
                        break;
                        
                    default:
                        bundle.message( config.getString( "messages.command.incorrect-command-usage" )
                                .replace( "[alias]", bundle.alias ));
                        break;
                    
                } 
                 
            } else 
                bundle.message( config.getString( "messages.command.incorrect-command-usage" ) 
                        .replace( "[alias]", bundle.alias ));
                
        } else
            bundle.message( config.getString( "messages.command.sender-is-console" ) );
        
    }
    
    @Override
    public List<String> onTab( CommandBundle bundle ) {
        if( !bundle.hasArgs() )
            return asList( "set", "on", "off", "enable", "disable" );
        
        else    
            return CommandBundle.EMPTY_LIST;
        
    }

    private void set( CommandBundle bundle ) {
        if( bundle.hasPermission( "customtag.set" ) ) {
            if( bundle.argsMoreThan(1) ) {
                Player player = (Player) bundle.sender;
                String tag = procColorPerms( player, bundle.argAt(1) );
                if( tag.length() > charLimit ) {
                    bundle.message( config.getString( "messages.command.tag-longer-than-limit" ) ); 
                    return;
                    
                }
                
                data.setTagFor( player, tag );
                data.setTagEnabledFor( player, "true" );
                bundle.message( config.getString( "messages.command.tag-set" ) );
                
            } else  
                bundle.message( config.getString( "messages.command.no-tag-selected" ) );
            
        } else 
            bundle.message( config.getString( "messages.command.no-perms" ) );
        
    }
    
    //Add prefix from data to chat prefix
    private void on( CommandBundle bundle ) {
        if( bundle.hasPermission( "customtag.on" ) ) {
            Player player = (Player) bundle.sender;
            if( config.getString( player.getUniqueId().toString() + ".enabled" ).equals( "false" ) ) {
                bundle.message( config.getString( "messages.command.tag-on" ) );
                data.setTagEnabledFor( player, "true" );
                
            } else
                bundle.message( config.getString( "messages.command.tag-already-on" ) );
            
        } else 
            bundle.message( config.getString( "messages.command.no-perms" ) );
    
    }
    
    //Replace chat prefix that contains data prefix with: ""
    private void off( CommandBundle bundle ) {
        if( bundle.hasPermission( "customtag.off" ) ) {
            Player player = (Player) bundle.sender;
            if( config.getString( player.getUniqueId().toString() + ".enabled" ).equals( "true" ) ) {
                bundle.message( config.getString( "messages.command.tag-off" ) );                
                data.setTagEnabledFor( player, "false" );
                
            } else
                bundle.message( config.getString( "messages.command.tag-already-off" ) );
            
        } else 
            bundle.message( config.getString( "messages.command.no-perms" ) );
        
    }
        
    //Completed***********
    private void help( CommandBundle bundle ) {
        if( bundle.hasPermission( "customtag.help" ) ) {
            for( String str : helpMenu ) 
                bundle.message( str.replace( "[alias]", bundle.alias ) );
            
            bundle.sound( config.getSound( "sounds.command.success.help" ) );
            
        } else 
            bundle.message( config.getString( "messages.command.no-perms" ) );
  
    }

    //Completed***********
    private String procColorPerms( Player player, String pref ) {
        for( ChatColor color : ChatColor.values() ) {
            String c = color.toString();
            if( pref.contains(c) )
                if( !player.hasPermission( "customtags.set." + c ) ) 
                    pref = pref.replace( c, "" );
        
        }
        
        return pref;

    }
    
}