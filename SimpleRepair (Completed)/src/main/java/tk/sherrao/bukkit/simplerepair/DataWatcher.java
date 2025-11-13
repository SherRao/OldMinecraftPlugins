package tk.sherrao.bukkit.simplerepair;

import org.bukkit.ChatColor;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;

import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class DataWatcher {
    
    protected SherPlugin pl;
    protected File cooldownsFILE;
    protected YamlConfiguration cooldownsYAML;
    
    public DataWatcher( SherPlugin pl ) {
        this.pl = pl;
        this.cooldownsFILE= new File( pl.getDataFolder(), "current-motd.yml" );
        if( !cooldownsFILE.exists() ) {
            try {
                pl.getColoredLogger().info( ChatColor.GOLD + "Trying to create file HRestart/current-motd.yml for firstime use" );
                cooldownsFILE.createNewFile();
                pl.getColoredLogger().info( ChatColor.GREEN + "HRestart/current-motd.yml  created successfully!" );
                
            } catch ( IOException e ) {
                pl.getColoredLogger().severe( "The file HRestart/current-motd.yml could not be created, printing stacktrace...", e );
                
            }
            
        } 
        
        this.cooldownsYAML = YamlConfiguration.loadConfiguration( cooldownsFILE );
    
    }
    
    public void addCooldown_FIX_ALL( Player player ) {
        try {
            cooldownsYAML.set( "cooldowns.fix-all." + player.getUniqueId(), System.currentTimeMillis() );
            cooldownsYAML.save( cooldownsFILE );
        
        } catch ( IOException e ) {
            pl.getColoredLogger().severe( "Encountered I/O (Input/Output) Exception while writing \"cooldowns.fix-all." + player.getUniqueId() + "\" to cooldowns.yml... Printing stacktrace...", e );

        }
        
    }
    
    public void addCooldown_FIX_HAND( Player player ) {
        try {
            cooldownsYAML.set( "cooldowns.fix-hand." + player.getUniqueId(), System.currentTimeMillis() );
            cooldownsYAML.save( cooldownsFILE );
 
        } catch( IOException e ) { 
            pl.getColoredLogger().severe( "Encountered I/O (Input/Output) Exception while writing \"cooldowns.fix-all." + player.getUniqueId() + "\" to cooldowns.yml... Printing stacktrace...", e );
            
        }
            
    }
    
    public boolean containsCooldown_FIX_ALL( Player player ) {
        return cooldownsYAML.contains( "cooldowns.fix-all." + player.getUniqueId() );
        
    }
    
    public boolean containsCooldown_FIX_HAND( Player player ) {
        return cooldownsYAML.contains( "cooldowns.fix-hand." + player.getUniqueId() );
        
    }
    
    public long getCooldown_FIX_ALL( Player player ) {
        return cooldownsYAML.getLong( "cooldowns.fix-all." + player.getUniqueId() );
        
    }
    
    public long getCooldown_FIX_HAND( Player player ) {
        return cooldownsYAML.getLong( "cooldowns.fix-hand." + player.getUniqueId() );
        
    }
    
}