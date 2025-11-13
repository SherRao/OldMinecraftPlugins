package tk.sherrao.bukkit.utils.command;

import java.util.List;

import tk.sherrao.bukkit.utils.plugin.SherPlugin;
import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;

public abstract class SherSubCommand extends SherPluginFeature {
    
    protected final String command;
    
    public SherSubCommand( final String command, SherPlugin pl ) {
        super(pl);
        if( command == null )
            throw new IllegalArgumentException( super.getClass().getSimpleName() + " cannot be initalized with a null subcommand!" );
        
        this.command = command;

    }
    
    public abstract void onExecute( CommandBundle bundle );
    
    public List<String> onTab( CommandBundle bundle ) { return CommandBundle.EMPTY_LIST; }
    
    public final String getCommand() { return command; }
    
}