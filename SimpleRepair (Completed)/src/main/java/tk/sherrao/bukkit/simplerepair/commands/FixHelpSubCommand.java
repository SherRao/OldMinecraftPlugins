package tk.sherrao.bukkit.simplerepair.commands;

import java.util.List;

import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class FixHelpSubCommand extends SherSubCommand {
    
    protected List<String> menu;
    
    public FixHelpSubCommand( SherPlugin pl ) {
        super( "help", pl );
    
        this.menu = config.getStringList( "repair.help-menu" );
        
    }
    
    @SuppressWarnings( "deprecation" )
    @Override
    public void onExecute( CommandBundle bundle ) {
        if( bundle.hasPermission( "simplerepair.fix.help" ) || bundle.player().isOp() ) {
            for( String str : menu )
                bundle.sendMessage( str.replace( "[alias]", bundle.alias() ) );
            
        } else
            bundle.sendMessage( config.getString( "messages.command.no-perms" ) );
        
    }
    
}