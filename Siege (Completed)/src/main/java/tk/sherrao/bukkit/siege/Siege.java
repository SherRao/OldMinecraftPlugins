package tk.sherrao.bukkit.siege;

import java.io.File;

import org.apache.commons.lang.NullArgumentException;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.bukkit.WorldEditPlugin;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;

import tk.sherrao.bukkit.siege.base.BaseManager;
import tk.sherrao.bukkit.siege.commands.SiegeCommand;
import tk.sherrao.bukkit.siege.scheduling.EventScheduler;
import tk.sherrao.bukkit.utils.config.SherConfiguration;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class Siege extends SherPlugin {
	
	protected WorldEditPlugin wePl;
	protected WorldGuardPlugin wgPl;
	protected WorldEdit we;
	
	protected File messagesConfigFile, soundsConfigFile, baseDataFile, eventsDataFile, siegeConfigFile, siegeDataFile, leaderboardDataFile;
	protected SherConfiguration messagesConfig, soundsConfig, siegeConfig;
	protected FileConfiguration baseData, eventsData, leaderboardData, siegeData;
	
	protected SchematicManipulator schematic;
	protected EventScheduler events;
	protected LeaderboardDataManager leaderboardMgr;
	protected BaseManager baseMgr;
	
	public Siege() {
		super();
		
	}
	
	@Override
	public void onEnable() {
		super.onEnable();
		
		loadDependencies();
		loadFiles();
		
		schematic = new SchematicManipulator( this );
		events = new EventScheduler( this );
		leaderboardMgr = new LeaderboardDataManager( this );
		baseMgr = new BaseManager( this );
		
		super.registerCommand( "siege", new SiegeCommand( this ) );
		
		super.complete();
		
	}
	
	private void loadDependencies() {
		try {
			wePl = (WorldEditPlugin) super.getServer().getPluginManager().getPlugin( "WorldEdit" );
			wgPl = (WorldGuardPlugin) super.getServer().getPluginManager().getPlugin( "WorldGuard" );
			if( wePl == null ) {
				throw new NullPointerException( "Failed to find WorldEdit!" );
				
			} else if( wgPl == null ) {
				throw new NullArgumentException( "Failed to find WorldGuard!" );
				
			} else
				we = wePl.getWorldEdit();
			
		} catch( NullPointerException e ) { log.severe( "Failed to load WorldEdit or WorldGuard, are they installed?", e ); }
		
	}
	
	private void loadFiles() {
		super.saveResource( "messages.config.yml", false );
		super.saveResource( "sounds.config.yml", false );
		super.saveResource( "siege.config.yml", false );

		messagesConfigFile = super.createFile( "messages.config.yml" );
		soundsConfigFile = super.createFile( "sounds.config.yml" );
		siegeConfigFile = super.createFile( "siege.config.yml" );
		
		baseDataFile = super.createFile( "base.data.yml" );
		siegeDataFile = super.createFile( "siege.data.yml" );
		leaderboardDataFile = super.createFile( "leaderboard.data.yml" );
		
		messagesConfig = new SherConfiguration( this, messagesConfigFile );
		soundsConfig = new SherConfiguration( this, soundsConfigFile );
		siegeConfig = new SherConfiguration( this, siegeConfigFile ); 
		
		baseData = YamlConfiguration.loadConfiguration( baseDataFile );
		siegeData = YamlConfiguration.loadConfiguration( siegeDataFile );
		leaderboardData = YamlConfiguration.loadConfiguration( leaderboardDataFile );
		
	}
	
	@Override
	public void onDisable() {
		super.onDisable();
		
	}
	
	public WorldEditPlugin getWorldEditPlugin() {
		return wePl;
		
	}
	
	public WorldGuardPlugin getWorldGuardPlugin() {
		return wgPl;
		
	}
	
	public WorldEdit getWorldEdit() {
		return we;
		
	}
	
	public SchematicManipulator getSchematicManipulator() {
		return schematic;
		
	}
	
	public LeaderboardDataManager getLeaderboardDataManager() {
		return leaderboardMgr;
		
	}
	
	public EventScheduler getEventScheduler() {
		return events;
		
	}
	
	public BaseManager getBaseManager() {
		return baseMgr;
		
	}
	
	public File getMessagesConfigFile() {
		return messagesConfigFile;
		
	}
	
	public File getSoundsConfigFile() {
		return soundsConfigFile;
		
	}
	
	public File getSiegeConfigFile() {
		return siegeConfigFile;
		
	}
	
	public File getBaseDataFile() {
		return baseDataFile;
		
	}
	
	public File getLeaderboardDataFile() {
		return leaderboardDataFile;
		
	}
	
	public SherConfiguration getMessagesConfig() {
		return messagesConfig;
		
	}
	
	public SherConfiguration getSoundsConfig() {
		return soundsConfig;
		
	}
	
	public FileConfiguration getBaseData() {
		return baseData;
		
	}
	
	public FileConfiguration getLeaderboardData() {
		return leaderboardData;
		
	}
	
}