package tk.sherrao.bukkit.staffeval.evals;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import org.bukkit.Sound;
import org.bukkit.entity.Player;

import tk.sherrao.bukkit.staffeval.StaffEval;
import tk.sherrao.bukkit.utils.JsonBuilder;
import tk.sherrao.bukkit.utils.JsonBuilder.ClickAction;
import tk.sherrao.bukkit.utils.JsonBuilder.HoverAction;
import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;

public class EvaluationRequestManager extends SherPluginFeature {

	private final class Lock {}
	private final Object lock = new Lock();
	
	protected EvaluationManager evalMgr;
	protected List<EvaluationRequest> requests;
	
	protected String reqReceiveHelpfulText, reqReceiveHelpfulHoverText, reqReceiveNonHelpfulText, reqReceiveNonHelpfulHoverText;
	protected JsonBuilder reqReceived;
	
	protected String reqAlreadySentMsg, reqSentMsg, reqReceiveMsg, invalidReqMsg, 
			evalHelpfulSentMsg, evalHelpfulReceivedMsg, evalNonHelpfulSentMsg, evalNonHelpfulReceivedMsg;
	protected Sound reqAlreadySentSound, reqSentSound, reqReceiveSound, invalidReqSound,
			evalHelpfulSentSound, evalHelpfulReceivedSound, evalNonHelpfulSentSound, evalNonHelpfulReceivedSound;

	public EvaluationRequestManager( StaffEval pl ) {
		super(pl);
		
		this.evalMgr = pl.getEvaluationManager();
		this.requests = Collections.synchronizedList( new ArrayList<>() );

		this.reqReceiveHelpfulText = config.getString( "messages.request-clickable.helpful-text" );
		this.reqReceiveHelpfulHoverText = config.getString( "messages.request-clickable.helpful-hover" );
		this.reqReceiveNonHelpfulText = config.getString( "messages.request-clickable.non-helpful-text" );
		this.reqReceiveNonHelpfulHoverText = config.getString( "messages.request-clickable.non-helpful-hover" );

		this.reqReceived = new JsonBuilder();
		
		this.reqAlreadySentMsg = config.getString( "messages.request.already-sent" );
		this.reqSentMsg = config.getString( "messages.request.sent" );
		this.reqReceiveMsg = config.getString( "messages.request.received" );
		
		this.invalidReqMsg = config.getString( "messages.response.non-existent-request" );
		this.evalHelpfulSentMsg = config.getString( "messages.response.evaluator.helpful" );
		this.evalHelpfulReceivedMsg = config.getString( "messages.response.evaluee.helpful" );
		this.evalNonHelpfulSentMsg = config.getString( "messages.response.evaluator.non-helpful" );
		this.evalNonHelpfulReceivedMsg = config.getString( "messages.response.evaluee.non-helpful" );
		
		
		this.reqAlreadySentSound = config.getSound( "sounds.request.already-sent" );
		this.reqSentSound = config.getSound( "sounds.request.sent" );
		this.reqReceiveSound = config.getSound( "sounds.request.received" );
		
		this.invalidReqSound = config.getSound( "sounds.response.non-existent-request" );
		this.evalHelpfulSentSound = config.getSound( "sounds.response.evaluator.helpful" );
		this.evalHelpfulReceivedSound = config.getSound( "sounds.response.evaluee.helpful" );
		this.evalNonHelpfulSentSound = config.getSound( "sounds.response.evaluator.non-helpful" );
		this.evalNonHelpfulReceivedSound = config.getSound( "sounds.response.evaluee.non-helpful" );
		
	}
	
	private boolean tryRemove( Player sender, Player evaluator ) {
		synchronized( lock ) {
			Iterator<EvaluationRequest> it = requests.iterator();
			for( ;it.hasNext(); ) {
				EvaluationRequest req = it.next();
				if( req.getEvaluator().equals( evaluator ) && req.getRequestSender().equals( sender ) ) {
					it.remove();
					return true;
					
				} else
					continue;
					
			}			

			return false;
		
		}
	}

	public void addRequest( String id, Player sender, Player receiver ) {
		synchronized( lock ) {
			if( !containsRequest( sender, receiver ) ) {
				pl.playSound( sender, reqSentSound );
				sender.sendMessage( reqSentMsg.replace( "[player]", receiver.getName() ) );
				requests.add( new EvaluationRequest( sender, receiver ) );
				
				pl.playSound( receiver, reqReceiveSound );
				receiver.sendMessage( reqReceiveMsg.replace( "[player]", sender.getName() ) );
				
				reqReceived
				.empty()
				.text( reqReceiveHelpfulText )
				.clickEvent( ClickAction.RUN_COMMAND, "/evaluation response helpful " + sender.getName() )
				.hoverEvent( HoverAction.SHOW_TEXT, reqReceiveHelpfulHoverText )
				
				.text( reqReceiveNonHelpfulText )
				.clickEvent( ClickAction.RUN_COMMAND, "/evaluation response nonhelpful " + sender.getName() )
				.hoverEvent( HoverAction.SHOW_TEXT, reqReceiveNonHelpfulHoverText )	
				.toPlayer( receiver );

			} else {
				sender.sendMessage( reqAlreadySentMsg );
				pl.playSound( sender, reqAlreadySentSound );
			
			}
		}
	}
	
	public void removeRequest( Player sender, Player evaluator, boolean helpful ) {
		if( tryRemove( sender, evaluator ) ) {
			if( helpful ) {
				sender.sendMessage( evalHelpfulReceivedMsg.replace( "[player]", evaluator.getName() ) );
				sender.playSound( sender.getLocation(), evalHelpfulSentSound, 1F, 1F );
				evaluator.sendMessage( evalHelpfulSentMsg.replace( "[player]", sender.getName() ) );
				evaluator.playSound( evaluator.getLocation(), evalHelpfulReceivedSound, 1F, 1F );
				evalMgr.addHelpful( sender );
				
				
			} else {
				sender.sendMessage( evalNonHelpfulReceivedMsg.replace( "[player]", evaluator.getName() ) );
				sender.playSound( sender.getLocation(), evalNonHelpfulSentSound, 1F, 1F );
				evaluator.sendMessage( evalNonHelpfulSentMsg.replace( "[player]", sender.getName() )  );
				evaluator.playSound( evaluator.getLocation(), evalNonHelpfulReceivedSound, 1F, 1F );
				evalMgr.addNonHelpful( sender );
				
			}
			
		} else {
			evaluator.sendMessage( invalidReqMsg );
			pl.playSound( evaluator, invalidReqSound );
			
		}
	}
	
	public boolean containsRequest( Player sender, Player evaluator ) {
		synchronized( lock ) {
			for( EvaluationRequest req : requests ) {
				if( req.getEvaluator().equals( evaluator ) && req.getRequestSender().equals( sender ) )
					return true;
					
				else
					continue;
				
			}
			
			return false;
		}
	}
	
}