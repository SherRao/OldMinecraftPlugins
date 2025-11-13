package tk.sherrao.bukkit.duelplus;

import java.io.File;

import org.bukkit.Bukkit;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.plugin.PluginManager;

import com.sk89q.minecraft.util.commands.CommandException;
import com.sk89q.worldedit.bukkit.WorldEditPlugin;
import com.sk89q.worldguard.bukkit.WGBukkit;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;

import tk.sherrao.bukkit.duelplus.commands.DuelCommand;
import tk.sherrao.bukkit.duelplus.listeners.EnderpearlUseListener;
import tk.sherrao.bukkit.duelplus.listeners.FixCommandExecuteListener;
import tk.sherrao.bukkit.duelplus.listeners.GappleConsumeListener;
import tk.sherrao.bukkit.duelplus.listeners.HungerLossListener;
import tk.sherrao.bukkit.duelplus.listeners.PlayerDeathListener;
import tk.sherrao.bukkit.duelplus.listeners.PotionConsumeListener;
import tk.sherrao.bukkit.duelplus.listeners.PotionThrowListener;
import tk.sherrao.bukkit.duelplus.managers.ActiveDuelManager;
import tk.sherrao.bukkit.duelplus.managers.DuelRequestManager;
import tk.sherrao.bukkit.duelplus.map.MapCache;
import tk.sherrao.bukkit.utils.config.SherConfiguration;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;
import tk.sherrao.utils.collections.CollectionUtils;

public class DuelPlus extends SherPlugin {

	protected WorldGuardPlugin wg;
    protected WorldEditPlugin we;

    protected SherConfiguration lang, sounds;
    
    protected MapCache mapCache;
    protected DuelRequestManager requests;
    protected ActiveDuelManager duels;
    
    public DuelPlus() {
        super();
    
    }
    
    private void injectPerms() {
        buildPerm( "duelplus.duel.*", "Star notation for all permissions", "faction", "help", "player", "team" );
        buildPerm( "duelplus.duel.faction", "Allows '/duel faction'" );
        buildPerm( "duelplus.duel.help", "Allows '/duel help" );
        buildPerm( "duelplus.duel.player", "Allows '/duel player' " );
        buildPerm( "duelplus.duel.team", "Allows '/duel team' " );
        
    }
    
    @SuppressWarnings( "all" )
    private void buildPerm( String name, String description, String... children ) {
        PluginManager pm = Bukkit.getPluginManager();
        if( children == null || children.length == 0 ) 
            pm.addPermission( new Permission( name, description, PermissionDefault.OP ) );
       
        else {
            int length = children.length;
            String[] keys = new String[ length ];
            Boolean[] values = new Boolean[ length ];
            for( int i = 0; i >= length; i++ ) {
                keys[i] = name.replace( "*", children[i] );
                values[i] = true;
                
            }
            
            pm.addPermission( new Permission( name, description, PermissionDefault.OP, CollectionUtils.newMap( keys, values ) ) );
        
        }
    }
    
    @Override
    public void onLoad() {
        super.onLoad();
        
    }
    
    @Override
    public void onEnable() {
        super.onEnable();
        try {
        	wg = WGBukkit.getPlugin();
			we = wg.getWorldEdit();
		
        } catch ( CommandException e ) {
        	log.severe( "Couldn't load WorldEdit, check your installation!" );
        	log.severe( "Printing stacktrace...", e );
        	
        }

        super.saveResource( "lang.yml", false );
        super.saveResource( "sounds.yml", false );
        
        lang = new SherConfiguration( this, new File( super.getDataFolder(), "lang.yml" ) );
        sounds = new SherConfiguration( this, new File( super.getDataFolder(), "sounds.yml" ) );
        
        mapCache = new MapCache( this );
        duels = new ActiveDuelManager( this );
        requests = new DuelRequestManager( this );
        injectPerms();
        
        super.registerCommand( "duel", new DuelCommand( this ) );
        super.registerAsyncRepeatingTask( requests, 1L, 1L );
        
        super.registerEventListener( new EnderpearlUseListener( this ) );
        super.registerEventListener( new FixCommandExecuteListener( this ) );
        super.registerEventListener( new GappleConsumeListener( this ) );
        super.registerEventListener( new HungerLossListener( this ) );
        super.registerEventListener( new PotionConsumeListener( this ) );
        super.registerEventListener( new PotionThrowListener( this ) );
        super.registerEventListener( new PlayerDeathListener( this ) );
        super.complete();

    }
    
    @Override
    public void onDisable() {
        super.onDisable();
        
    }
        
    public WorldGuardPlugin getWorldGuard() { return wg; }
    
    public WorldEditPlugin getWorldEdit() { return we; }
    
    public SherConfiguration getLangFile() { return lang; }
    
    public SherConfiguration getSoundFile() { return sounds; }

    public MapCache getMapCache() { return mapCache; }
    
    public DuelRequestManager getDuelRequestManager() { return requests; }
    
    public ActiveDuelManager getActiveDuelManager() { return duels; }
    
    public ActiveDuelManager getADM() { return getActiveDuelManager(); }
    
}