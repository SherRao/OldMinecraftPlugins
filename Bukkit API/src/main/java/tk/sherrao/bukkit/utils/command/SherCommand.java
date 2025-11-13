package tk.sherrao.bukkit.utils.command;

import org.bukkit.Utility;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import tk.sherrao.bukkit.utils.plugin.SherPlugin;
import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;

public abstract class SherCommand extends SherPluginFeature implements TabExecutor {

    /** @see CommandBundle#EMPTY_LIST */
    @Deprecated
    @SuppressWarnings( "unchecked" )
    protected final List<String> EMPTY_LIST = Collections.EMPTY_LIST;
    
    protected final String command;
    protected Map<String, SherSubCommand> subcommands;
    protected boolean checkSubCommands;
    
    
    public SherCommand( final String command, SherPlugin pl ) {
        super(pl);
        
        if( command == null )
            throw new IllegalArgumentException( super.getClass().getSimpleName() + " cannot be initalized with a null command!" );
        
        this.command = command;
        this.subcommands = new HashMap<String, SherSubCommand>();
        
    }
    
    @Override
    public final boolean onCommand( CommandSender sender, Command command, String alias, String[] args ) {
        CommandBundle cb = new CommandBundle( sender, command, alias, args );
        if( this.command.equalsIgnoreCase( command.getName() ) ) {
            if( args.length == 0 || !checkSubCommands ) {
                onExecute(cb);
            
            } else {
                for( Entry<String, SherSubCommand> cmd : subcommands.entrySet() ) {
                    if( args[0].equalsIgnoreCase( cmd.getValue().getCommand() ) ) {
                        cmd.getValue().onExecute(cb);
                        return true;
                    
                    }
                }

                onExecute(cb);
            
            }
        }
        
        return true;
        
    }
    
    @Override
    public final List<String> onTabComplete( CommandSender sender, Command command, String alias, String[] args ) {
        CommandBundle cb = new CommandBundle( sender, command, alias, args );
        if( this.command.equalsIgnoreCase( command.getName() ) ) {
            if( args.length == 0 || !checkSubCommands ) {
            	return onTab(cb);
            
            } else {
                for( Entry<String, SherSubCommand> cmd : subcommands.entrySet() ) {
                    if( args[0].equalsIgnoreCase( cmd.getKey() ) ) {
                        return cmd.getValue().onTab(cb);
                    
                    }
                }

                return onTab(cb);
            
            }
        }
        
        return CommandBundle.EMPTY_LIST;
            
    }
    
    @Utility
    protected final void registerSubCommand( SherSubCommand subcommand ) {
        registerSubCommand( subcommand.getClass().getSimpleName(), subcommand );
        
    }
    
    @Utility
    protected final void registerSubCommand( String name, SherSubCommand subcommand ) {
        subcommands.put( name, subcommand );
        
    }

    
    @Utility
    @SuppressWarnings( "unchecked" )
    protected final <T> List<T> asList( T... a ) {
        return Arrays.asList(a);
        
    }
    
    protected abstract void onExecute( CommandBundle bundle );
    
    protected List<String> onTab( CommandBundle bundle ) { return CommandBundle.EMPTY_LIST; }
    
    public final String getCommand() { return command; }

}