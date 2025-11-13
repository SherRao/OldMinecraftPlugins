package tk.sherrao.bukkit.hrestart.events;

import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.server.ServerListPingEvent;

import tk.sherrao.bukkit.hrestart.HRestart;
import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class ServerPingListener extends SherEventListener {
    
    protected YamlConfiguration currentMotd;
    protected String firstMotdLine, secondMotdLine;
    protected StringBuilder sb;
    
    public ServerPingListener( SherPlugin pl ) {
        super( pl );

        this.currentMotd = ((HRestart) pl).getCurrentMotdYaml();
        this.sb = new StringBuilder();
        
    }
    
    @EventHandler( priority = EventPriority.HIGHEST )
    public void onServerPing( ServerListPingEvent event ) {
        updateMotd();
        sb.setLength(0);
        sb.append( firstMotdLine )
        .append( "\n" )
        .append( secondMotdLine );
        
        event.setMotd( sb.toString() );
        
    }
    
    private void updateMotd() {
        switch( currentMotd.getString( "motd" ) ) {
            case "restarting":
                firstMotdLine = config.getString( "motd.restarting.lines.first" );
                secondMotdLine = config.getString( "motd.restarting.lines.second" );
                break;
                
            case "regular":
                firstMotdLine = config.getString( "motd.regular-mode.lines.first" );
                secondMotdLine = config.getString( "motd.regular-mode.lines.second" );
                break;
                
            case "maintainance":
                firstMotdLine = config.getString( "motd.maintainance-mode.lines.first" );
                secondMotdLine = config.getString( "motd.maintainance-mode.lines.second" );
                break;

        }
    }
    
}