package tk.sherrao.bukkit.customranks;

import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;

import tk.sherrao.bukkit.customranks.kits.Kit;
import tk.sherrao.bukkit.customranks.ranks.RankType;
import tk.sherrao.bukkit.utils.logging.ColoredLogger;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class DataWatcher  {
    
    protected SherPlugin pl;
    protected ColoredLogger log;
    protected File folder, ranksFile, cooldownsFile;
    protected FileConfiguration ranks, cooldowns;
    
    public DataWatcher( SherPlugin pl ) { 
        this.pl = pl;
        this.log = pl.getColoredLogger();
        this.folder = new File( pl.getDataFolder(), "//data//" );
        this.ranksFile = new File( folder, "ranks.yml" );
        this.cooldownsFile = new File( folder, "cooldowns.yml" );
        if( !folder.exists() ) 
            folder.mkdir();
            
        loadRankFile();
        loadCooldownsFile();
        
    }
    
    public void reset() {
        if( ranksFile.exists() )
            ranksFile.delete();
        
        if( cooldownsFile.exists() )
            cooldownsFile.delete();
        
        loadRankFile();
        loadCooldownsFile();
        
    }
    
    public void addRankFor( Player player, RankType rank ) {
        try {
            ranks.set( player.getUniqueId().toString(), rank.getName()  );
            ranks.save( ranksFile );
            
        } catch( IOException e ) {
            log.severe( "Could not save rank.yml... IOException generated, printing stacktrace...", e );
            
        }
    }
        
    public void addCooldownFor( Player player, Kit kit, long cooldown ) {
        try {
            cooldowns.set( player.getUniqueId().toString() + ".kit_" + kit.getName(), cooldown );
            cooldowns.save( cooldownsFile );
            
        } catch( IOException e ) {
            log.severe( "Could not save cooldowns.yml... I/O Exception generated, printing stacktrace...", e );
            
        } 
        
    }
    
    public void addCooldownFor( Player player, String command, long cooldown ) {
        try {
            cooldowns.set( player.getUniqueId().toString() + ".command_" + command, cooldown );
            cooldowns.save( cooldownsFile );
            
        } catch( IOException e ) {
            log.severe( "Could not save cooldowns.yml... IOException generated, printing stacktrace...", e );
            
        } 
    }
    
    public boolean containsRankfor( Player player ) {
        return ranks.contains( player.getUniqueId().toString() );
        
    }
    
    public boolean containsCooldownFor( Player player, Kit kit ) {
        return cooldowns.contains( player.getUniqueId().toString() + ".kit_" + kit.getName() );
        
    }
    
    public boolean containsCooldownFor( Player player, String command ) {
        return cooldowns.contains( player.getUniqueId().toString() + ".command_" + command );
        
    }
    
    public RankType getRankFor( Player player ) {
        return RankType.matchRank( ranks.getString( player.getUniqueId().toString() ).toUpperCase() );
        
    }
    
    public long getCooldownFor( Player player, Kit kit ) {
        return cooldowns.getLong( player.getUniqueId() + ".kit_" + kit.getName() );
        
    }
    
    public long getCooldownFor( Player player, String command ) {
        return cooldowns.getLong( player.getUniqueId() + ".command_" + command );
        
    }
    
    private void loadRankFile() {
        if( !ranksFile.exists() ) {
            try {
                log.info( ChatColor.GOLD + "Setting up data-file (data/ranks.yml) for first time use!" );
                ranksFile.createNewFile();
                log.info( ChatColor.GREEN + " data/ranks.yml created successfully!" );
        
            } catch( IOException e ) {
                log.severe( " data/ranks.yml could not be created due to an IOExeption, check stacktrace...", e );
                pl.getPluginLoader().disablePlugin( pl );

            }
            
        }  
        
        this.ranks = YamlConfiguration.loadConfiguration( ranksFile );
        
    }
    
    private void loadCooldownsFile() {
        if( !cooldownsFile.exists() ) {
            try {
                log.info( ChatColor.GOLD + "Setting up data-file (/data/cooldowns.yml) for first time use!" );
                cooldownsFile.createNewFile();
                log.info( ChatColor.GREEN + "data/cooldowns.yml created successfully!" );

            } catch( IOException e ) {
                log.severe( " \"/data/cooldowns.yml\" could not be created due to an IOExeption, check stacktrace...", e );
                pl.getPluginLoader().disablePlugin( pl );
                
            }
        
        }   
        
        this.cooldowns = YamlConfiguration.loadConfiguration( cooldownsFile );

        
    }
    
}