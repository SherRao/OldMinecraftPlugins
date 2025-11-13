package tk.sherrao.bukkit.staffeval;

import tk.sherrao.bukkit.staffeval.commands.EvaluationCommand;
import tk.sherrao.bukkit.staffeval.evals.EvaluationManager;
import tk.sherrao.bukkit.staffeval.evals.EvaluationRequestManager;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class StaffEval extends SherPlugin {

	protected EvaluationManager evalMgr;
	protected EvaluationRequestManager evalReqMgr;
	
	public StaffEval() {
		super();
		
	}
	
	@Override
	public void onLoad() {
		super.onLoad();
		
	}
	
	@Override
	public void onEnable() {
		super.onEnable();
		
		evalMgr = new EvaluationManager( this );
		evalReqMgr = new EvaluationRequestManager( this );
		super.registerCommand( "evaluation", new EvaluationCommand( this ) );
		
		super.complete();
		
	}
	
	@Override
	public void onDisable() {
		super.onDisable();
		
	}
	
	public EvaluationManager getEvaluationManager() {
		return evalMgr;
		
	}
	
	public EvaluationRequestManager getEvaluationRequestManager() {
		return evalReqMgr;
		
	}
	
}