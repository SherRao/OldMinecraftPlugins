package tk.sherrao.bukkit.siege.scheduling;

import java.util.Date;
import java.util.List;

import tk.sherrao.bukkit.siege.Siege;
import tk.sherrao.bukkit.siege.base.Base;
import tk.sherrao.bukkit.utils.plugin.SherEventListener;

public class EventScheduler extends SherEventListener {

	protected List<ScheduleEvent> events;
	
	public EventScheduler( Siege pl ) {
		super( pl );
		
	}
	
	public void addToSchedule( Base base, Date date, boolean repeat ) {
		
		
	}

}
