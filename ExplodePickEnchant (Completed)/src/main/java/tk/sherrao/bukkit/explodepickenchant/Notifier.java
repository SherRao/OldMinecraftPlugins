package tk.sherrao.bukkit.explodepickenchant;

import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import tk.sherrao.bukkit.utils.logging.ColoredLogger;

public class Notifier implements Listener {
    
    protected ExplodePickEnchant pl;
    protected ColoredLogger log;
    protected FileConfiguration config;    
    
    public Notifier( ExplodePickEnchant pl, ColoredLogger log ) {
        this.pl = pl;
        this.log = log;
        
    }
    
    @EventHandler( priority = EventPriority.HIGH )
    public void onPlayerJoin( PlayerJoinEvent event ) {
        Player p = event.getPlayer();
    
        if( p.isOp() ) {
            log.info( p.getName().concat( " is op-ed, notifing..." ) );
            
            p.sendMessage( "" );
            p.sendMessage( ChatColor.AQUA + "ExplosivePickaxeEnchchant - V ".concat( pl.getDescription().getVersion() ) );
            p.sendMessage( ChatColor.AQUA + "Developed by SherRao" );
            p.sendMessage( ChatColor.AQUA + "Commissioned by MCSetupSupport" );
            p.sendMessage( "" );
            
        }
    }
    
}