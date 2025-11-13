package tk.sherrao.bukkit.duelplus.commands;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import tk.sherrao.bukkit.duelplus.DuelPlus;
import tk.sherrao.bukkit.duelplus.managers.DuelRequestManager;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class DuelDenyCommand extends SherSubCommand {
    
    protected DuelRequestManager requests;
    
    public DuelDenyCommand( SherPlugin pl ) {
        super( "deny", pl );
        
        this.requests = ((DuelPlus) pl).getDuelRequestManager();
        
    }
    
    @Override
    public void onExecute( CommandBundle bundle ) {
        Player duelee = (Player) bundle.sender;
        Player dueler = Bukkit.matchPlayer( bundle.argAt(1) ).get(0);
        requests.onDuelDeny( dueler, duelee );
        
    }
}
