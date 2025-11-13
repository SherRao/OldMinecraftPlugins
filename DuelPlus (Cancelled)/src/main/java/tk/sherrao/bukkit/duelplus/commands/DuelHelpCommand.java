package tk.sherrao.bukkit.duelplus.commands;

import java.util.List;

import tk.sherrao.bukkit.duelplus.DuelPlus;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;
import tk.sherrao.bukkit.utils.config.SherConfiguration;

public class DuelHelpCommand extends SherSubCommand {
    
	protected SherConfiguration lang;
    protected List<String> menu;
    
    public DuelHelpCommand( DuelPlus pl ) {
        super( "help", pl );
    
        this.lang = pl.getLangFile();
        this.menu = lang.getStringList( "help-menu" );
        
    }
    
    @Override
    public void onExecute( CommandBundle bundle ) { 
        for( String str : menu ) 
            bundle.message( str.replace( "[command]", bundle.alias ) );
        
    }
    
    @Override
    public List<String> onTab( CommandBundle bundle ) {
        return CommandBundle.EMPTY_LIST;
    
    }
    
}