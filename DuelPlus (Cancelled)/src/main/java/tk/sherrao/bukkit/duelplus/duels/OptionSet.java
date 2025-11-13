package tk.sherrao.bukkit.duelplus.duels;

public class OptionSet {

	protected boolean enderpearlsEnabled,
		dropInvOnDeath,
		gapplesEnabled,
		hungerEnabled,
		potionsEnabled,
		commandFixAllowed;
	
    public OptionSet( final boolean enderpearls, final boolean dropInv, final boolean gapples, 
            final boolean hungerLoss, final boolean potions, final boolean commandFix ) {
        
    	this.enderpearlsEnabled = enderpearls;
    	this.dropInvOnDeath = dropInv;
    	this.gapplesEnabled = gapples;
    	this.hungerEnabled = hungerLoss;
    	this.potionsEnabled = potions;
    	this.commandFixAllowed = commandFix;
        
    }
    
    public boolean enderpearlsEnabled() { return enderpearlsEnabled; }
    
    public boolean dropInventoryOnDeath() { return dropInvOnDeath; }
    
    public boolean gapplesEnabled() { return gapplesEnabled; }
    
    public boolean hungerEnabled() { return hungerEnabled; }

    public boolean potionsEnabled() { return potionsEnabled; }
    
    public boolean commandFixAllowed() { return commandFixAllowed; }
    
    public static final OptionSet newOptionSet( final boolean enderpearlsEnabled, final boolean dropInventoryOnDeath, 
            final boolean gapplesEnabled, final boolean hungerEnabled, final boolean potionsEnabled, 
            final boolean commandFixAllowed ) {
        
        return new OptionSet( enderpearlsEnabled, dropInventoryOnDeath, gapplesEnabled, hungerEnabled, 
                potionsEnabled, commandFixAllowed );
        
    }
    
}
