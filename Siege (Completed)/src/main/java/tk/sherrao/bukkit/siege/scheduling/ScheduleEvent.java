package tk.sherrao.bukkit.siege.scheduling;

import java.util.Date;

import tk.sherrao.bukkit.siege.Siege;
import tk.sherrao.bukkit.siege.base.Base;
import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;

public class ScheduleEvent extends SherPluginFeature {

	protected Base base;
	protected Date date;
	protected boolean repeat;
	
	public ScheduleEvent( Siege pl, Base base, Date date, boolean repeat ) {
		super( pl );

		this.base = base;
		this.date = date;
		this.repeat = repeat;
		
	}
	
	public void update( Date now ) {
		
		
	}
	
}
