package tk.sherrao.bukkit.simplerepair.commands;

import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class FixCommand extends SherCommand {
    
    protected FixAllSubCommand fix_all;
    protected FixHandSubCommand fix_hand; 
    protected FixHelpSubCommand fix_help;
    
    public FixCommand( SherPlugin pl ) {
        super( "fix", pl );
        
        this.fix_all = new FixAllSubCommand( pl );
        this.fix_hand = new FixHandSubCommand( pl );
        this.fix_help = new FixHelpSubCommand( pl );

    }
    
    @SuppressWarnings( { "deprecation" } )
    @Override
    public void onExecute( CommandBundle bundle ) {
        if( bundle.isSenderPlayer() ) {
            if( bundle.hasArgs() ) {
                if( bundle.argAt(0).equalsIgnoreCase( "hand" )) 
                    fix_hand.onExecute( bundle );
                    
                else if( bundle.argAt(0).equalsIgnoreCase( "all" )) 
                    fix_all.onExecute( bundle );
                    
                else if( bundle.argAt(0).equalsIgnoreCase( "help" )) 
                    fix_help.onExecute( bundle );
                    
                else 
                    bundle.sendMessage( config.getString( "messages.command.incorrect-args" )
                            .replace( "[arg]", bundle.argAt(0) )
                            .replace( "[alias]", bundle.alias() ));
           
            } else {
                switch( config.getString( "repair.base-fix-command-triggers" ).toLowerCase() ) {
                    case "hand":
                        fix_hand.onExecute( bundle );

                    default:
                        fix_help.onExecute( bundle );
                        
                }
            }
 
        } else
            bundle.sendMessage( config.getString( "messages.command.sender-is-console" ) );
        
    }
    
}