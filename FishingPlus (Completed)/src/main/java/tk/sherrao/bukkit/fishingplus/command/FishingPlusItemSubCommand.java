package tk.sherrao.bukkit.fishingplus.command;

import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.fishingplus.FishingPlus;
import tk.sherrao.bukkit.fishingplus.data.RegionDataManager;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class FishingPlusItemSubCommand extends SherSubCommand {

	protected RegionDataManager regionData;
	protected String wrongUsageMsg, invalidItemMsg, invalidChanceMsg, invalidRegionMsg, successMsg;
	protected Sound wrongUsageSound, invalidItemSound, invalidChanceSound, invalidRegionSound, successSound;

	public FishingPlusItemSubCommand( FishingPlus pl ) {
		super( "item", pl );
		
		this.regionData = pl.getRegionDataManager();
		
		this.wrongUsageMsg = config.getString( "messages.commands.item-cmd.wrong-usage" );
		this.invalidItemMsg = config.getString( "messages.commands.item-cmd.invalid-item-in-hand" );
		this.invalidChanceMsg = config.getString( "messages.commands.item-cmd.invalid-chance-specified" );
		this.invalidRegionMsg = config.getString( "messages.commands.item-cmd.invalid-region-specified" );
		this.successMsg = config.getString( "messages.commands.item-cmd.success" );

		this.wrongUsageSound = config.getSound( "sounds.commands.item-cmd.wrong-usage" );
		this.invalidItemSound = config.getSound( "sounds.commands.item-cmd.invalid-item-in-hand" );
		this.invalidChanceSound = config.getSound( "sounds.commands.item-cmd.invalid-chance-specified" );
		this.invalidRegionSound = config.getSound( "sounds.commands.item-cmd.invalid-region-specified" );
		this.successSound = config.getSound( "sounds.commands.item-cmd.success" );

	}

	@Override
	public void onExecute( CommandBundle bundle ) {
		if( bundle.argsMoreThan(3) ) {
			Player player = (Player) bundle.sender;
			ItemStack item = player.getInventory().getItemInMainHand();
			if( item != null && item.getType() != Material.AIR ) {
				try {
					String region = bundle.argAt(1);
					String name = bundle.argAt(2);
					String chanceInput = bundle.argAt(3);
					if( regionData.addItem( region, item, Double.valueOf( chanceInput ), name ) ) 
						bundle.messageSound( successMsg.replace( "[region]", region )
								.replace( "[item]", name ), successSound );
						
					else 
						bundle.messageSound( invalidRegionMsg, invalidRegionSound );
						
				} catch( NumberFormatException e ) {
					bundle.messageSound( invalidChanceMsg, invalidChanceSound );
			
				}
				
			} else
				bundle.messageSound( invalidItemMsg, invalidItemSound );
			
		} else 
			bundle.messageSound( wrongUsageMsg.replace( "[cmd]", bundle.alias ), wrongUsageSound );
		
	}

}