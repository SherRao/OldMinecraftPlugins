package tk.sherrao.spigot.betterdispenser;

import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class BetterDispenser extends SherPlugin {

    public BetterDispenser() {
    
    }
    
    @Override
    public void onLoad() {
        super.onLoad();
        
    }
    
    @Override
    public void onEnable() {
        super.onEnable();
        super.registerEventListener( new DispenserSeedListener( this ) );
        super.complete();
        
    }
    
    @Override
    public void onDisable() {
        super.onDisable();
        
    }

}