package tk.sherrao.bukkit.betterborder.commands;

import org.bukkit.Sound;
import org.bukkit.WorldBorder;
import org.bukkit.entity.Player;

import tk.sherrao.bukkit.betterborder.BetterBorder;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class BorderSizeSubCommand extends SherSubCommand {

	protected String invalidNumberMsg, sameSizeMsg, sizeChangedMsg;
	protected Sound invalidNumberSound, sameSizeSound, sizeChangedSound;
	
	public BorderSizeSubCommand( BetterBorder pl ) {
		super( "size", pl );
		
		this.invalidNumberMsg = config.getString( "messages.set_size.not-a-number" );
		this.sameSizeMsg = config.getString( "messages.set_size.size-unchanged" );
		this.sizeChangedMsg = config.getString( "messages.set_size.size-changed" );
		this.invalidNumberSound = config.getSound( "sounds.set_size.not-a-number" );
		this.sameSizeSound = config.getSound( "sounds.set_size.size-unchanged" );
		this.sizeChangedSound = config.getSound( "sounds.set_size.size-changed" );
		
	}

	@Override
	public void onExecute( CommandBundle bundle ) {
		WorldBorder border = ((Player) bundle.sender).getWorld().getWorldBorder();
		double size;
		
		try {
			size = Double.valueOf( bundle.argAt(1) );
		
		} catch( NumberFormatException | IndexOutOfBoundsException e ) { 
			bundle.messageSound( invalidNumberMsg.replace( "[input]", bundle.argsMoreThan(1) ? bundle.argAt(1) : "N/A" )
					.replace( "[command]", bundle.alias ), invalidNumberSound ); 
			return;
			
		} 

		if( size == border.getSize() ) 
			bundle.messageSound( sameSizeMsg.replace( "[size]", Double.toString( size ) ), sameSizeSound );
			
		else {
			bundle.messageSound( sizeChangedMsg.replace( "[old-size]", Double.toString( border.getSize() ) )
					.replace( "[new-size]", Double.toString( size ) ), sizeChangedSound );
			border.setSize( size );
			
		}
	}

}