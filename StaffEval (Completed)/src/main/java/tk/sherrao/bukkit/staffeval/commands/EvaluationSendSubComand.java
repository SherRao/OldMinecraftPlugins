package tk.sherrao.bukkit.staffeval.commands;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import tk.sherrao.bukkit.staffeval.StaffEval;
import tk.sherrao.bukkit.staffeval.evals.EvaluationRequestManager;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class EvaluationSendSubComand extends SherSubCommand {

	protected EvaluationRequestManager evalReqMgr;
	
	protected String wrongUsageMsg, invalidPlayerMsg, selfReqMsg;
	protected Sound wrongUsageSound, invalidPlayerSound, selfReqSound;
	
	public EvaluationSendSubComand( StaffEval pl ) {
		super( "send", pl );
		
		this.evalReqMgr = pl.getEvaluationRequestManager();
		
		this.wrongUsageMsg = config.getString( "messages.wrong-cmd-usage" );
		this.invalidPlayerMsg = config.getString( "messages.invalid-player-selected" );
		this.selfReqMsg = config.getString( "messages.request.self-send" );
		
		this.wrongUsageSound = config.getSound( "sounds.wrong-cmd-usage" );
		this.invalidPlayerSound = config.getSound( "sounds.invalid-player-selected" );
		this.selfReqSound = config.getSound( "sounds.request.self-send" );

	}

	@Override
	public void onExecute( CommandBundle bundle ) {
		if( bundle.argsMoreThan(1) ) {
			Player player = Bukkit.getPlayer( bundle.argAt(1) );
			if( player != null ) {
				if( !player.equals( (Player) bundle.sender ) )
					evalReqMgr.addRequest( String.valueOf( System.currentTimeMillis() ), (Player) bundle.sender, player );
				
				else 
					bundle.messageSound( selfReqMsg, selfReqSound );
					
			} else 
				bundle.messageSound( invalidPlayerMsg, invalidPlayerSound );
				
		} else 
			bundle.messageSound( wrongUsageMsg.replace( "[cmd]", bundle.alias ), wrongUsageSound );
		
	}
	
	@Override
	public List<String> onTab( CommandBundle bundle ) {
		if( bundle.argsEqualTo(1) ) {
			List<String> list = new ArrayList<>();
			for( Player player : Bukkit.getOnlinePlayers() )
				list.add( player.getName() );
			
			return list;
			
		} else
			return null;
		
	}

}