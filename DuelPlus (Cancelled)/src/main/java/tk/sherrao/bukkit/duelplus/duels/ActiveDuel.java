package tk.sherrao.bukkit.duelplus.duels;

import org.bukkit.entity.Player;

import tk.sherrao.bukkit.duelplus.map.Map;

public class ActiveDuel {
	
	private class Lock {}
	private final Object lock = new Lock();
	
    protected final Player dueler, duelee;
    protected final DuelType type;
    protected final Map map;
    protected final OptionSet options;
    protected final int id;
    
    public ActiveDuel( final Player dueler, final Player duelee, final DuelType type, final Map map, 
            final OptionSet options, final int id ) {
        this.dueler = dueler;
        this.duelee = duelee;
        this.type = type;
        this.map = map;
        this.options = options;
        this.id = id;
        
    }
    
    public Player getDueler() { return dueler; }
    
    public Player getDuelee() { return duelee; }
    
    public DuelType getDuelType() { return type; }
    
    public Map getMap() { return map; }
    
    public OptionSet options() { synchronized( lock ) { return options; } }
    
    public int getID() { return id; }
    
}