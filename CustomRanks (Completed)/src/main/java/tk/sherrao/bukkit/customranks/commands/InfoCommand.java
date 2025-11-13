package tk.sherrao.bukkit.customranks.commands;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class InfoCommand extends SherCommand {
    
    
    public InfoCommand( SherPlugin pl ) {
        super( "rankinfo", pl );
    
    }

    @SuppressWarnings( "deprecation" )
    @Override
    protected void onExecute( CommandBundle bundle ) {
        CommandSender sender = bundle.sender();
        if( sender.hasPermission( "rank.*" ) || sender.hasPermission( "ranks.info" ) || sender.isOp() ) {
            sender.sendMessage( "&aCustom Ranks - Version " + pl.getDescription().getVersion() );
            sender.sendMessage( "&aDeveloped by SherRao" );
            if( sender instanceof Player )
                ((Player) sender).playSound( ((Player) sender).getLocation(), config.getSound( "sounds.command.failure.info" ), 1.0F, 1.0F );
            
        } else {
            sender.sendMessage( config.getString( "messages.command.no-perms") );
            if( sender instanceof Player )
                ((Player) sender).playSound( ((Player) sender).getLocation(), config.getSound( "sounds.command.failure.info" ), 1.0F, 1.0F );
                
        }
        
    }
    
}