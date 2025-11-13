package tk.sherrao.bukkit.duelplus.duels;

import org.bukkit.entity.Player;

public class DuelRequest {
    
    protected Player dueler, duelee;
    protected DuelType type;
    protected long initiated;
    
    public DuelRequest( Player dueler, Player duelee, DuelType type, long initiated, OptionSet optionSet ) {
        this.dueler = dueler;
        this.duelee = duelee;
        this.type = type;
        this.initiated = initiated;

    }

    public Player getDueler() { return dueler; } 
    
    public Player getDuelee() { return duelee; }
    
    public DuelType getType() { return type; }
    
    public long getWhenInitiated() { return initiated; }

}