package tk.sherrao.bukkit.hrestart.tasks;

import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import tk.sherrao.bukkit.hrestart.HRestart;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;
import tk.sherrao.bukkit.utils.plugin.SherTask;

public class MaintainanceModeTicker extends SherTask {
    
    protected YamlConfiguration currentMotd;
    protected File currentMotdFile;
    
    protected int maxTimeSeconds, changeMotdTimeSeconds;
    protected Map<Integer, String> announcements;
    protected Map<Integer, Sound> sounds;

    public MaintainanceModeTicker( SherPlugin pl ) {
        super( pl );
        
        this.currentMotd = ((HRestart) pl).getCurrentMotdYaml();
        this.currentMotdFile = ((HRestart) pl).getCurrentMotdFile();
        
        this.maxTimeSeconds = config.getInt( "timings.maintainance-restart-after" );
        this.changeMotdTimeSeconds = config.getInt( "motd.restarting.change-at" );
        this.announcements = new HashMap<Integer, String>();
        this.sounds = new HashMap<Integer, Sound>();
        
        for( Integer i : config.getIntegerList( "timings.declared-timings-ann" ) )
            announcements.put( i, config.getString( "timings.announcements." + i ) );
   
        for( Integer i : config.getIntegerList( "timings.declared-timings-sounds" ) )
            sounds.put( i, config.getSound( "timings.sounds." + i ) );
        
    }
    
    @Override
    public void fire() {
        announcements.forEach( (k, v) -> {
            if( (maxTimeSeconds - super.getCurrentLoop()) == k ) 
                Bukkit.broadcastMessage( v );
            
        } );
        
        sounds.forEach( (k, v) -> {
            if( (maxTimeSeconds) - super.getCurrentLoop() == k )
                for( Player p : Bukkit.getOnlinePlayers() )
                    p.playSound( p.getLocation(), v, 1.0F, 1.0F );
                    
        } );
        
        if( (maxTimeSeconds - super.getCurrentLoop()) == changeMotdTimeSeconds ) {
            try {
                currentMotd.set( "motd", "restarting" );
                currentMotd.save( currentMotdFile );
            
            } catch( IOException e ) { e.printStackTrace(); }
        
        }
        
        if( super.getCurrentLoop() == maxTimeSeconds ) { 
            try {
                currentMotd.set( "motd", "maintainance" );
                currentMotd.save( currentMotdFile );
            
            } catch( IOException e ) { 
                e.printStackTrace(); 
                
            } finally { Bukkit.shutdown(); }
        }
    }
    
}