package tk.sherrao.bukkit.betterborder.commands;

import java.util.List;

import org.bukkit.Sound;

import tk.sherrao.bukkit.betterborder.BetterBorder;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class BorderCommand extends SherCommand {

	protected SherSubCommand centerCmd, dmgCmd, helpCmd, sizeCmd;

	protected List<String> onTab;
	
	protected String wrongUsageMsg, noPermsMsg, senderConsoleMsg;
	protected Sound wrongUsageSound, noPermsSound;

	public BorderCommand( BetterBorder pl ) {
		super( "border", pl );

		this.centerCmd = new BorderCenterSubCommand( pl );
		this.dmgCmd = new BorderDamageSubCommand( pl );
		this.helpCmd = new BorderHelpSubCommand( pl );
		this.sizeCmd = new BorderSizeSubCommand( pl );

		this.onTab = super.asList( "center", "damage", "help", "size" );
		
		this.wrongUsageMsg = config.getString( "messages.wrong-command-usage" );
		this.noPermsMsg = config.getString( "messages.no-perms" );
		this.senderConsoleMsg = config.getString( "messages.sender-is-console" ); 
		this.wrongUsageSound = config.getSound( "sounds.wrong-command-usage" );
		this.noPermsSound = config.getSound( "sounds.no-perms" );

	}

	@Override
	public void onExecute( CommandBundle bundle ) {
		if ( bundle.isPlayer() ) {
			if ( bundle.hasPermission( "border" ) || bundle.sender.isOp() ) {
				if ( bundle.hasArgs() ) {
					switch ( bundle.argAt(0).toLowerCase().charAt(0) ) {
						case 's':
							if ( bundle.hasPermission( "border.set.size" ) || bundle.sender.isOp() )
								sizeCmd.onExecute( bundle );

							else
								bundle.messageSound( noPermsMsg, noPermsSound );

							break;

						case 'd':
							if ( bundle.hasPermission( "border.set.damage" ) || bundle.sender.isOp() )
								dmgCmd.onExecute( bundle );

							else
								bundle.messageSound( noPermsMsg, noPermsSound );

							break;

						case 'c':
							if ( bundle.hasPermission( "border.set.center" ) || bundle.sender.isOp() )
								centerCmd.onExecute( bundle );

							else
								bundle.messageSound( noPermsMsg, noPermsSound );

							break;

						case 'h':
						case '?':
							if ( bundle.hasPermission( "border.help" ) || bundle.sender.isOp() )
								helpCmd.onExecute( bundle );

							else
								bundle.messageSound( noPermsMsg, noPermsSound );

							break;

						default:
							bundle.messageSound( wrongUsageMsg.replace( "[command]", bundle.alias ), wrongUsageSound );
							break;

					}

				} else
					bundle.messageSound( wrongUsageMsg.replace( "[command]", bundle.alias ), wrongUsageSound );

			} else
				bundle.messageSound( noPermsMsg, noPermsSound );
		
		} else 
			bundle.message( senderConsoleMsg );
		
	}

	@Override
	public List<String> onTab( CommandBundle bundle ) {
		if( !bundle.hasArgs() )
			return onTab;
			
		else {
			
		}
		
		return CommandBundle.EMPTY_LIST;

	}

}
