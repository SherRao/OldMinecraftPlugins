package tk.sherrao.bukkit.betterborder.commands;

import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.WorldBorder;
import org.bukkit.entity.Player;

import tk.sherrao.bukkit.betterborder.BetterBorder;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;
import tk.sherrao.utils.strings.StringMultiJoiner;

public class BorderCenterSubCommand extends SherSubCommand{

	protected String noArgsMsg, sameCenterMsg, centerChangedMsg;
	protected Sound noArgsSound, sameCenterSound, centerChangedSound;
	
	public BorderCenterSubCommand( BetterBorder pl ) {
		super( "center", pl );
		
		this.sameCenterMsg = config.getString( "messages.set_center.center-unchanged" );
		this.centerChangedMsg = config.getString( "messages.set_center.center-changed" );
		
		this.sameCenterSound = config.getSound( "sounds.set_center.center-unchanged" );
		this.centerChangedSound = config.getSound( "sounds.set_center.center-changed" );
		
	}
	 
	@Override
	public void onExecute( CommandBundle bundle ) {
		Player player = (Player) bundle.sender;
		WorldBorder border = player.getWorld().getWorldBorder();
		int newX = player.getLocation().getBlockX();
		int newY = player.getLocation().getBlockY();
		int newZ = player.getLocation().getBlockZ();
		int oldX = border.getCenter().getBlockX();
		int oldY = border.getCenter().getBlockY();
		int oldZ = border.getCenter().getBlockZ();
		
		String oldCoords = new StringMultiJoiner( ", " )
				.add( oldX ).add( oldY ).add( oldZ ).toString();
					
		String newCoords = new StringMultiJoiner( ", " )
				.add( newX ).add( newY ).add( newZ ).toString();
					
		if( oldCoords.equals( newCoords ) ) 
			bundle.messageSound( sameCenterMsg.replace( "[center]", newCoords ), sameCenterSound );
						
		else {
			border.setCenter( new Location( player.getWorld(), player.getLocation().getBlockX(), 
					player.getLocation().getBlockY(), player.getLocation().getBlockZ() ) );
			bundle.messageSound( centerChangedMsg.replace( "[old-center]", oldCoords )
					.replace( "[new-center]", newCoords ), centerChangedSound );
				
		}
	}
	
}