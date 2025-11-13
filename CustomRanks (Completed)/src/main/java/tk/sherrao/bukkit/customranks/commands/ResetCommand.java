package tk.sherrao.bukkit.customranks.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import tk.sherrao.bukkit.customranks.CustomRanks;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class ResetCommand extends SherCommand {
    
    public ResetCommand( SherPlugin pl ) {
        super( "rankreset", pl );
        
        
    }
    
    @Override
    public void onExecute( CommandBundle bundle ) {
        @SuppressWarnings( "deprecation" )
        CommandSender sender = bundle.sender();
        if( sender.hasPermission( "rank.*" ) || sender.hasPermission( "ranks.reset" ) || sender.isOp() ) {
            ((CustomRanks) pl).getDataWatcher().reset();
            for( Player player : Bukkit.getOnlinePlayers() )
                ((CustomRanks) pl).getChat().setPrefix( player, "" );
            
            sender.sendMessage( config.getString( "messages.command.reset" ) );
            if( sender instanceof Player )
                ((Player) sender).playSound( ((Player) sender).getLocation(), config.getSound( "sounds.command.success.reset" ), 1.0F, 1.0F );
            
        } else {
            sender.sendMessage( config.getString( "messages.command.no-perms" ) );
            if( sender instanceof Player )
                ((Player) sender).playSound( ((Player) sender).getLocation(), config.getSound( "sounds.command.failure.reset" ), 1.0F, 1.0F );
        }
        
    }
    
}