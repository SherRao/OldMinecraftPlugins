package tk.sherrao.bukkit.siege.commands;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import org.bukkit.Sound;
import org.bukkit.entity.Player;

import tk.sherrao.bukkit.siege.Siege;
import tk.sherrao.bukkit.siege.base.BaseManager;
import tk.sherrao.bukkit.siege.scheduling.EventScheduler;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class SiegeScheduleSubCommand extends SherSubCommand {

	protected EventScheduler events;
	protected BaseManager baseMgr;
	protected SimpleDateFormat dateFormatter;
	
	protected String successMsg, failMsg;
	protected Sound successSound, failSound;
	
	public SiegeScheduleSubCommand( Siege pl ) {
		super( "base", pl );
		
		this.events = pl.getEventScheduler();
		this.baseMgr = pl.getBaseManager();
		this.dateFormatter = new SimpleDateFormat( "EEE MMM dd HH:mm yyyy", new Locale( "en" ) );
		
	}

	@Override
	public void onExecute( CommandBundle bundle ) {
		String base = bundle.argAt(1);
		baseMgr.startEvent( base );
	
	}
	
	//@Override
	@SuppressWarnings( "unused" )
	public void onExecute1( CommandBundle bundle ) {
		Player player = (Player) bundle.sender;
		if( bundle.argsMoreThan(2) ) {
			String event = bundle.argAt(1);
			String type = bundle.argAt(2);
			String time = bundle.argAt(3);
			try {
				Date date = dateFormatter.parse( time );
				
				
			} catch ( ParseException e ) {  }
			
		} else {
			
			
		}
	}

}
