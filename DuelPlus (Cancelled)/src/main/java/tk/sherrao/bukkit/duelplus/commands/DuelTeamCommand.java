package tk.sherrao.bukkit.duelplus.commands;

import java.util.List;

import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class DuelTeamCommand extends SherSubCommand {
    
    public DuelTeamCommand( SherPlugin pl ) {
        super( "team", pl );
        
    }
    
    
    @Override
    public void onExecute( CommandBundle bundle ) {}
    
    @Override
    public List<String> onTab( CommandBundle bundle ) { return CommandBundle.EMPTY_LIST; }
    
}