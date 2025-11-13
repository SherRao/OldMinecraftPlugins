package tk.sherrao.bukkit.utils.plugin;

import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

public class SherEventListener extends SherPluginFeature implements Listener {

    public static final EventPriority 
        HIGHEST = EventPriority.HIGHEST,
        HIGH = EventPriority.HIGH,
        NORMAL = EventPriority.NORMAL, 
        LOW = EventPriority.LOW, 
        LOWER = EventPriority.LOWEST,
        LOWEST = EventPriority.MONITOR;
    
    
    public SherEventListener( SherPlugin pl ) {
        super(pl);
        
    }
    
}