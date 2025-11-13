package tk.sherrao.bukkit.cmdblock;

import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class CommandBlocker extends SherPlugin {
    
    public CommandBlocker() {
        super( );
        
    }
    
    @Override
    public void onEnable() {
        super.onEnable();

        super.registerEventListener( "chat", new PlayerChatListener( this ) );
        super.complete();
        
    }
    
    @Override
    public void onDisable() {
        super.onDisable();
        
    }
       
}