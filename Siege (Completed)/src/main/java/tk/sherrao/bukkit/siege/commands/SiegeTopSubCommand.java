package tk.sherrao.bukkit.siege.commands;

import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;

import org.bukkit.entity.Player;

import com.massivecraft.factions.Faction;

import tk.sherrao.bukkit.siege.LeaderboardDataManager;
import tk.sherrao.bukkit.siege.Siege;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;
import tk.sherrao.utils.TimeUtils;

public class SiegeTopSubCommand extends SherSubCommand {

	protected LeaderboardDataManager leadMgr;
	protected List< Entry<Faction, Integer> > lead;
	protected long lastCheck, cooldown;
	protected List<String> display, tempDisplay;
	
	public SiegeTopSubCommand( Siege pl ) {
		super( "siegetop", pl );
		
		this.leadMgr = pl.getLeaderboardDataManager();
		this.lead = new ArrayList<>();
		this.display = pl.getMessagesConfig().getStringList( "commands.siegetop.display" );
		this.tempDisplay = new ArrayList<>();
		
	}

	@Override
	public void onExecute( CommandBundle bundle ) {
		if( bundle.isPlayer() ) {
			if( bundle.hasOpPermission( "siege.top" ) ) {
				display( (Player) bundle.sender );
				
			} else 
				bundle.messageSound( null, null );
			
		} else
			bundle.messageSound( null, null );
		
	}
	
	private void display( Player player ) {
		if( TimeUtils.isTimedOut( lastCheck, cooldown ) ) {
			lead.clear();
			lead.addAll( leadMgr.getTopTen().entrySet() );
			
		}
	
		tempDisplay.clear();
		for( String str : display ) 
			tempDisplay.add( parse( str ) );

		player.sendMessage( tempDisplay.toArray( new String[ tempDisplay.size() ] ) );
		
	}
	
	private String parse( String str ) {
		for( int i = 0; i < 10; i++ ) {
			Entry<Faction, Integer> entry = lead.get(i);
			str = str.replace( "[faction" + (i+1) + "]", entry.getKey().getTag() )
					.replace( "[wins" + (i+1) + "]", String.valueOf( entry.getValue() ) );
			
		}
		
		return str;
		
	}
	
}
