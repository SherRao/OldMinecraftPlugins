package tk.sherrao.bukkit.blockspeeds;

import org.bukkit.ChatColor;

import java.util.Arrays;
import java.util.List;

import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

@SuppressWarnings( "all" )
public class BlockSpeedCommand extends SherCommand {
    
    public BlockSpeedCommand( SherPlugin pl ) {
        super( "blockspeed", pl );
    
    }

    @SuppressWarnings( "deprecation" )
    @Override
    public void onExecute( CommandBundle bundle ) {
        if( bundle.command().getName().equalsIgnoreCase( "blockspeed" )) {
            if( bundle.hasArgs() ) {
                if( bundle.argAt( 0 ).equalsIgnoreCase( "reload" ) ) {
                    if( bundle.sender().hasPermission( "blockspeed.reload" ) ) {
                        pl.reload();
                        bundle.sender().sendMessage( config.getString( "messages.commands.reload" ) );
                        
                    } else
                        bundle.sender().sendMessage( config.getString( "messages.commands.no-perms" ) );
                
                } else if( bundle.argAt( 0 ).equalsIgnoreCase( "about" ) || bundle.argAt( 0 ).equalsIgnoreCase( "info" ) ) {
                    if(  bundle.sender().hasPermission( "blockspeed.info" ) ) {
                        bundle.sender().sendMessage( ChatColor.AQUA + "BlockSpeeds - Developed by SherRao" );
                        bundle.sender().sendMessage( ChatColor.GOLD + "Adds ability to set custom speeds for blocks" );
                        
                    } else
                        bundle.sender().sendMessage( config.getString( "messages.commands.no-perms" ) );
                    
                } else
                    bundle.sender().sendMessage( config.getString( "messages.commands.not-enough-args" ) );
                
            } else
                bundle.sender().sendMessage( config.getString( "messages.commands.no-args" ) );
            
        }
            
    }

    @Override
    public List< String > onTab( CommandBundle bundle ) {
        if( bundle.command().getName().equalsIgnoreCase( "blockspeed" )) {
            if( bundle.hasArgs() ) 
                return Arrays.asList( "reload", "about", "info" );
            
        }
        
        return super.EMPTY_LIST;
    
    }
       
}