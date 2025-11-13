package tk.sherrao.bukkit.staffeval.commands;

import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import tk.sherrao.bukkit.staffeval.StaffEval;
import tk.sherrao.bukkit.staffeval.evals.EvaluationRequestManager;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class EvaluationResponseSubCommand extends SherSubCommand {

	protected EvaluationRequestManager evalReqMgr;
	
	protected String wrongUsageMsg, invalidResponseMsg, invalidPlayerMsg;
	protected Sound wrongUsageSound, invalidResponseSound, invalidPlayerSound;
	
	public EvaluationResponseSubCommand( StaffEval pl ) {
		super( "response", pl );
		
		this.evalReqMgr = pl.getEvaluationRequestManager();
		
		this.wrongUsageMsg = config.getString( "messages.wrong-cmd-usage" );
		this.invalidResponseMsg = config.getString( "messages.response.invalid-response" );
		this.invalidPlayerMsg = config.getString( "messages.invalid-player-selected" );
	
		this.wrongUsageSound = config.getSound( "sounds.wrong-cmd-usage" );
		this.invalidResponseSound = config.getSound( "sounds.response.invalid-response" );
		this.invalidPlayerSound = config.getSound( "sounds.invalid-player-selected" );
		
	}

	@Override
	public void onExecute( CommandBundle bundle ) {
		if( bundle.argsMoreThan(2) ) {
			String response = bundle.argAt(1);
			Player user = Bukkit.getPlayerExact( bundle.argAt(2) );
			if( response.equalsIgnoreCase( "helpful" ) || response.equalsIgnoreCase( "nonhelpful" ) ) {
				if( user != null )
					evalReqMgr.removeRequest( user, (Player) bundle.sender, response.equalsIgnoreCase( "helpful" ) ); 
					
				else
					bundle.messageSound( invalidPlayerMsg, invalidPlayerSound );
				
			} else
				bundle.messageSound( invalidResponseMsg, invalidResponseSound );
			
		} else
			bundle.messageSound( wrongUsageMsg, wrongUsageSound );
			
	}

}