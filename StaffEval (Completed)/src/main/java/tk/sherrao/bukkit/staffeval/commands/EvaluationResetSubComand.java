package tk.sherrao.bukkit.staffeval.commands;

import java.io.IOException;

import org.bukkit.Sound;

import tk.sherrao.bukkit.staffeval.StaffEval;
import tk.sherrao.bukkit.staffeval.evals.EvaluationManager;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class EvaluationResetSubComand extends SherSubCommand {

	protected EvaluationManager evalMgr;
	
	protected String resetSuccessMsg, resetFailureMsg;
	protected Sound resetSuccessSound, resetFailureSound;
	
	public EvaluationResetSubComand( StaffEval pl ) {
		super( "reset", pl );
		
		this.evalMgr = pl.getEvaluationManager();
	
		this.resetSuccessMsg = config.getString( "messages.reset.successful" );
		this.resetFailureMsg = config.getString( "messages.reset.failure" );
		this.resetSuccessSound = config.getSound( "sounds.reset.successful" );
		this.resetFailureSound = config.getSound( "sounds.reset.failure" );

	}

	@Override
	public void onExecute( CommandBundle bundle ) {
		try {
			evalMgr.reset();
			bundle.messageSound( resetSuccessMsg, resetSuccessSound );
			
			
		} catch( IOException e ) {
			log.severe( "Failed to reset data for evaluations, see stacktrace...", e );
			bundle.messageSound( resetFailureMsg, resetFailureSound );
			
		}
		
	}

}