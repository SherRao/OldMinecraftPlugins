package tk.sherrao.bukkit.uhcsb;

import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class UHCScoreboard extends SherPlugin {
    
    protected ScoreboardUpdateManager updateManager;
    protected long updateDelay;
    
    public UHCScoreboard() {
        super();
                
    }
    
    @Override
    public void onLoad() {   
        super.onLoad();
        
    }
    
    @Override
    public void onEnable() {
        super.onEnable();
        this.updateDelay = config.getInt( "scoreboard.updateInterval" );
        super.registerEventListener( "updater", this.updateManager = new ScoreboardUpdateManager( this ) );
        super.getServer().getScheduler().runTaskTimer( this, () -> {
            updateManager.updateScoreboard();
            
        }, updateDelay, updateDelay );
            
        super.complete();
        
    }        
    
    @Override
    public void onDisable() {
        super.onDisable();
        
    }

}