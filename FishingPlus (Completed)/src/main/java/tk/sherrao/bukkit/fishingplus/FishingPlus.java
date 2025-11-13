package tk.sherrao.bukkit.fishingplus;

import java.io.File;

import com.sk89q.minecraft.util.commands.CommandException;
import com.sk89q.worldedit.bukkit.WorldEditPlugin;
import com.sk89q.worldguard.bukkit.WGBukkit;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;

import tk.sherrao.bukkit.fishingplus.command.FishingPlusCommand;
import tk.sherrao.bukkit.fishingplus.data.PlayerDataManager;
import tk.sherrao.bukkit.fishingplus.data.RegionDataManager;
import tk.sherrao.bukkit.utils.config.SherConfigurationAlt;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class FishingPlus extends SherPlugin {

	protected File playerDataFile, regionDataFile;
	protected SherConfigurationAlt playerData, regionData;
	
	protected PlayerDataManager playerDataMgr;
	protected RegionDataManager regionDataMgr;
	
	protected WorldEditPlugin wePlugin;
	protected WorldGuardPlugin wgPlugin;
	
	public FishingPlus() {
		super();
		
	}	
	
	@Override
	public void onLoad() {
		super.onLoad();
		
	}
	
	@Override
	public void onEnable() {
		super.onEnable();
		try {
			wgPlugin = WGBukkit.getPlugin();
			wePlugin = wgPlugin.getWorldEdit();
			if( wgPlugin == null )
				throw new RuntimeException( "WorldEdit and/or WorldGuard could not be loaded, are they installed?" );
			
		} catch ( CommandException e ) { e.printStackTrace(); }

		playerDataFile = super.createFile( "player.data.yml" );
		regionDataFile = super.createFile( "rewards.data.yml" );
		playerData = new SherConfigurationAlt( playerDataFile );
		regionData = new SherConfigurationAlt( regionDataFile );
		
		playerDataMgr = new PlayerDataManager( this );
		playerDataMgr.load();
		
		regionDataMgr = new RegionDataManager( this );
		regionDataMgr.load();
		regionDataMgr.addNewRegion( "" );
		
		super.registerEventListener( new PlayerFishingListener( this ) );
		super.registerCommand( "fishingplus", new FishingPlusCommand( this ) );
		super.complete();
		
	}
	
	@Override
	public void onDisable() {
		super.onDisable();
		
	}

	public SherConfigurationAlt getPlayerData() {
		return playerData;
	
	}
	
	public SherConfigurationAlt getRegionData() {
		return regionData;
	
	}
	
	public PlayerDataManager getPlayerDataManager() {
		return playerDataMgr;
	
	}
	
	public RegionDataManager getRegionDataManager() {
		return regionDataMgr;
	
	}
	
	public WorldEditPlugin getWorldEditPlugin() {
		return wePlugin;

	}
	
	public WorldGuardPlugin getWorldGuardPlugin() {
		return wgPlugin;
	
	}
	
}