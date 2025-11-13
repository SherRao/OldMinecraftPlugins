package tk.sherrao.bukkit.lorebooks.commands;

import java.util.List;

import org.bukkit.Sound;
import org.bukkit.command.CommandException;

import tk.sherrao.bukkit.lorebooks.LoreBooks;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class LoreBookCommand extends SherCommand {

	protected SherSubCommand redeemCmd, createCmd, helpCmd;
	protected List<String> onTab;
	
	protected String noPermsMsg, wrongUsageMsg;
	protected Sound noPermsSound, wrongUsageSound;
	
	public LoreBookCommand( LoreBooks pl ) {
		super( "lorebook", pl );
		
		this.redeemCmd = new LoreBookRedeemSubCommand(pl);
		this.createCmd = new LoreBookCreateSubCommand(pl);
		this.helpCmd = new LoreBookHelpSubCommand(pl);
		this.onTab = super.asList( "create", "redeem", "help" );
		
		this.noPermsMsg = config.getString( "messages.no-perms" );
		this.wrongUsageMsg = config.getString( "messages.wrong-cmd-usage-lorebook" );
		this.noPermsSound = config.getSound( "sounds.no-perms" );
		this.wrongUsageSound = config.getSound( "sounds.wrong-cmd-usage-lorebook" );	
	
	}

	@Override
	protected void onExecute( CommandBundle bundle ) {
		if( bundle.hasArgs() ) {
			switch( bundle.argAt(0).toLowerCase().charAt(0) ) {
				case 'r':
					if( bundle.hasOpPermission( "lorebooks.redeem" ) )
						redeemCmd.onExecute( bundle );
					
					else
						bundle.messageSound( noPermsMsg, noPermsSound );
						
					break;
					
				case 'c':
					if( bundle.hasOpPermission( "lorebooks.create" ) )
						createCmd.onExecute( bundle );
					
					else
						bundle.messageSound( noPermsMsg, noPermsSound );
						
					break;
					
				case '?':
				case 'h':
					if( bundle.hasOpPermission( "lorebooks.help" ) )
						helpCmd.onExecute( bundle );
					
					else
						bundle.messageSound( noPermsMsg, noPermsSound );
						
					break;
					
				default:
					bundle.messageSound( wrongUsageMsg.replace( "[cmd]", bundle.alias ), wrongUsageSound );
					break;
				
			}
			
		} else
			bundle.messageSound( wrongUsageMsg.replace( "[cmd]", bundle.alias ), wrongUsageSound );
			
	}
	
	public List<String> onTab( CommandBundle bundle ) {
		if( !bundle.hasArgs() ) 
			return onTab;

		else {
			try {
				switch( bundle.argAt(0).toLowerCase().charAt(0) ) {
					case 'r':
						return redeemCmd.onTab( bundle );
					
					case 'c':
						return createCmd.onTab( bundle );
					
					case '?':
					case 'h':
						return helpCmd.onTab( bundle );
					
					default:
						return null;
				}
		
			} catch( CommandException | IndexOutOfBoundsException e ) { return onTab; }
		}
	}
	
}