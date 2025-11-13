package tk.sherrao.bukkit.customtags;

import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;

import tk.sherrao.bukkit.utils.config.SherConfiguration;
import tk.sherrao.bukkit.utils.logging.ColoredLogger;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class DataWatcher {
    
    protected SherPlugin pl;
    protected ColoredLogger log;
    protected SherConfiguration config;
    
    protected File file;
    protected YamlConfiguration yaml;
    
    public DataWatcher( SherPlugin pl ) {
        this.pl = pl;
        this.log = pl.getColoredLogger();
        this.config = pl.getCustomConfig();
        
        this.file = pl.createFile( "tags.yml" );
        this.yaml = YamlConfiguration.loadConfiguration( file );
    
    }
    
    public void setTagFor( Player player, String tag ) {
        try {
            yaml.set( player.getUniqueId().toString() + ".tag", tag );
            yaml.save(file);
        
        } catch( IOException e ) { e.printStackTrace(); }
    }
    
    public void setTagEnabledFor( Player player, String enabled ) {
        try {
            yaml.set( player.getUniqueId().toString() + ".enabled", enabled );
            yaml.save(file);
        
        } catch( IOException e ) { e.printStackTrace(); }
    }
 
    public boolean containsTagFor( Player player ) { 
        return yaml.contains( player.getUniqueId().toString() + ".tag" );
        
    }
    
    public boolean getTagEnabledFor( Player player ) {
        return yaml.getString( player.getUniqueId().toString() + ".enabled" ).equals( "true" );
        
    }
    
    public String getTagFor( Player player ) { 
        return yaml.getString( player.getUniqueId().toString() + ".tag" );
        
    }
    
}