package tk.sherrao.spigot.tcs;

import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class ToggleableChatCensor extends SherPlugin {

    private PlayerCensorTracker players;
    
    public ToggleableChatCensor() {
        
        
    }
    
    @Override
    public void onEnable() {
        super.onEnable();
 
        players = new PlayerCensorTracker( this );
        
        super.registerCommand( "censortoggle", new CensorToggleCommand( this ) );
        super.registerEventListener( players );
        
        super.complete();
        
    }
    
    @Override
    public void onDisable() {
        super.onDisable();
        
    }
    
    public PlayerCensorTracker getPlayerCensorTracker() {
        return players;
        
    }
    
}