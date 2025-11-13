package tk.sherrao.bukkit.bettersponge;

import tk.sherrao.bukkit.bettersponge.listeners.LiquidFlowListener;
import tk.sherrao.bukkit.bettersponge.listeners.SpongePlaceListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class BetterSponge extends SherPlugin {
    
    public BetterSponge() {
        super();
    
    }
    
    @Override
    public void onEnable() {
        super.onEnable();
        super.registerEventListener( "spongeplace", new SpongePlaceListener( this ) );
        super.registerEventListener( "liquidflow", new LiquidFlowListener( this ) );
        super.complete();
    
    }
    
}