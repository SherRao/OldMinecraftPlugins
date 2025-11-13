package tk.sherrao.bukkit.staffeval.evals;

import org.bukkit.entity.Player;

public class EvaluationRequest {
	
	protected Player sender, evaluator;
	protected boolean expired;
	
	public EvaluationRequest( Player sender, Player evaluator ) {
		this.sender = sender;
		this.evaluator = evaluator;
		
	}
	
	public void expire() {
		expired = true;
		
	}
	
	public Player getRequestSender() {
		return sender;
		
	}
	
	public Player getEvaluator() {
		return evaluator;
		
	}
	
	public boolean expired() {
		return expired;
		
	}
	
}