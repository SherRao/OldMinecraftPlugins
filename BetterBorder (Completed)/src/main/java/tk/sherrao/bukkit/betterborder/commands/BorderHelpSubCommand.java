package tk.sherrao.bukkit.betterborder.commands;

import java.util.List;

import org.bukkit.Sound;

import tk.sherrao.bukkit.betterborder.BetterBorder;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class BorderHelpSubCommand extends SherSubCommand {

	protected List<String> helpMenu;
	protected Sound helpSound;
	
	public BorderHelpSubCommand( BetterBorder pl ) {
		super( "help", pl );
		
		this.helpMenu = config.getStringList( "help-menu" );
		this.helpSound = config.getSound( "sounds.help-menu" );
		
	}
	
	@Override
	public void onExecute( CommandBundle bundle ) {
		bundle.sound( helpSound );
		for( String str : helpMenu )
			bundle.message( str.replace( "[command]", bundle.alias ) );
		
	}
	
}