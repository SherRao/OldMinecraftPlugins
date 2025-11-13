package tk.sherrao.bukkit.staffeval.commands;

import java.util.List;

import org.bukkit.Sound;

import tk.sherrao.bukkit.staffeval.StaffEval;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class EvaluationCommand extends SherCommand {

	protected SherSubCommand sendCmd, resetCmd, helpCmd, responseCmd;
	protected List<String> onTab;
	
	protected String noPermsMsg, wrongUsageMsg, senderNotPlayerMsg;
	protected Sound noPermsSound, wrongUsageSound, senderNotPlayerSound;
	
	public EvaluationCommand( StaffEval pl ) {
		super( "evaluation", pl );
		
		this.sendCmd = new EvaluationSendSubComand(pl);
		this.resetCmd = new EvaluationResetSubComand(pl);
		this.helpCmd = new EvaluationHelpSubComand(pl);
		this.responseCmd = new EvaluationResponseSubCommand(pl);
		this.onTab = super.asList( "help", "reset", "response", "send" );

		this.noPermsMsg = config.getString( "messages.no-perms" );
		this.wrongUsageMsg = config.getString( "messages.wrong-cmd-usage" );
		this.senderNotPlayerMsg = config.getString( "messages.cmd-executor-not-player" );
		
		this.noPermsSound = config.getSound( "sounds.no-perms" );
		this.wrongUsageSound = config.getSound( "sounds.wrong-cmd-usage" );
		this.senderNotPlayerSound = config.getSound( "sounds.cmd-executor-not-player" );

	}

	@Override
	protected void onExecute( CommandBundle bundle ) {
		if ( bundle.isPlayer() ) {
			if ( bundle.hasArgs() ) {
				switch ( bundle.argAt( 0 ).toLowerCase() ) {
					case "send":
						if ( bundle.hasOpPermission( "evals.send" ) )
							sendCmd.onExecute( bundle );

						else
							bundle.messageSound( noPermsMsg, noPermsSound );

						break;	

					case "reset":
						if ( bundle.hasOpPermission( "evals.reset" ) )
							resetCmd.onExecute( bundle );

						else
							bundle.messageSound( noPermsMsg, noPermsSound );

						break;

					case "help":
					case "?":
						if ( bundle.hasOpPermission( "evals.help" ) )
							helpCmd.onExecute( bundle );

						else
							bundle.messageSound( noPermsMsg, noPermsSound );

						break;

					case "response":
						if ( bundle.hasOpPermission( "evals.respond" ) )
							responseCmd.onExecute( bundle );

						else
							bundle.messageSound( noPermsMsg, noPermsSound );

						break;

					default:
						bundle.messageSound( wrongUsageMsg.replace( "[cmd]", bundle.alias ), wrongUsageSound );
						break;
						
				}

			} else
				bundle.messageSound( wrongUsageMsg.replace( "[cmd]", bundle.alias ), wrongUsageSound );

		} else 
			bundle.messageSound( senderNotPlayerMsg, senderNotPlayerSound );

	}
	
	@Override
	public List<String> onTab( CommandBundle bundle ) {
		if( !bundle.hasArgs() ) 
			return onTab;
			
		else {
			switch( bundle.argAt(0).toLowerCase() ) {
				case "help":
					return helpCmd.onTab( bundle );
					
				case "reset":
					return resetCmd.onTab( bundle );
					
				case "response":
					return responseCmd.onTab( bundle );
					
				case "send":
					return sendCmd.onTab( bundle );
					
				default:
					return null;
				
			}
		} 
	}

}