package tk.sherrao.bukkit.blockspeeds;

import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class BlockSpeeds extends SherPlugin {
            
    public BlockSpeeds() {
        super();
   
    }
    
    @Override
    public void onLoad() {
        super.onLoad();
        
    }
    
    @Override
    public void onEnable() {
        super.onEnable();
        super.registerCommand( "blockspeed", new BlockSpeedCommand( this ) );
        super.registerEventListener( "move_listener", new PlayerMoveListener( this ) );
        super.complete();
    }
    
    @Override
    public void onDisable() {
        super.onDisable();
                
    }
    
}