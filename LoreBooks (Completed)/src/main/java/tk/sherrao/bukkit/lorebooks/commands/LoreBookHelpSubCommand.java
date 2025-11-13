package tk.sherrao.bukkit.lorebooks.commands;

import org.bukkit.Sound;

import tk.sherrao.bukkit.lorebooks.LoreBooks;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;
import tk.sherrao.utils.strings.StringMultiJoiner;

public class LoreBookHelpSubCommand extends SherSubCommand {

	protected String helpMsg, noPermMsg;
	protected Sound helpSound, noPermSound;
	
	public LoreBookHelpSubCommand( LoreBooks pl ) {
		super( "help", pl );
		
		this.helpMsg = new StringMultiJoiner( "\n" ).add( config.getStringList( "help-menu.text" ) ).toString();
		this.noPermMsg = config.getString( "messages.no-perms" );
		this.helpSound = config.getSound( "help-menu.sound" );
		this.noPermSound = config.getSound( "sounds.no-perms" );
		
	}

	@Override
	public void onExecute( CommandBundle bundle ) {
		if( bundle.hasOpPermission( "lorebook.help" ) ) 
			bundle.messageSound( helpMsg.replace( "[cmd]", bundle.alias ), helpSound );
		
		else
			bundle.messageSound( noPermMsg, noPermSound );
		
	}

}