package tk.sherrao.bukkit.hrestart;

import java.io.File;
import java.io.IOException;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.plugin.PluginManager;

import tk.sherrao.bukkit.hrestart.commands.RestartCommand;
import tk.sherrao.bukkit.hrestart.events.ServerPingListener;
import tk.sherrao.bukkit.hrestart.tasks.AutomaticTicker;
import tk.sherrao.bukkit.hrestart.tasks.MaintainanceModeTicker;
import tk.sherrao.bukkit.hrestart.tasks.RestartModeTicker;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;
import tk.sherrao.bukkit.utils.plugin.SherTask;
import tk.sherrao.utils.collections.CollectionUtils;

@SuppressWarnings( "all" )
public class HRestart extends SherPlugin {
    
    protected File currentMotdFile;
    protected YamlConfiguration currentMotd;
    protected SherTask autoTicker, restartTicker, maintainTicker;
    
    public HRestart() {
        super();
        
    }
    
    @Override
    public void onLoad() {
        super.onLoad();
        
    }
    
    @Override
    public void onEnable() {        
        super.onEnable();
        
        this.currentMotdFile = new File( super.getDataFolder(), "current-motd.yml" );
        if( !currentMotdFile.exists() ) {
            try {
                log.info( ChatColor.GOLD + "Trying to create file (HRestart/current-motd.yml) for firstime use" );
                currentMotdFile.createNewFile();
                log.info( ChatColor.GREEN + "(HRestart/current-motd.yml) created successfully!" );

                this.currentMotd = YamlConfiguration.loadConfiguration( currentMotdFile );
                currentMotd.set( "motd", "regular" );
                currentMotd.save( currentMotdFile );

            } catch ( IOException e ) {
                log.severe( "The file (HRestart/current-motd.yml) could not be created, printing stacktrace...", e );
                
            }
        
        }

        this.currentMotd = YamlConfiguration.loadConfiguration( currentMotdFile );
        this.autoTicker = new AutomaticTicker( this );
        this.restartTicker = new RestartModeTicker( this );
        this.maintainTicker = new MaintainanceModeTicker( this );
        
        PluginManager pm = Bukkit.getPluginManager();
        pm.addPermission( buildPerm( "hrestart.*" , "Star notation for all permissions", 
                "hrestart.maintainance-mode", "hrestart.regular-mode", "hrestart.help" ));
        
        pm.addPermission( buildPerm( "hrestart.maintainance-mode", "Allows /hrestart maintainance" ) );
        pm.addPermission( buildPerm( "hrestart.regular-mode", "Allows /hrestart regular" ) );
        pm.addPermission( buildPerm( "hrestart.help", "Allows /hrestart help" ) );

        super.registerCommand( "hrestart", new RestartCommand( this ) );
        super.registerAsyncRepeatingTask( autoTicker, 1L, 1L );
        super.registerEventListener( new ServerPingListener( this ) );
        
        if( currentMotd.getString( "motd" ).equals( "maintainance" ) )
            Bukkit.setWhitelist( true );
        
        else
            Bukkit.setWhitelist( false );
        
        super.complete();
        
    }
    
    @Override
    public void onDisable() {
        super.onDisable();
        
    }
    
    private Permission buildPerm( String name, String description, String... children ) {
        if( children == null || children.length == 0 ) {
            log.info( new StringBuilder()
                    .append( "Permission Added: " )
                    .append( name )
                    .append( " (" )
                    .append( description )
                    .append( ")" )
                    .toString() );
            return new Permission( name, description, PermissionDefault.OP );
            
        } else {
            String[] keys = children;
            Boolean[] values = new Boolean[ keys.length ];
            for( int i = 0; i < keys.length; i++ )
                values[i] = true;
        
            log.info( new StringBuilder()
                    .append( "Permission Added: " )
                    .append( name )
                    .append( " (" )
                    .append( description )
                    .append( ")" )
                    .toString() );
            return new Permission( name, description, PermissionDefault.OP, CollectionUtils.newMap( keys, values ) );
        
        }
    }
    
    public File getCurrentMotdFile() { return currentMotdFile; }
    
    public YamlConfiguration getCurrentMotdYaml() { return currentMotd; }
    
    public SherTask getAutoTickerTask() { return autoTicker; }
    
    public SherTask getRestartTask() { return restartTicker; }
    
    public SherTask getMaintainanceTask() { return maintainTicker; }
    
}