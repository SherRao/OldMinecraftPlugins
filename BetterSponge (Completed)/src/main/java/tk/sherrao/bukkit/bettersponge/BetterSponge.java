package tk.sherrao.bukkit.bettersponge;

import tk.sherrao.bukkit.bettersponge.listeners.LiquidFlowListener;
import tk.sherrao.bukkit.bettersponge.listeners.SpongeBreakListenerOld;
import tk.sherrao.bukkit.bettersponge.listeners.SpongePlaceListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class BetterSponge extends SherPlugin {
    
    public BetterSponge() {
        super();
    
    }
    
    @Override
    public void onLoad() {
    	super.onLoad();
    	
    }
    
    @Override
    public void onEnable() {
        super.onEnable();
        super.registerEventListener( new SpongePlaceListener( this ) );
        super.registerEventListener( new SpongeBreakListenerOld( this ) );
        super.registerEventListener( new LiquidFlowListener( this ) );
        super.complete();
    
    }

    @Override
    public void onDisable() {
    	super.onDisable();
    	
    }
    
}