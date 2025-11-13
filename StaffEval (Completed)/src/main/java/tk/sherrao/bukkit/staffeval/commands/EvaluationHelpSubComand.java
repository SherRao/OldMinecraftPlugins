package tk.sherrao.bukkit.staffeval.commands;

import java.util.List;

import org.bukkit.Sound;

import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class EvaluationHelpSubComand extends SherSubCommand {

	protected List<String> helpMenu;
	protected Sound helpSound;
	
	public EvaluationHelpSubComand( SherPlugin pl ) {
		super( "send", pl );
		
		this.helpMenu = config.getStringList( "help-menu.text" );
		this.helpSound = config.getSound( "help-menu.sound" );
		
	}

	@Override
	public void onExecute( CommandBundle bundle ) {
		bundle.sound( helpSound );
		for( String str : helpMenu )
			bundle.message( str.replace( "[cmd]", bundle.alias ) );
		
	}

}