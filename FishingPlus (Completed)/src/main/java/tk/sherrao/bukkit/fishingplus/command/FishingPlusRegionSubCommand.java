package tk.sherrao.bukkit.fishingplus.command;

import org.bukkit.Sound;

import tk.sherrao.bukkit.fishingplus.FishingPlus;
import tk.sherrao.bukkit.fishingplus.data.RegionDataManager;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class FishingPlusRegionSubCommand extends SherSubCommand {

	protected RegionDataManager regionData;
	protected String wrongUsageMsg, alreadyCachedMsg, invalidRegionMsg, successMsg;
	protected Sound wrongUsageSound, alreadyCachedSound, invalidRegionSound, successSound;

	public FishingPlusRegionSubCommand( FishingPlus pl ) {
		super( "region", pl );
		
		this.regionData = pl.getRegionDataManager();
		
		this.wrongUsageMsg = config.getString( "messages.commands.region-cmd.wrong-usage" );
		this.alreadyCachedMsg = config.getString( "messages.commands.region-cmd.region-already-exists" );
		this.invalidRegionMsg = config.getString( "messages.commands.region-cmd.region-doesnt-exist" );
		this.successMsg = config.getString( "messages.commands.region-cmd.success" );
		
		this.wrongUsageSound = config.getSound( "sounds.commands.region-cmd.wrong-usage" );
		this.alreadyCachedSound = config.getSound( "sounds.commands.region-cmd.region-already-exists" );
		this.invalidRegionSound = config.getSound( "sounds.commands.region-cmd.region-doesnt-exist" );
		this.successSound = config.getSound( "sounds.commands.region-cmd.success" );
		
	}

	@Override
	public void onExecute( CommandBundle bundle ) {
		if( bundle.argsMoreThan(1) ) {
			String region = bundle.argAt(1);
			switch( regionData.addNewRegion( region ) ) {
				case SUCCESS:
					bundle.messageSound( successMsg.replace( "[region]", region ), successSound );
					break;
					
				case ALREADY_IN_CACHE:
					bundle.messageSound( alreadyCachedMsg, alreadyCachedSound );
					break;
					
				case INVALID_NAME:
					bundle.messageSound( invalidRegionMsg, invalidRegionSound );
					break;
					
				default:
					throw new RuntimeException( "RegionSubCommand.onExecute(): Switch statement threw a weird error! Contact SherRao straight away!" );
				
			}
			
		} else 
			bundle.messageSound( wrongUsageMsg.replace( "[cmd]", bundle.alias ), wrongUsageSound );
		
	}

}
