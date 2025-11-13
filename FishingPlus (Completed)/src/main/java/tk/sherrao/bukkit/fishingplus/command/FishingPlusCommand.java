package tk.sherrao.bukkit.fishingplus.command;

import org.bukkit.Sound;
import org.bukkit.entity.Player;

import tk.sherrao.bukkit.fishingplus.FishingGuiLoader;
import tk.sherrao.bukkit.fishingplus.FishingPlus;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class FishingPlusCommand extends SherCommand {

	protected SherSubCommand itemCmd, regionCmd;
	protected FishingGuiLoader gui;
	protected String executorPlayerMsg, noPermsMsg;
	protected Sound executorPlayerSound, noPermsSound;
	
	public FishingPlusCommand( FishingPlus pl ) {
		super( "fishingplus", pl );
		
		this.itemCmd = new FishingPlusItemSubCommand( pl );
		this.regionCmd = new FishingPlusRegionSubCommand( pl );
		this.gui = new FishingGuiLoader( pl );
		
		this.executorPlayerMsg = config.getString( "messages.commands.executor-isnt-player" );
		this.noPermsMsg = config.getString( "messages.commands.no-perms" );
		this.executorPlayerSound = config.getSound( "sounds.commands.executor-isnt-player" );
		this.noPermsSound = config.getSound( "sounds.commands.no-perms" );
		
	}

	@Override
	protected void onExecute( CommandBundle bundle ) {
		if( bundle.isPlayer() ) {
			Player player = (Player) bundle.sender;
			if( bundle.hasArgs() ) {
				switch( bundle.argAt(0).toLowerCase().charAt(0) ) {
					case 'r':
						if( bundle.hasOpPermission( "fishingplus.region" ) ) 
							regionCmd.onExecute( bundle );
						
						else bundle.messageSound( noPermsMsg, noPermsSound );
						break;
						
					case 'i':
						if( bundle.hasOpPermission( "fishingplus.item" ) )
							itemCmd.onExecute( bundle );
						
						else bundle.messageSound( noPermsMsg, noPermsSound );
						break;
						
					default:
						gui.show( player, 0 );
						break;
						
				}
				
			} else
				gui.show( player, 0 );
				
		} else
			bundle.messageSound( executorPlayerMsg, executorPlayerSound );
			
	}

}